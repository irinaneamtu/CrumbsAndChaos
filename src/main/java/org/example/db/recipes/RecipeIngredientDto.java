package org.example.db.recipes;

import org.example.db.ingredients.IngredientDto;

import java.util.Objects;

public class RecipeIngredientDto {
    IngredientDto ingredientDto;
    Double minQuantity;
    Double maxQuantity;
    Double optimalQuantity;

    public RecipeIngredientDto(IngredientDto ingredientDto, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        this.ingredientDto = ingredientDto;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
    }

    public IngredientDto getIngredient() {
        return ingredientDto;
    }

    public void setIngredient(IngredientDto ingredientDto) {
        this.ingredientDto = ingredientDto;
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
        if (!(o instanceof RecipeIngredientDto)) return false;
        RecipeIngredientDto that = (RecipeIngredientDto) o;
        return Objects.equals(ingredientDto, that.ingredientDto) && Objects.equals(minQuantity, that.minQuantity) && Objects.equals(maxQuantity, that.maxQuantity) && Objects.equals(optimalQuantity, that.optimalQuantity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ingredientDto, minQuantity, maxQuantity, optimalQuantity);
    }

    @Override
    public String toString() {
        return "RecipeIngredient{" +
                "ingredient=" + ingredientDto +
                ", minQuantity=" + minQuantity +
                ", maxQuantity=" + maxQuantity +
                ", optimalQuantity=" + optimalQuantity +
                '}';
    }
}

/**
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21117, 500);
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21118, 1);
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21119, 1);
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21110, 3);
  SELECT * FROM INGREDIENT;
 */