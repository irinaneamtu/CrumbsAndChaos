package org.example.db.recipe;

import oracle.sql.DATE;
import org.example.RecipeIngredient;
import org.example.Utensil;

import java.time.Duration;
import java.util.ArrayList;

public class RecipeDto {
    String name;
    String type;
    Double servings;
    Duration activeTime;
    Duration totalTime;
    String otherInstructions;
    boolean needsPreparation;
    DATE creationDate;
    ArrayList<RecipeIngredient> ingredients;
    ArrayList<Utensil> utensils;
    String steps;
    String field1;
    String field2;
    String field3;
    String field4;
    String field5;
    Double field6;
    Double field7;
    Double field8;

    // (RECIPE_ID_UQ,NAME, OTHERINSTRUCTIONS, ACTIVEDURATION, TOTALDURATION)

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
}
