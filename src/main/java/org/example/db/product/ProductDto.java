package org.example.db.product;

import org.example.db.ingredients.IngredientDto;

import java.util.Date;

public class ProductDto {
  private  Integer productId;
    private String productName;
    private IngredientDto ingredientDto;
    private String store;
    private int rating;
  //  private Date expirationDate;
    private Date expirationTime;
    private Integer packageQuantity;

    public ProductDto(Integer productId, String productName, IngredientDto ingredientDto, String store, int rating, Date expirationTime, Integer packageQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.ingredientDto = ingredientDto;
        this.store = store;
        this.rating = rating;
        this.expirationTime = expirationTime;
        this.packageQuantity = packageQuantity;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public IngredientDto getIngredientDto() {
        return ingredientDto;
    }

    public void setIngredientDto(IngredientDto ingredientDto) {
        this.ingredientDto = ingredientDto;
    }

    public String getStore() {
        return store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Date getExpirationTime() {
        return expirationTime;
    }

    public void setExpirationTime(Date expirationTime) {
        this.expirationTime = expirationTime;
    }

    public Integer getPackageQuantity() {
        return packageQuantity;
    }

    public void setPackageQuantity(Integer packageQuantity) {
        this.packageQuantity = packageQuantity;
    }
}
