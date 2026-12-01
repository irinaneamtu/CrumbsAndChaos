package com.crumbsandchaos.recipe;

import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

/** What the add/edit recipe form sends. */
public class RecipeForm {

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotNull
    private RecipeCategory category;

    @Size(max = 500)
    private String description;

    @NotNull
    @Min(1)
    @Max(100)
    private Integer servings = 2;

    @Min(0)
    @Max(10000)
    private Integer activeMinutes;

    @Min(0)
    @Max(10000)
    private Integer totalMinutes;

    private boolean needsPrep;

    @Size(max = 500)
    private String prepNotes;

    @Size(max = 500)
    private String utensils;

    @Size(max = 10000)
    private String steps;

    private List<RecipeIngredientRow> ingredients = new ArrayList<>();

    public static RecipeForm from(Recipe r) {
        RecipeForm f = new RecipeForm();
        f.name = r.getName();
        f.category = r.getCategory();
        f.description = r.getDescription();
        f.servings = r.getServings();
        f.activeMinutes = r.getActiveMinutes();
        f.totalMinutes = r.getTotalMinutes();
        f.needsPrep = r.isNeedsPrep();
        f.prepNotes = r.getPrepNotes();
        f.utensils = r.getUtensils();
        f.steps = r.getSteps();
        for (RecipeIngredient ri : r.getIngredients()) {
            f.ingredients.add(new RecipeIngredientRow(ri.getIngredient().getId(), ri.getQuantity(), ri.getNote()));
        }
        return f;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public RecipeCategory getCategory() { return category; }
    public void setCategory(RecipeCategory category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getServings() { return servings; }
    public void setServings(Integer servings) { this.servings = servings; }
    public Integer getActiveMinutes() { return activeMinutes; }
    public void setActiveMinutes(Integer activeMinutes) { this.activeMinutes = activeMinutes; }
    public Integer getTotalMinutes() { return totalMinutes; }
    public void setTotalMinutes(Integer totalMinutes) { this.totalMinutes = totalMinutes; }
    public boolean isNeedsPrep() { return needsPrep; }
    public void setNeedsPrep(boolean needsPrep) { this.needsPrep = needsPrep; }
    public String getPrepNotes() { return prepNotes; }
    public void setPrepNotes(String prepNotes) { this.prepNotes = prepNotes; }
    public String getUtensils() { return utensils; }
    public void setUtensils(String utensils) { this.utensils = utensils; }
    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }
    public List<RecipeIngredientRow> getIngredients() { return ingredients; }
    public void setIngredients(List<RecipeIngredientRow> ingredients) { this.ingredients = ingredients; }
}
