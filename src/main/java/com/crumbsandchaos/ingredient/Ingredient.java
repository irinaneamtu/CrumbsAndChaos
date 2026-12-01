package com.crumbsandchaos.ingredient;

import com.crumbsandchaos.store.Store;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * An ingredient. The price is for one package of {@code packageSize} units,
 * for example 5.99 for 500 g.
 */
@Entity
@Table(name = "ingredient")
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    private String name;

    @Enumerated(EnumType.STRING)
    private IngredientCategory category;

    private String brand;

    @Enumerated(EnumType.STRING)
    private Unit unit;

    @Column(name = "package_size")
    private BigDecimal packageSize = BigDecimal.ONE;

    private BigDecimal price;

    @Column(name = "calories_per_100")
    private BigDecimal caloriesPer100;

    private String notes;

    @ManyToMany
    @JoinTable(name = "ingredient_store",
            joinColumns = @JoinColumn(name = "ingredient_id"),
            inverseJoinColumns = @JoinColumn(name = "store_id"))
    private Set<Store> stores = new LinkedHashSet<>();

    /** Price of one unit (one gram, one piece, ...), or null when no price is known. */
    public BigDecimal getUnitPrice() {
        if (price == null || packageSize == null || packageSize.signum() <= 0) {
            return null;
        }
        return price.divide(packageSize, 6, RoundingMode.HALF_UP);
    }

    public boolean isSoldAt(Store store) {
        return store != null && stores.stream().anyMatch(s -> s.getId().equals(store.getId()));
    }

    public List<Store> getSortedStores() {
        return stores.stream().sorted(Comparator.comparing(Store::getName, String.CASE_INSENSITIVE_ORDER)).toList();
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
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
    public Set<Store> getStores() { return stores; }
    public void setStores(Set<Store> stores) { this.stores = stores; }
}
