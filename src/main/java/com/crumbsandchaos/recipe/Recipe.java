package com.crumbsandchaos.recipe;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/** A recipe. Ingredient quantities are for {@code servings} adult portions. */
@Entity
@Table(name = "recipe")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    private String name;

    @Enumerated(EnumType.STRING)
    private RecipeCategory category;

    private String description;

    private int servings = 1;

    @Column(name = "active_minutes")
    private Integer activeMinutes;

    @Column(name = "total_minutes")
    private Integer totalMinutes;

    @Column(name = "needs_prep")
    private boolean needsPrep;

    @Column(name = "prep_notes")
    private String prepNotes;

    private String utensils;

    private String steps;

    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position")
    private List<RecipeIngredient> ingredients = new ArrayList<>();

    /** Estimated cost of the whole recipe, using each ingredient's price per unit. */
    public BigDecimal getEstimatedCost() {
        BigDecimal total = BigDecimal.ZERO;
        for (RecipeIngredient ri : ingredients) {
            BigDecimal unitPrice = ri.getIngredient().getUnitPrice();
            if (unitPrice != null) {
                total = total.add(unitPrice.multiply(ri.getQuantity()));
            }
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getEstimatedCostPerServing() {
        return getEstimatedCost().divide(BigDecimal.valueOf(Math.max(servings, 1)), 2, RoundingMode.HALF_UP);
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public RecipeCategory getCategory() { return category; }
    public void setCategory(RecipeCategory category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getServings() { return servings; }
    public void setServings(int servings) { this.servings = servings; }
    public Integer getActiveMinutes() { return activeMinutes; }
    public void setActiveMinutes(Integer activeMinutes) { this.activeMinutes = activeMinutes; }
    public Integer getTotalMinutes() { return totalMinutes; }
    public void setTotalMinutes(Integer totalMinutes) { this.totalMinutes = totalMinutes; }
    public boolean isNeedsPrep() { return needsPrep; }
    public void setNeedsPrep(boolean needsPrep) { this.needsPrep = needsPrep; }
    public String getPrepNotes() { return prepNotes; }
    public void setPrepNotes(String prepNotes) { this.prepNotes = prepNotes; }
    public String getUtensils() { return utensils; }
    public void setUtensils(String utensils) { this.utensils = utensils; }
    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }
    public List<RecipeIngredient> getIngredients() { return ingredients; }
}
