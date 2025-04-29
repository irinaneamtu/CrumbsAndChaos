package org.example.db.ingredients;

import java.util.Objects;

public class IngredientDto {
    Integer ingredient_id_uq;
    String ingredient_name;

    public IngredientDto(String ingredient_name) {
        this.ingredient_name = ingredient_name;
    }
    public IngredientDto(Integer ingredient_id_uq, String ingredient_name) {
        this.ingredient_id_uq = ingredient_id_uq;
        this.ingredient_name = ingredient_name;
    }

    public Integer getIngredient_id_uq() {
        return ingredient_id_uq;
    }

    public void setIngredient_id_uq(Integer ingredient_id_uq) {
        this.ingredient_id_uq = ingredient_id_uq;
    }

    public String getIngredient_name() {
        return ingredient_name;
    }

    public void setIngredient_name(String ingredient_name) {
        this.ingredient_name = ingredient_name;
    }

    @Override
    public String toString() {
        return "IngredientDto{" +
                "ingredient_id_uq=" + ingredient_id_uq +
                ", ingredient_name='" + ingredient_name + '\'' +
                '}';
    }
}
