package com.crumbsandchaos.calendar;

import java.util.List;

/**
 * What is planned for one meal of one day, grouped by recipe:
 * e.g. "Lunch: Red lentil soup (Ana, Mihai, Sofia)".
 */
public record SlotSummary(MealSlot slot, List<RecipeGroup> recipes) {

    public record RecipeGroup(Long recipeId, String recipeName, List<String> memberNames) {

        public String getMembersText() {
            return String.join(", ", memberNames);
        }
    }
}
