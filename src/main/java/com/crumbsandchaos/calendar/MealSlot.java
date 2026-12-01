package com.crumbsandchaos.calendar;

import com.crumbsandchaos.recipe.RecipeCategory;

/** The five meals of a day, in order. Each slot suggests recipes from one category. */
public enum MealSlot {
    BREAKFAST("Breakfast", RecipeCategory.BREAKFAST),
    MORNING_SNACK("Morning snack", RecipeCategory.SNACK),
    LUNCH("Lunch", RecipeCategory.LUNCH),
    AFTERNOON_SNACK("Afternoon snack", RecipeCategory.SNACK),
    DINNER("Dinner", RecipeCategory.DINNER);

    private final String label;
    private final RecipeCategory suggestedCategory;

    MealSlot(String label, RecipeCategory suggestedCategory) {
        this.label = label;
        this.suggestedCategory = suggestedCategory;
    }

    public String getLabel() {
        return label;
    }

    public RecipeCategory getSuggestedCategory() {
        return suggestedCategory;
    }
}
