package com.crumbsandchaos.recipe;

public enum RecipeCategory {
    BREAKFAST("Breakfast"),
    LUNCH("Lunch"),
    SNACK("Snack"),
    DINNER("Dinner");

    private final String label;

    RecipeCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
