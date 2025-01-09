package org.example.db.recipes;

import org.example.db.users.UserDto;

import java.util.ArrayList;
import java.util.Date;

public class RecipeDto {
    private String recipeId;
    private String name;
    private String type;
    private Double servings;
    private Integer activeDuration;
    private Integer totalTime;
    private String instructions;

    private boolean preparationRequired;
    private Date creationDate;
    private ArrayList<RecipeIngredientDto> ingredients;
    private UserDto UserDto;

    public RecipeDto(String name) {
        this.name = name;
    }
    public RecipeDto( String name, String type, Double servings, Integer activeDuration, Integer totalTime, String otherInstructions, boolean preparationRequired, Date creationDate, ArrayList<RecipeIngredientDto> ingredients, org.example.db.users.UserDto userDto) {

        this.name = name;
        this.type = type;
        this.servings = servings;
        this.activeDuration = activeDuration;
        this.totalTime = totalTime;
        this.instructions = otherInstructions;
        this.preparationRequired = preparationRequired;
        this.creationDate = creationDate;
        this.ingredients = ingredients;
        UserDto = userDto;
    }

    public RecipeDto(String recipeId, String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions, boolean preparationRequired, Date creationDate, org.example.db.users.UserDto userDto) {
        this.recipeId = recipeId;
        this.name = name;
        this.type = type;
        this.servings = servings;
        this.activeDuration = activeDuration;
        this.totalTime = totalTime;
        this.instructions = instructions;
        this.preparationRequired = preparationRequired;
        this.creationDate = creationDate;
        UserDto = userDto;
    }

    public RecipeDto(String recipeId, String name, String type, Double servings, Integer activeDuration, Integer totalTime, String otherInstructions, boolean preparationRequired, Date creationDate, ArrayList<RecipeIngredientDto> ingredients, org.example.db.users.UserDto userDto) {
        this.recipeId = recipeId;
        this.name = name;
        this.type = type;
        this.servings = servings;
        this.activeDuration = activeDuration;
        this.totalTime = totalTime;
        this.instructions = otherInstructions;
        this.preparationRequired = preparationRequired;
        this.creationDate = creationDate;
        this.ingredients = ingredients;
        UserDto = userDto;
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

    public Integer getActiveDuration() {
        return activeDuration;
    }

    public void setActiveDuration(Integer activeDuration) {
        this.activeDuration = activeDuration;
    }

    public Integer getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(Integer totalTime) {
        this.totalTime = totalTime;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public boolean isPreparationRequired() {
        return preparationRequired;
    }

    public void setPreparationRequired(boolean preparationRequired) {
        this.preparationRequired = preparationRequired;
    }

    public java.sql.Date getCreationDate() {
        return (java.sql.Date) creationDate;
    }

    public void setCreationDate(Date creationDate) {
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
