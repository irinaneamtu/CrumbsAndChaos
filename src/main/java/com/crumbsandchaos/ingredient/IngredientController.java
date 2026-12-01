package com.crumbsandchaos.ingredient;

import com.crumbsandchaos.store.StoreRepository;
import com.crumbsandchaos.user.CurrentUser;
import com.crumbsandchaos.web.NotFoundException;
import jakarta.validation.Valid;
import java.util.LinkedHashSet;
import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Ingredients page: list, search, add, edit, delete. */
@Controller
@RequestMapping("/ingredients")
public class IngredientController {

    private final IngredientRepository ingredients;
    private final StoreRepository stores;

    public IngredientController(IngredientRepository ingredients, StoreRepository stores) {
        this.ingredients = ingredients;
        this.stores = stores;
    }

    @GetMapping
    public String list(@AuthenticationPrincipal CurrentUser me,
                       @RequestParam(required = false) IngredientCategory category,
                       @RequestParam(required = false) String q, Model model) {
        String query = StringUtils.hasText(q) ? q.trim() : null;
        model.addAttribute("ingredients", ingredients.search(me.getId(), category, query));
        model.addAttribute("categories", IngredientCategory.values());
        model.addAttribute("category", category);
        model.addAttribute("q", query);
        return "ingredients/list";
    }

    @GetMapping("/new")
    public String newForm(@AuthenticationPrincipal CurrentUser me, Model model) {
        return showForm(me, model, new IngredientForm(), null);
    }

    @GetMapping("/{id}/edit")
    public String editForm(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, Model model) {
        Ingredient ingredient = find(me, id);
        return showForm(me, model, IngredientForm.from(ingredient), id);
    }

    @PostMapping
    public String create(@AuthenticationPrincipal CurrentUser me, @Valid @ModelAttribute("form") IngredientForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return showForm(me, model, form, null);
        }
        Ingredient ingredient = new Ingredient();
        ingredient.setUserId(me.getId());
        apply(me, form, ingredient);
        ingredients.save(ingredient);
        redirect.addFlashAttribute("message", "Ingredient " + ingredient.getName() + " added.");
        return "redirect:/ingredients";
    }

    @PostMapping("/{id}")
    public String update(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id,
                         @Valid @ModelAttribute("form") IngredientForm form, BindingResult result, Model model,
                         RedirectAttributes redirect) {
        Ingredient ingredient = find(me, id);
        if (result.hasErrors()) {
            return showForm(me, model, form, id);
        }
        apply(me, form, ingredient);
        ingredients.save(ingredient);
        redirect.addFlashAttribute("message", "Ingredient " + ingredient.getName() + " saved.");
        return "redirect:/ingredients";
    }

    @PostMapping("/{id}/delete")
    public String delete(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, RedirectAttributes redirect) {
        Ingredient ingredient = find(me, id);
        if (ingredients.isUsedInRecipes(id)) {
            redirect.addFlashAttribute("error",
                    ingredient.getName() + " is used in a recipe. Remove it from those recipes first.");
        } else {
            ingredients.delete(ingredient);
            redirect.addFlashAttribute("message", "Ingredient " + ingredient.getName() + " deleted.");
        }
        return "redirect:/ingredients";
    }

    private Ingredient find(CurrentUser me, Long id) {
        return ingredients.findByIdAndUserId(id, me.getId()).orElseThrow(NotFoundException::new);
    }

    private String showForm(CurrentUser me, Model model, IngredientForm form, Long id) {
        model.addAttribute("form", form);
        model.addAttribute("ingredientId", id);
        model.addAttribute("categories", IngredientCategory.values());
        model.addAttribute("units", Unit.values());
        model.addAttribute("stores", stores.findByUserIdOrderByNameAsc(me.getId()));
        return "ingredients/form";
    }

    private void apply(CurrentUser me, IngredientForm form, Ingredient ingredient) {
        ingredient.setName(form.getName().trim());
        ingredient.setCategory(form.getCategory());
        ingredient.setBrand(StringUtils.hasText(form.getBrand()) ? form.getBrand().trim() : null);
        ingredient.setUnit(form.getUnit());
        ingredient.setPackageSize(form.getPackageSize());
        ingredient.setPrice(form.getPrice());
        ingredient.setCaloriesPer100(form.getCaloriesPer100());
        ingredient.setNotes(StringUtils.hasText(form.getNotes()) ? form.getNotes().trim() : null);
        List<Long> ids = form.getStoreIds() == null ? List.of() : form.getStoreIds();
        ingredient.setStores(new LinkedHashSet<>(ids.isEmpty() ? List.of() : stores.findByUserIdAndIdIn(me.getId(), ids)));
    }
}
