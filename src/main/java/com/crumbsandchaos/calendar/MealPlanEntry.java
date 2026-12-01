package com.crumbsandchaos.calendar;

import com.crumbsandchaos.family.FamilyMember;
import com.crumbsandchaos.recipe.Recipe;
import jakarta.persistence.*;
import java.time.LocalDate;

/** One calendar entry: on this day, at this meal, this family member eats this recipe. */
@Entity
@Table(name = "meal_plan_entry")
public class MealPlanEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "plan_date")
    private LocalDate planDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "meal_slot")
    private MealSlot mealSlot;

    @ManyToOne(optional = false)
    @JoinColumn(name = "member_id")
    private FamilyMember member;

    @ManyToOne(optional = false)
    @JoinColumn(name = "recipe_id")
    private Recipe recipe;

    private String notes;

    public MealPlanEntry() {
    }

    public MealPlanEntry(Long userId, LocalDate planDate, MealSlot mealSlot, FamilyMember member, Recipe recipe,
                         String notes) {
        this.userId = userId;
        this.planDate = planDate;
        this.mealSlot = mealSlot;
        this.member = member;
        this.recipe = recipe;
        this.notes = notes;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public LocalDate getPlanDate() { return planDate; }
    public void setPlanDate(LocalDate planDate) { this.planDate = planDate; }
    public MealSlot getMealSlot() { return mealSlot; }
    public void setMealSlot(MealSlot mealSlot) { this.mealSlot = mealSlot; }
    public FamilyMember getMember() { return member; }
    public void setMember(FamilyMember member) { this.member = member; }
    public Recipe getRecipe() { return recipe; }
    public void setRecipe(Recipe recipe) { this.recipe = recipe; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
