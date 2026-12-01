package com.crumbsandchaos.ingredient;

public enum IngredientCategory {
    PROTEIN("Protein"),
    CARBOHYDRATE("Carbohydrate"),
    FIBER("Fiber"),
    FAT("Fat"),
    OTHER("Other");

    private final String label;

    IngredientCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
