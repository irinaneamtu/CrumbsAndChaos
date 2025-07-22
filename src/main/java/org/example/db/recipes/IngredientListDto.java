package org.example.db.recipes;

import java.util.Optional;

public class IngredientListDto {
Integer listId;
    Integer ingredientId;
    String ingredientName;
    Double minQuantity;
    Double maxQuantity;
    Double optimalQuantity;
Double availableQuantity;
Double requiredQuantity;



    public boolean isIngredientAvailable() {
        return isIngredientAvailable;
    }

    public void setIngredientAvailable(boolean ingredientAvailable) {
        isIngredientAvailable = ingredientAvailable;
    }

    public Integer getListId() {
        return listId;
    }

    public void setListId(Integer listId) {
        this.listId = listId;
    }

    boolean isIngredientAvailable;
    public IngredientListDto(){}
    public IngredientListDto(Integer listId, Integer ingredientId, String ingredientName, Double minQuantity, Double maxQuantity, Double optimalQuantity, Double availableQuantity, Double requiredQuantity, boolean isIngredientAvailable) {
        this.listId = listId;
        this.ingredientId = ingredientId;
        this.ingredientName = ingredientName;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
        this.availableQuantity = availableQuantity;
        this.requiredQuantity = requiredQuantity;
        this.isIngredientAvailable = isIngredientAvailable;
    }

    public IngredientListDto(Integer ingredientId, String ingredientName, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        this.ingredientId = ingredientId;
        this.ingredientName = ingredientName;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
    }

    public IngredientListDto(Integer listId, Integer ingredientId, String ingredientName, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
     //  this.listId =listId;
        this.ingredientId = ingredientId;
        this.ingredientName = ingredientName;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.optimalQuantity = optimalQuantity;
        this.availableQuantity=0.0;
        this.requiredQuantity=0.0;
        this.isIngredientAvailable= false;


    }

    public Integer getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Integer ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getIngredientName() {
        return ingredientName;
    }

    public void setIngredientName(String ingredientName) {
        this.ingredientName = ingredientName;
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

    public Double getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(Double availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public Double getRequiredQuantity() {
        return requiredQuantity;
    }

    public void setRequiredQuantity(Double requiredQuantity) {
        this.requiredQuantity = requiredQuantity;
    }



    @Override
    public String toString() {
        return "IngredientListDto{" +
                "listId=" + listId +
                ", ingredientId=" + ingredientId +
                ", ingredientName='" + ingredientName + '\'' +
                ", minQuantity=" + minQuantity +
                ", maxQuantity=" + maxQuantity +
                ", optimalQuantity=" + optimalQuantity +
                ", availableQuantity=" + availableQuantity +
                ", requiredQuantity=" + requiredQuantity +
                ", isIngredientAvailable=" + isIngredientAvailable +
                '}';
    }
}
