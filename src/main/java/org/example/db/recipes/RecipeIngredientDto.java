package org.example.db.recipes;

import java.util.Objects;

public class RecipeIngredientDto {
    Integer recipeId;
    Integer ingredientId;
    Double minQuantity;
    Double maxQuantity;
    Double optimalQuantity;

    public RecipeIngredientDto(Integer recipeId, Integer ingredientId, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        this.recipeId = recipeId;
        this.ingredientId = ingredientId;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
    }

    public Integer getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(Integer recipeId) {
        this.recipeId = recipeId;
    }

    public Integer getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Integer ingredientId) {
        this.ingredientId = ingredientId;
    }

    public Double getMinQuantity() {
        return minQuantity;
    }

    public void setMinQuantity(Double minQuantity) {
        this.minQuantity = minQuantity;
    }

    public Double getMaxQuantity() {
        return maxQuantity;
    }

    public void setMaxQuantity(Double maxQuantity) {
        this.maxQuantity = maxQuantity;
    }

    public Double getOptimalQuantity() {
        return optimalQuantity;
    }

    public void setOptimalQuantity(Double optimalQuantity) {
        this.optimalQuantity = optimalQuantity;
    }

    @Override
    public String toString() {
        return "RecipeIngredientDto{" +
                "recipeId=" + recipeId +
                ", ingredientId=" + ingredientId +
                ", minQuantity=" + minQuantity +
                ", maxQuantity=" + maxQuantity +
                ", optimalQuantity=" + optimalQuantity +
                '}';
    }
}