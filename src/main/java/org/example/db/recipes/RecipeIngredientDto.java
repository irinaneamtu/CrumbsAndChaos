package org.example.db.recipes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.example.db.recipes.IngredientListDto;

public class RecipeIngredientDto {
    Integer recipeId;
    Integer ingredientId;
    String ingredientName;
    Double minQuantity;
    Double maxQuantity;
    Double optimalQuantity;
    // IngredientListDto ingredientListDto;
    public RecipeIngredientDto(Integer recipeId, Integer ingredientId, Double optimalQuantity) {
        this.recipeId = recipeId;
        this.ingredientId = ingredientId;
        this.optimalQuantity = optimalQuantity;
    }

    public RecipeIngredientDto(Integer ingredientId, Double optimalQuantity) {
        this.ingredientId = ingredientId;
        this.optimalQuantity = optimalQuantity;
    }



    List<RecipeIngredientDto> ingredientListOfSelectedRecipes;

    public RecipeIngredientDto(Integer recipeId, Integer ingredientId, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        this.recipeId = recipeId;
        this.ingredientId = ingredientId;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
    }

    public RecipeIngredientDto(Integer recipeId, Integer ingredientId, String ingredientName, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        this.recipeId = recipeId;
        this.ingredientId = ingredientId;
        this.ingredientName = ingredientName;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
    }


    public List<RecipeIngredientDto> createIngredientList (List<RecipeDto> selectedRecipes) {

        for (int i =0; i< selectedRecipes.size(); i++)
        {
        //    ingredientListOfSelectedRecipes.add(selectedRecipes)
        }
        return ingredientListOfSelectedRecipes;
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
    public String getIngredientName() {
        return ingredientName;
    }

    public void setIngredientName(String ingredientName) {
        this.ingredientName = ingredientName;
    }
    @Override
    public String toString() {
        return "RecipeIngredientDto{" +
                "recipeId=" + recipeId +
                ", ingredientId=" + ingredientId +
                ", ingredientName='" + ingredientName + '\'' +
                ", minQuantity=" + minQuantity +
                ", maxQuantity=" + maxQuantity +
                ", optimalQuantity=" + optimalQuantity +
                '}';
    }
}