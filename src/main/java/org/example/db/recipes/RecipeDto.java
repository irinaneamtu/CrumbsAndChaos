package org.example.db.recipes;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import java.util.ArrayList;
import java.util.List;


public class RecipeDto {
    private Integer recipeId;
    private String name;
    private String type;
    private Double servings;
    private Integer activeDuration;
    private Integer totalTime;
    private String instructions;

    private boolean preparationRequired;
    @JsonSerialize(using = DurationSerializer.class)
    private String creationDate;
    private ArrayList<RecipeIngredientDto> ingredients;
    private String userIdFk;

    public static List<RecipeDto> selectedRecipes;

    public RecipeDto(Integer recipeId, String name, String type) {
        this.recipeId = recipeId;
        this.name = name;
        this.type = type;
    }
    public RecipeDto(Integer recipeId, String name) {
        this.recipeId = recipeId;
        this.name = name;

    }


    public RecipeDto(String name) {
        this.name = name;
    }

    public RecipeDto(String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions, boolean preparationRequired, String creationDate, String userIdFk) {
        this.name = name;
        this.type = type;
        this.servings = servings;
        this.activeDuration = activeDuration;
        this.totalTime = totalTime;
        this.instructions = instructions;
        this.preparationRequired = preparationRequired;
        this.creationDate = creationDate;
        this.userIdFk = userIdFk;
    }

    public RecipeDto(Integer recipeId, String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions, boolean preparationRequired, String creationDate, ArrayList<RecipeIngredientDto> ingredients, String userIdFk) {
        this.recipeId = recipeId;
        this.name = name;
        this.type = type;
        this.servings = servings;
        this.activeDuration = activeDuration;
        this.totalTime = totalTime;
        this.instructions = instructions;
        this.preparationRequired = preparationRequired;
        this.creationDate = creationDate;
        this.ingredients = ingredients;
        this.userIdFk = userIdFk;
    }
    public RecipeDto(Integer recipeId, String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions, boolean preparationRequired, String creationDate, String userIdFk) {
        this.recipeId = recipeId;
        this.name = name;
        this.type = type;
        this.servings = servings;
        this.activeDuration = activeDuration;
        this.totalTime = totalTime;
        this.instructions = instructions;
        this.preparationRequired = preparationRequired;
        this.creationDate = creationDate;

        this.userIdFk = userIdFk;
    }
    public Integer getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(Integer recipeId) {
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

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public ArrayList<RecipeIngredientDto> getIngredients() {
        return ingredients;
    }

    public void setIngredients(ArrayList<RecipeIngredientDto> ingredients) {
        this.ingredients = ingredients;
    }

    public String getUserIdFk() {
        return userIdFk;
    }

    public void setUserIdFk(String userIdFk) {
        this.userIdFk = userIdFk;
    }
    public List<RecipeDto> createListOfSelectedRecipes(RecipeDto recipeDto) {

        selectedRecipes.add(recipeDto);

        return selectedRecipes;
    }

    @Override
    public String toString() {
        return "RecipeDto{" +
                "recipeId='" + recipeId + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", servings=" + servings +
                ", activeDuration=" + activeDuration +
                ", totalTime=" + totalTime +
                ", instructions='" + instructions + '\'' +
                ", preparationRequired=" + preparationRequired +
                ", creationDate=" + creationDate +
                ", ingredients=" + ingredients +
                ", userIdFk='" + userIdFk + '\'' +
                "}";

    }

    public Integer getId() {
        return recipeId;
    }
}
