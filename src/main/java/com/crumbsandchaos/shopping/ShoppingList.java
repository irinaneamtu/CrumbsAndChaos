package com.crumbsandchaos.shopping;

import com.crumbsandchaos.ingredient.IngredientCategory;
import com.crumbsandchaos.store.Store;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** A shopping list made from the calendar for a date range, to buy at one store. */
@Entity
@Table(name = "shopping_list")
public class ShoppingList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    private String name;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    private String notes;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "list", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("category, name")
    private List<ShoppingListItem> items = new ArrayList<>();

    public BigDecimal getEstimatedTotal() {
        return items.stream().map(ShoppingListItem::getEstimatedCost).filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Items grouped by category (Protein, Carbohydrate, ...), in that order. Lines without a category go last. */
    public Map<String, List<ShoppingListItem>> getItemsByCategory() {
        Map<String, List<ShoppingListItem>> groups = new LinkedHashMap<>();
        for (IngredientCategory c : IngredientCategory.values()) {
            List<ShoppingListItem> inCategory = items.stream().filter(i -> i.getCategory() == c).toList();
            if (!inCategory.isEmpty()) {
                groups.put(c.getLabel(), inCategory);
            }
        }
        List<ShoppingListItem> rest = items.stream().filter(i -> i.getCategory() == null).toList();
        if (!rest.isEmpty()) {
            groups.put("Other", rest);
        }
        return groups;
    }

    public long getCheckedCount() {
        return items.stream().filter(ShoppingListItem::isChecked).count();
    }

    public void addItem(ShoppingListItem item) {
        item.setList(this);
        items.add(item);
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<ShoppingListItem> getItems() { return items; }
}
