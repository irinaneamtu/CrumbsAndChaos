package com.crumbsandchaos.recipe;

import java.math.BigDecimal;

/** One ingredient row in the recipe form. Empty rows are ignored. */
public class RecipeIngredientRow {

    private Long ingredientId;
    private BigDecimal quantity;
    private String note;

    public RecipeIngredientRow() {
    }

    public RecipeIngredientRow(Long ingredientId, BigDecimal quantity, String note) {
        this.ingredientId = ingredientId;
        this.quantity = quantity;
        this.note = note;
    }

    public boolean isEmpty() {
        return ingredientId == null && quantity == null;
    }

    public Long getIngredientId() { return ingredientId; }
    public void setIngredientId(Long ingredientId) { this.ingredientId = ingredientId; }
    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
