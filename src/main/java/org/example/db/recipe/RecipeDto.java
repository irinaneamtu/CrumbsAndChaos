package org.example.db.recipe;

import oracle.sql.DATE;
import org.example.RecipeIngredient;
import org.example.Utensil;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Objects;

public class RecipeDto {
    private String name;
    private String type;
    private Double servings;
    private Duration activeTime;
    private Duration totalTime;
    private String otherInstructions;
    private boolean needsPreparation;
    private DATE creationDate;
    private ArrayList<RecipeIngredient> ingredients;
    private ArrayList<Utensil> utensils;
    private String steps;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;
    private Double field6;
    private Double field7;
    private Double field8;

    public RecipeDto(String name, String otherInstructions, Duration activeTime, Duration totalTime) {
        this.name = name;
        this.otherInstructions = otherInstructions;
        this.activeTime = activeTime;
        this.totalTime = totalTime;
    }

    public RecipeDto(String name, String otherInstructions, Duration activeTime, Duration totalTime, boolean needsPreparation, Double servings, String type, DATE creationDate) {
        this.name = name;
        this.otherInstructions = otherInstructions;
        this.activeTime = activeTime;
        this.totalTime = totalTime;
        this.needsPreparation = needsPreparation;
        this.servings = servings;
        this.type = type;
        this.creationDate = creationDate;
    }

    public RecipeDto(String name, ArrayList<RecipeIngredient> ingredients, ArrayList<Utensil> utensils, String steps, String otherInstructions, Duration activeTime, Duration totalTime, boolean needsPreparation, Double servings, String type, DATE creationDate, String field1, String field2, String field3, String field4, String field5, Double field6, Double field7, Double field8) {
        this.name = name;
        this.ingredients = ingredients;
        this.utensils = utensils;
        this.steps = steps;
        this.otherInstructions = otherInstructions;
        this.activeTime = activeTime;
        this.totalTime = totalTime;
        this.needsPreparation = needsPreparation;
        this.servings = servings;
        this.type = type;
        this.creationDate = creationDate;
        this.field1 = field1;
        this.field2 = field2;
        this.field3 = field3;
        this.field4 = field4;
        this.field5 = field5;
        this.field6 = field6;
        this.field7 = field7;
        this.field8 = field8;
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

    public Duration getActiveTime() {
        return activeTime;
    }

    public void setActiveTime(Duration activeTime) {
        this.activeTime = activeTime;
    }

    public Duration getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(Duration totalTime) {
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

    public ArrayList<RecipeIngredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(ArrayList<RecipeIngredient> ingredients) {
        this.ingredients = ingredients;
    }

    public ArrayList<Utensil> getUtensils() {
        return utensils;
    }

    public void setUtensils(ArrayList<Utensil> utensils) {
        this.utensils = utensils;
    }

    public String getSteps() {
        return steps;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    public String getField1() {
        return field1;
    }

    public void setField1(String field1) {
        this.field1 = field1;
    }

    public String getField2() {
        return field2;
    }

    public void setField2(String field2) {
        this.field2 = field2;
    }

    public String getField3() {
        return field3;
    }

    public void setField3(String field3) {
        this.field3 = field3;
    }

    public String getField4() {
        return field4;
    }

    public void setField4(String field4) {
        this.field4 = field4;
    }

    public String getField5() {
        return field5;
    }

    public void setField5(String field5) {
        this.field5 = field5;
    }

    public Double getField6() {
        return field6;
    }

    public void setField6(Double field6) {
        this.field6 = field6;
    }

    public Double getField7() {
        return field7;
    }

    public void setField7(Double field7) {
        this.field7 = field7;
    }

    public Double getField8() {
        return field8;
    }

    public void setField8(Double field8) {
        this.field8 = field8;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RecipeDto)) return false;
        RecipeDto recipeDto = (RecipeDto) o;
        return isNeedsPreparation() == recipeDto.isNeedsPreparation() && Objects.equals(getName(), recipeDto.getName()) && Objects.equals(getType(), recipeDto.getType()) && Objects.equals(getServings(), recipeDto.getServings()) && Objects.equals(getActiveTime(), recipeDto.getActiveTime()) && Objects.equals(getTotalTime(), recipeDto.getTotalTime()) && Objects.equals(getOtherInstructions(), recipeDto.getOtherInstructions()) && Objects.equals(getCreationDate(), recipeDto.getCreationDate()) && Objects.equals(getIngredients(), recipeDto.getIngredients()) && Objects.equals(getUtensils(), recipeDto.getUtensils()) && Objects.equals(getSteps(), recipeDto.getSteps()) && Objects.equals(getField1(), recipeDto.getField1()) && Objects.equals(getField2(), recipeDto.getField2()) && Objects.equals(getField3(), recipeDto.getField3()) && Objects.equals(getField4(), recipeDto.getField4()) && Objects.equals(getField5(), recipeDto.getField5()) && Objects.equals(getField6(), recipeDto.getField6()) && Objects.equals(getField7(), recipeDto.getField7()) && Objects.equals(getField8(), recipeDto.getField8());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getType(), getServings(), getActiveTime(), getTotalTime(), getOtherInstructions(), isNeedsPreparation(), getCreationDate(), getIngredients(), getUtensils(), getSteps(), getField1(), getField2(), getField3(), getField4(), getField5(), getField6(), getField7(), getField8());
    }

}
