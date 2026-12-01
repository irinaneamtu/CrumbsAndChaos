package com.crumbsandchaos.shopping;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;

/** What the "new shopping list" form sends. */
public class ShoppingListForm {

    @NotBlank
    @Size(max = 150)
    private String name;

    /** The store you want to buy from. */
    @NotNull(message = "Choose a store")
    private Long storeId;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;

    /** Family members to shop for. */
    private List<Long> memberIds = new ArrayList<>();

    @Size(max = 500)
    private String notes;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public List<Long> getMemberIds() { return memberIds; }
    public void setMemberIds(List<Long> memberIds) { this.memberIds = memberIds; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
