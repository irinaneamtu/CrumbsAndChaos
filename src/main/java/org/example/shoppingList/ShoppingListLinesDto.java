package org.example.shoppingList;

import org.example.db.product.ProductDto;

import java.util.Date;

public class ShoppingListLinesDto {
    private ShoppingListDto shoppingListDto;
    private Integer lineNumber;
    private ProductDto productDto;
    private Double quantityNeeded;
    private Double minimum_quantity;
    private String notes;
    // private Date minimumExpirationDate;

}
