package org.example;

import java.sql.Time;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Objects;

public class Recipe {
// TODO Double servings
    String name;
    ArrayList<RecipeIngredient> ingredients;
    ArrayList<Utensil> utensils;
    ArrayList<Step> steps;
    String otherInstructions;
    Duration activeTime;
    Duration totalTime;
    boolean needsPreparation;

    public Recipe(String name, ArrayList<RecipeIngredient> ingredients, ArrayList<Utensil> utensils, ArrayList<Step> steps, String otherInstructions, Duration activeTime, Duration totalTime, boolean needsPreparation) {
        this.name = name;
        this.ingredients = ingredients;
        this.utensils = utensils;
        this.steps = steps;
        this.otherInstructions = otherInstructions;
        this.activeTime = activeTime;
        this.totalTime = totalTime;
        this.needsPreparation = needsPreparation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<RecipeIngredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(ArrayList<RecipeIngredient> ingredients) {
        this.ingredients = ingredients;
    }

    public ArrayList<Utensil> getUtensils() {
        return utensils;
    }

    public void setUtensils(ArrayList<Utensil> utensils) {
        this.utensils = utensils;
    }

    public ArrayList<Step> getSteps() {
        return steps;
    }

    public void setSteps(ArrayList<Step> steps) {
        this.steps = steps;
    }

    public String getOtherInstructions() {
        return otherInstructions;
    }

    public void setOtherInstructions(String otherInstructions) {
        this.otherInstructions = otherInstructions;
    }

    public Duration getActiveTime() {
        return activeTime;
    }

    public void setActiveTime(Duration activeTime) {
        this.activeTime = activeTime;
    }

    public Duration getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(Duration totalTime) {
        this.totalTime = totalTime;
    }

    public boolean isNeedsPreparation() {
        return needsPreparation;
    }

    public void setNeedsPreparation(boolean needsPreparation) {
        this.needsPreparation = needsPreparation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Recipe)) return false;
        Recipe recipe = (Recipe) o;
        return needsPreparation == recipe.needsPreparation && Objects.equals(name, recipe.name) && Objects.equals(ingredients, recipe.ingredients) && Objects.equals(utensils, recipe.utensils) && Objects.equals(steps, recipe.steps) && Objects.equals(otherInstructions, recipe.otherInstructions) && Objects.equals(activeTime, recipe.activeTime) && Objects.equals(totalTime, recipe.totalTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, ingredients, utensils, steps, otherInstructions, activeTime, totalTime, needsPreparation);
    }

    @Override
    public String toString() {
        return "Recipe{" + '\n' +
                "name='" + name + '\'' +
                ", ingredients=" + ingredients + '\n' +
                ", utensils=" + utensils +
                ", steps=" + steps +
                ", otherInstructions='" + otherInstructions + '\'' +
                ", activeTime=" + activeTime +
                ", totalTime=" + totalTime +
                ", needsPreparation=" + needsPreparation +
                '}';
    }
}
