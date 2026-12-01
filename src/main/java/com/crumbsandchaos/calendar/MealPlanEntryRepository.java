package com.crumbsandchaos.calendar;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealPlanEntryRepository extends JpaRepository<MealPlanEntry, Long> {

    @EntityGraph(attributePaths = {"member", "recipe"})
    List<MealPlanEntry> findByUserIdAndPlanDateBetween(Long userId, LocalDate from, LocalDate to);

    Optional<MealPlanEntry> findByIdAndUserId(Long id, Long userId);

    boolean existsByUserIdAndPlanDateAndMealSlotAndMemberIdAndRecipeId(Long userId, LocalDate planDate,
                                                                       MealSlot mealSlot, Long memberId,
                                                                       Long recipeId);
}
