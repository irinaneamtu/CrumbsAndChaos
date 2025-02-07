package org.example.db.product;

public class ProductDto {
    private  Integer productId;
    private String productName;
    private long ingredient_id_uq;
    private String brand;
    private Integer packageQuantity;
    private Integer validity;
    private String store;
    private int rating;

    public ProductDto(Integer productId, String productName, long ingredient_id_uq, String brand, Integer packageQuantity, Integer validity, String store, int rating) {
        this.productId = productId;
        this.productName = productName;
        this.ingredient_id_uq = ingredient_id_uq;
        this.brand = brand;
        this.packageQuantity = packageQuantity;
        this.validity = validity;
        this.store = store;
        this.rating = rating;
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

    public long getIngredient_id_uq() {
        return ingredient_id_uq;
    }

    public void setIngredient_id_uq(long ingredient_id_uq) {
        this.ingredient_id_uq = ingredient_id_uq;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Integer getPackageQuantity() {
        return packageQuantity;
    }

    public void setPackageQuantity(Integer packageQuantity) {
        this.packageQuantity = packageQuantity;
    }

    public Integer getValidity() {
        return validity;
    }

    public void setValidity(Integer validity) {
        this.validity = validity;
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

    public long getIngredientId() {
                            return ingredient_id_uq;
    }
}
