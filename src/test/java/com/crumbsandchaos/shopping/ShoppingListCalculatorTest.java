package com.crumbsandchaos.shopping;

import static org.assertj.core.api.Assertions.assertThat;

import com.crumbsandchaos.calendar.MealPlanEntry;
import com.crumbsandchaos.calendar.MealSlot;
import com.crumbsandchaos.family.FamilyMember;
import com.crumbsandchaos.family.MemberType;
import com.crumbsandchaos.ingredient.Ingredient;
import com.crumbsandchaos.ingredient.IngredientCategory;
import com.crumbsandchaos.ingredient.Unit;
import com.crumbsandchaos.recipe.Recipe;
import com.crumbsandchaos.recipe.RecipeCategory;
import com.crumbsandchaos.recipe.RecipeIngredient;
import com.crumbsandchaos.store.Store;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class ShoppingListCalculatorTest {

    private final Store lidl = store(1L, "Lidl");
    private final Store mega = store(2L, "Mega Image");
    private final Ingredient lentils = ingredient(10L, "Red lentils", "500", "7.99", lidl);
    private final Ingredient salt = ingredient(11L, "Salt", "1000", "2.49", lidl, mega);

    @Test
    void childrenEatHalfAPortionAndQuantitiesAddUp() {
        // Soup for 4 servings: 400 g lentils, 8 g salt
        Recipe soup = recipe(lentils, "400", salt, "8");
        FamilyMember adult = member(MemberType.ADULT);
        FamilyMember child = member(MemberType.CHILD);

        // Day 1: adult + child (1.5 portions), day 2: adult only (1 portion) -> 2.5 portions
        List<MealPlanEntry> entries = List.of(
                entry(soup, adult, 0), entry(soup, child, 0), entry(soup, adult, 1));

        List<ShoppingListItem> items = ShoppingListCalculator.calculate(entries, mega);

        assertThat(items).hasSize(2);
        ShoppingListItem lentilLine = items.get(0); // Protein comes before Other
        assertThat(lentilLine.getName()).isEqualTo("Red lentils");
        assertThat(lentilLine.getQuantity()).isEqualByComparingTo("250");   // 400 / 4 * 2.5
        assertThat(lentilLine.getPackages()).isEqualTo(1);
        assertThat(lentilLine.getEstimatedCost()).isEqualByComparingTo("7.99");
        assertThat(lentilLine.isAvailableInStore()).isFalse();              // only sold at Lidl

        ShoppingListItem saltLine = items.get(1);
        assertThat(saltLine.getQuantity()).isEqualByComparingTo("5");       // 8 / 4 * 2.5
        assertThat(saltLine.isAvailableInStore()).isTrue();
    }

    @Test
    void roundsPackagesUp() {
        Recipe big = recipe(lentils, "1200", salt, "1");
        List<ShoppingListItem> items = ShoppingListCalculator.calculate(
                List.of(entry(big, member(MemberType.ADULT), 0)), lidl);
        // 1200 g / 4 servings = 300 g -> 1 package; make it 4 adults -> 1200 g -> 3 packages
        assertThat(items.get(0).getPackages()).isEqualTo(1);

        FamilyMember a = member(MemberType.ADULT);
        items = ShoppingListCalculator.calculate(
                List.of(entry(big, a, 0), entry(big, a, 1), entry(big, a, 2), entry(big, a, 3)), lidl);
        assertThat(items.get(0).getQuantity()).isEqualByComparingTo("1200");
        assertThat(items.get(0).getPackages()).isEqualTo(3);
        assertThat(items.get(0).getEstimatedCost()).isEqualByComparingTo("23.97");
    }

    @Test
    void emptyPlanGivesEmptyList() {
        assertThat(ShoppingListCalculator.calculate(List.of(), lidl)).isEmpty();
    }

    private static Store store(Long id, String name) {
        Store s = new Store();
        s.setName(name);
        ReflectionTestUtils.setField(s, "id", id);
        return s;
    }

    private static Ingredient ingredient(Long id, String name, String packageSize, String price, Store... stores) {
        Ingredient i = new Ingredient();
        i.setName(name);
        i.setCategory(name.equals("Salt") ? IngredientCategory.OTHER : IngredientCategory.PROTEIN);
        i.setUnit(Unit.G);
        i.setPackageSize(new BigDecimal(packageSize));
        i.setPrice(new BigDecimal(price));
        i.setStores(Set.of(stores));
        ReflectionTestUtils.setField(i, "id", id);
        return i;
    }

    private static Recipe recipe(Ingredient a, String qa, Ingredient b, String qb) {
        Recipe r = new Recipe();
        r.setName("Soup");
        r.setCategory(RecipeCategory.LUNCH);
        r.setServings(4);
        for (Object[] line : new Object[][] {{a, qa}, {b, qb}}) {
            RecipeIngredient ri = new RecipeIngredient();
            ri.setRecipe(r);
            ri.setIngredient((Ingredient) line[0]);
            ri.setQuantity(new BigDecimal((String) line[1]));
            r.getIngredients().add(ri);
        }
        return r;
    }

    private static FamilyMember member(MemberType type) {
        FamilyMember m = new FamilyMember();
        m.setName(type.getLabel());
        m.setMemberType(type);
        return m;
    }

    private static MealPlanEntry entry(Recipe recipe, FamilyMember member, int dayOffset) {
        return new MealPlanEntry(1L, LocalDate.of(2026, 12, 1).plusDays(dayOffset), MealSlot.LUNCH, member, recipe, null);
    }
}
