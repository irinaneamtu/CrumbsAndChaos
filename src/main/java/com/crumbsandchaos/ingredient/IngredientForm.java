package com.crumbsandchaos.ingredient;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** What the add/edit ingredient form sends. */
public class IngredientForm {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotNull
    private IngredientCategory category;

    @Size(max = 100)
    private String brand;

    @NotNull
    private Unit unit = Unit.G;

    @NotNull
    @DecimalMin(value = "0.01", message = "Must be greater than 0")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal packageSize = BigDecimal.ONE;

    @DecimalMin(value = "0.00")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal price;

    @DecimalMin(value = "0.0")
    @Digits(integer = 6, fraction = 1)
    private BigDecimal caloriesPer100;

    @Size(max = 500)
    private String notes;

    private List<Long> storeIds = new ArrayList<>();

    public static IngredientForm from(Ingredient i) {
        IngredientForm f = new IngredientForm();
        f.name = i.getName();
        f.category = i.getCategory();
        f.brand = i.getBrand();
        f.unit = i.getUnit();
        f.packageSize = i.getPackageSize();
        f.price = i.getPrice();
        f.caloriesPer100 = i.getCaloriesPer100();
        f.notes = i.getNotes();
        f.storeIds = new ArrayList<>(i.getStores().stream().map(s -> s.getId()).toList());
        return f;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public IngredientCategory getCategory() { return category; }
    public void setCategory(IngredientCategory category) { this.category = category; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public Unit getUnit() { return unit; }
    public void setUnit(Unit unit) { this.unit = unit; }
    public BigDecimal getPackageSize() { return packageSize; }
    public void setPackageSize(BigDecimal packageSize) { this.packageSize = packageSize; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public BigDecimal getCaloriesPer100() { return caloriesPer100; }
    public void setCaloriesPer100(BigDecimal caloriesPer100) { this.caloriesPer100 = caloriesPer100; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public List<Long> getStoreIds() { return storeIds; }
    public void setStoreIds(List<Long> storeIds) { this.storeIds = storeIds; }
}
