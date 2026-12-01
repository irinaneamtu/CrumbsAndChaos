package com.crumbsandchaos.shopping;

import com.crumbsandchaos.calendar.MealPlanEntry;
import com.crumbsandchaos.ingredient.Ingredient;
import com.crumbsandchaos.recipe.Recipe;
import com.crumbsandchaos.recipe.RecipeIngredient;
import com.crumbsandchaos.store.Store;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * Turns calendar entries into shopping list lines.
 *
 * <p>For every planned meal: quantity = recipe quantity / recipe servings x portion of the person
 * (1 for an adult, 0.5 for a child). Quantities of the same ingredient are added up. The number of
 * packages is rounded up, and the estimated cost is packages x package price.
 */
public final class ShoppingListCalculator {

    private ShoppingListCalculator() {
    }

    public static List<ShoppingListItem> calculate(Collection<MealPlanEntry> entries, Store store) {
        Map<Long, Ingredient> ingredientsById = new HashMap<>();
        Map<Long, BigDecimal> totals = new HashMap<>();

        for (MealPlanEntry entry : entries) {
            Recipe recipe = entry.getRecipe();
            BigDecimal servings = BigDecimal.valueOf(Math.max(recipe.getServings(), 1));
            BigDecimal portion = entry.getMember().getPortionFactor();
            for (RecipeIngredient ri : recipe.getIngredients()) {
                Ingredient ingredient = ri.getIngredient();
                BigDecimal needed = ri.getQuantity().multiply(portion).divide(servings, 6, RoundingMode.HALF_UP);
                ingredientsById.putIfAbsent(ingredient.getId(), ingredient);
                totals.merge(ingredient.getId(), needed, BigDecimal::add);
            }
        }

        List<ShoppingListItem> items = new ArrayList<>();
        for (var e : totals.entrySet()) {
            Ingredient ingredient = ingredientsById.get(e.getKey());
            BigDecimal quantity = e.getValue().setScale(2, RoundingMode.UP);

            ShoppingListItem item = new ShoppingListItem();
            item.setIngredient(ingredient);
            item.setName(ingredient.getName());
            item.setCategory(ingredient.getCategory());
            item.setUnit(ingredient.getUnit());
            item.setQuantity(quantity);

            BigDecimal packageSize = ingredient.getPackageSize();
            if (packageSize != null && packageSize.signum() > 0) {
                int packages = quantity.divide(packageSize, 0, RoundingMode.CEILING).intValueExact();
                item.setPackages(packages);
                if (ingredient.getPrice() != null) {
                    item.setEstimatedCost(ingredient.getPrice().multiply(BigDecimal.valueOf(packages))
                            .setScale(2, RoundingMode.HALF_UP));
                }
            }
            item.setAvailableInStore(store == null || ingredient.isSoldAt(store));
            items.add(item);
        }
        items.sort(Comparator.comparing(ShoppingListItem::getCategory)
                .thenComparing(ShoppingListItem::getName, String.CASE_INSENSITIVE_ORDER));
        return items;
    }
}
