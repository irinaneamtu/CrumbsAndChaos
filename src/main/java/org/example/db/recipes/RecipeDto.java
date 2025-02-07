package org.example.db.recipes;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import java.time.LocalDate;
import java.util.ArrayList;


public class RecipeDto {
    private String recipeId;
    private String name;
    private String type;
    private Double servings;
    private Integer activeDuration;
    private Integer totalTime;
    private String instructions;

    private boolean preparationRequired;
    @JsonSerialize(using = DurationSerializer.class)
    private LocalDate creationDate;
    private ArrayList<RecipeIngredientDto> ingredients;
    private String userIdFk;

    public RecipeDto(String name) {
        this.name = name;
    }

    public RecipeDto(String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions, boolean preparationRequired, LocalDate creationDate, String userIdFk) {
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

    public RecipeDto(String recipeId, String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions, boolean preparationRequired, LocalDate creationDate, ArrayList<RecipeIngredientDto> ingredients, String userIdFk) {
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

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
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
                '}';
    }

    public String getId() {
        return recipeId;
    }
}
