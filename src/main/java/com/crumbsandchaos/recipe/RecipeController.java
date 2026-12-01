package com.crumbsandchaos.recipe;

import com.crumbsandchaos.ingredient.Ingredient;
import com.crumbsandchaos.ingredient.IngredientRepository;
import com.crumbsandchaos.user.CurrentUser;
import com.crumbsandchaos.web.NotFoundException;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Recipes page: list, view, add, edit, delete. */
@Controller
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeRepository recipes;
    private final IngredientRepository ingredients;

    public RecipeController(RecipeRepository recipes, IngredientRepository ingredients) {
        this.recipes = recipes;
        this.ingredients = ingredients;
    }

    @GetMapping
    public String list(@AuthenticationPrincipal CurrentUser me,
                       @RequestParam(required = false) RecipeCategory category,
                       @RequestParam(required = false) String q, Model model) {
        String query = StringUtils.hasText(q) ? q.trim() : null;
        model.addAttribute("recipes", recipes.search(me.getId(), category, query));
        model.addAttribute("categories", RecipeCategory.values());
        model.addAttribute("category", category);
        model.addAttribute("q", query);
        return "recipes/list";
    }

    @GetMapping("/{id}")
    public String view(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, Model model) {
        model.addAttribute("recipe", find(me, id));
        return "recipes/view";
    }

    @GetMapping("/new")
    public String newForm(@AuthenticationPrincipal CurrentUser me, Model model) {
        RecipeForm form = new RecipeForm();
        return showForm(me, model, form, null);
    }

    @GetMapping("/{id}/edit")
    public String editForm(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, Model model) {
        return showForm(me, model, RecipeForm.from(find(me, id)), id);
    }

    @PostMapping
    public String create(@AuthenticationPrincipal CurrentUser me, @Valid @ModelAttribute("form") RecipeForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        Map<Long, Ingredient> available = validateRows(me, form, result);
        if (result.hasErrors()) {
            return showForm(me, model, form, null);
        }
        Recipe recipe = new Recipe();
        recipe.setUserId(me.getId());
        apply(form, recipe, available);
        recipes.save(recipe);
        redirect.addFlashAttribute("message", "Recipe " + recipe.getName() + " added.");
        return "redirect:/recipes/" + recipe.getId();
    }

    @PostMapping("/{id}")
    public String update(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id,
                         @Valid @ModelAttribute("form") RecipeForm form, BindingResult result, Model model,
                         RedirectAttributes redirect) {
        Recipe recipe = find(me, id);
        Map<Long, Ingredient> available = validateRows(me, form, result);
        if (result.hasErrors()) {
            return showForm(me, model, form, id);
        }
        apply(form, recipe, available);
        recipes.save(recipe);
        redirect.addFlashAttribute("message", "Recipe " + recipe.getName() + " saved.");
        return "redirect:/recipes/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, RedirectAttributes redirect) {
        Recipe recipe = find(me, id);
        recipes.delete(recipe);
        redirect.addFlashAttribute("message",
                "Recipe " + recipe.getName() + " deleted, together with its calendar entries.");
        return "redirect:/recipes";
    }

    private Recipe find(CurrentUser me, Long id) {
        return recipes.findByIdAndUserId(id, me.getId()).orElseThrow(NotFoundException::new);
    }

    private String showForm(CurrentUser me, Model model, RecipeForm form, Long id) {
        // Always offer a few empty rows to type new ingredients into.
        List<RecipeIngredientRow> rows = new ArrayList<>(form.getIngredients().stream().filter(r -> !r.isEmpty()).toList());
        int empty = Math.max(3, 8 - rows.size());
        for (int i = 0; i < empty; i++) {
            rows.add(new RecipeIngredientRow());
        }
        form.setIngredients(rows);
        model.addAttribute("form", form);
        model.addAttribute("recipeId", id);
        model.addAttribute("categories", RecipeCategory.values());
        model.addAttribute("allIngredients", ingredients.findByUserIdOrderByNameAsc(me.getId()));
        return "recipes/form";
    }

    private Map<Long, Ingredient> validateRows(CurrentUser me, RecipeForm form, BindingResult result) {
        Map<Long, Ingredient> available = ingredients.findByUserIdOrderByNameAsc(me.getId()).stream()
                .collect(Collectors.toMap(Ingredient::getId, Function.identity()));
        if (form.getActiveMinutes() != null && form.getTotalMinutes() != null
                && form.getTotalMinutes() < form.getActiveMinutes()) {
            result.rejectValue("totalMinutes", "tooShort", "Total time can't be shorter than active time");
        }
        List<RecipeIngredientRow> rows = form.getIngredients() == null ? List.of() : form.getIngredients();
        for (int i = 0; i < rows.size(); i++) {
            RecipeIngredientRow row = rows.get(i);
            if (row.isEmpty()) {
                continue;
            }
            if (row.getIngredientId() == null || !available.containsKey(row.getIngredientId())) {
                result.rejectValue("ingredients[" + i + "].ingredientId", "required", "Choose an ingredient");
            }
            if (row.getQuantity() == null || row.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {
                result.rejectValue("ingredients[" + i + "].quantity", "positive", "Enter a quantity above 0");
            } else if (row.getQuantity().compareTo(new BigDecimal("99999999")) > 0) {
                result.rejectValue("ingredients[" + i + "].quantity", "tooBig", "Quantity is too large");
            }
            if (row.getNote() != null && row.getNote().length() > 150) {
                result.rejectValue("ingredients[" + i + "].note", "size", "Keep the note under 150 characters");
            }
        }
        return available;
    }

    private void apply(RecipeForm form, Recipe recipe, Map<Long, Ingredient> available) {
        recipe.setName(form.getName().trim());
        recipe.setCategory(form.getCategory());
        recipe.setDescription(trimToNull(form.getDescription()));
        recipe.setServings(form.getServings());
        recipe.setActiveMinutes(form.getActiveMinutes());
        recipe.setTotalMinutes(form.getTotalMinutes());
        recipe.setNeedsPrep(form.isNeedsPrep());
        recipe.setPrepNotes(trimToNull(form.getPrepNotes()));
        recipe.setUtensils(trimToNull(form.getUtensils()));
        recipe.setSteps(trimToNull(form.getSteps()));

        recipe.getIngredients().clear();
        int position = 1;
        for (RecipeIngredientRow row : form.getIngredients()) {
            if (row.isEmpty()) {
                continue;
            }
            RecipeIngredient ri = new RecipeIngredient();
            ri.setRecipe(recipe);
            ri.setIngredient(available.get(row.getIngredientId()));
            ri.setQuantity(row.getQuantity());
            ri.setNote(trimToNull(row.getNote()));
            ri.setPosition(position++);
            recipe.getIngredients().add(ri);
        }
    }

    private static String trimToNull(String s) {
        return StringUtils.hasText(s) ? s.trim() : null;
    }
}
