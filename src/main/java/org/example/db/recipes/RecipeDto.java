package org.example.db.recipes;

import oracle.sql.DATE;
import org.example.db.users.UserDto;

import java.util.ArrayList;

public class RecipeDto {
    private String recipeId;
    private String name;
    private String type;
    private Double servings;
    private Double activeDuration;
    private Double totalTime;
    private String otherInstructions;
    private boolean needsPreparation;
    private DATE creationDate;
    private ArrayList<RecipeIngredientDto> ingredients;
    private UserDto UserDto;

    public RecipeDto(String recipeId, String name, String type, Double servings, Double activeDuration, Double totalTime, String otherInstructions, boolean needsPreparation, DATE creationDate, ArrayList<RecipeIngredientDto> ingredients, org.example.db.users.UserDto userDto) {
        this.recipeId = recipeId;
        this.name = name;
        this.type = type;
        this.servings = servings;
        this.activeDuration = activeDuration;
        this.totalTime = totalTime;
        this.otherInstructions = otherInstructions;
        this.needsPreparation = needsPreparation;
        this.creationDate = creationDate;
        this.ingredients = ingredients;
        UserDto = userDto;
    }
    public RecipeDto( String name) {

        this.name = name;

    }
    public String getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(String recipeId) {
        this.recipeId = recipeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getServings() {
        return servings;
    }

    public void setServings(Double servings) {
        this.servings = servings;
    }

    public Double getActiveDuration() {
        return activeDuration;
    }

    public void setActiveDuration(Double activeDuration) {
        this.activeDuration = activeDuration;
    }

    public Double getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(Double totalTime) {
        this.totalTime = totalTime;
    }

    public String getOtherInstructions() {
        return otherInstructions;
    }

    public void setOtherInstructions(String otherInstructions) {
        this.otherInstructions = otherInstructions;
    }

    public boolean isNeedsPreparation() {
        return needsPreparation;
    }

    public void setNeedsPreparation(boolean needsPreparation) {
        this.needsPreparation = needsPreparation;
    }

    public DATE getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(DATE creationDate) {
        this.creationDate = creationDate;
    }

    public ArrayList<RecipeIngredientDto> getIngredients() {
        return ingredients;
    }

    public void setIngredients(ArrayList<RecipeIngredientDto> ingredients) {
        this.ingredients = ingredients;
    }

    public org.example.db.users.UserDto getUserDto() {
        return UserDto;
    }

    public void setUserDto(org.example.db.users.UserDto userDto) {
        UserDto = userDto;
    }
}
