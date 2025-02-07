package org.example.db.recipes;

import java.util.Objects;

public class RecipeIngredientDto {
    Long ingredientId;
    Double minQuantity;
    Double maxQuantity;
    Double optimalQuantity;

    public RecipeIngredientDto(Long ingredientId, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        this.ingredientId = ingredientId;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
    }

    public Long getIngredient() {
        return ingredientId;
    }

    public void setIngredient(Long ingredientDto) {
        this.ingredientId = ingredientDto;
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
        return Objects.equals(ingredientId, that.ingredientId) && Objects.equals(minQuantity, that.minQuantity) && Objects.equals(maxQuantity, that.maxQuantity) && Objects.equals(optimalQuantity, that.optimalQuantity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ingredientId, minQuantity, maxQuantity, optimalQuantity);
    }

    @Override
    public String toString() {
        return "RecipeIngredient{" +
                "ingredient=" + ingredientId +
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