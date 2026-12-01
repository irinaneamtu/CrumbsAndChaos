package com.crumbsandchaos.shopping;

import com.crumbsandchaos.ingredient.Ingredient;
import com.crumbsandchaos.ingredient.IngredientCategory;
import com.crumbsandchaos.ingredient.Unit;
import jakarta.persistence.*;
import java.math.BigDecimal;

/** One line of a shopping list. Name, unit and category are copied from the ingredient. */
@Entity
@Table(name = "shopping_list_item")
public class ShoppingListItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "list_id")
    private ShoppingList list;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;

    private String name;

    @Enumerated(EnumType.STRING)
    private IngredientCategory category;

    private BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    private Unit unit;

    private Integer packages;

    @Column(name = "estimated_cost")
    private BigDecimal estimatedCost;

    @Column(name = "available_in_store")
    private boolean availableInStore = true;

    private boolean checked;

    public Long getId() { return id; }
    public ShoppingList getList() { return list; }
    public void setList(ShoppingList list) { this.list = list; }
    public Ingredient getIngredient() { return ingredient; }
    public void setIngredient(Ingredient ingredient) { this.ingredient = ingredient; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public IngredientCategory getCategory() { return category; }
    public void setCategory(IngredientCategory category) { this.category = category; }
    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
    public Unit getUnit() { return unit; }
    public void setUnit(Unit unit) { this.unit = unit; }
    public Integer getPackages() { return packages; }
    public void setPackages(Integer packages) { this.packages = packages; }
    public BigDecimal getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(BigDecimal estimatedCost) { this.estimatedCost = estimatedCost; }
    public boolean isAvailableInStore() { return availableInStore; }
    public void setAvailableInStore(boolean availableInStore) { this.availableInStore = availableInStore; }
    public boolean isChecked() { return checked; }
    public void setChecked(boolean checked) { this.checked = checked; }
}
