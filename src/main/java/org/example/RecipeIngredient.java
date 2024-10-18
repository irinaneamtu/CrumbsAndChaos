package org.example;

import java.util.Objects;

public class RecipeIngredient {
    Ingredient ingredient;
    Double minQuantity;
    Double maxQuantity;
    Double optimalQuantity;

    public RecipeIngredient(Ingredient ingredient, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        this.ingredient = ingredient;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RecipeIngredient)) return false;
        RecipeIngredient that = (RecipeIngredient) o;
        return Objects.equals(ingredient, that.ingredient) && Objects.equals(minQuantity, that.minQuantity) && Objects.equals(maxQuantity, that.maxQuantity) && Objects.equals(optimalQuantity, that.optimalQuantity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ingredient, minQuantity, maxQuantity, optimalQuantity);
    }

    @Override
    public String toString() {
        return "RecipeIngredient{" +
                "ingredient=" + ingredient +
                ", minQuantity=" + minQuantity +
                ", maxQuantity=" + maxQuantity +
                ", optimalQuantity=" + optimalQuantity +
                '}';
    }
}
