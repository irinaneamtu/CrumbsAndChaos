package org.example.db.product;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {
    // create insert method
public static ProductDto extractProduct(ResultSet rs) throws SQLException {
        return new ProductDto(
                rs.getInt("PRODUCT_ID"),
                rs.getString("PRODUCT_NAME"),
                rs.getLong("INGREDIENT_ID"),
                rs.getString("BRAND"),
                rs.getInt("PACKAGE_QUANTITY"),
                rs.getInt("VALIDITY"),
                rs.getString("STORE"),
                rs.getInt("RATING"));
 }
     public ProductDto selectProductById(int productId) throws SQLException {
        String query = "SELECT * FROM PRODUCTS WHERE PRODUCT_ID = ?";

         try   (Connection conn = ConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(query);
                ResultSet rs = ps.executeQuery()) {
            ps.setInt(1, productId);

                if (rs.next()) {
                    return extractProduct(rs);
                }
            }
         return null;
        }



    public void insertProduct(ProductDto product) throws SQLException {
        String query = "INSERT INTO PRODUCTS (PRODUCT_ID, PRODUCT_NAME, INGREDIENT_ID, BRAND, PACKAGE_QUANTITY, VALIDITY, STORE, RATING) VALUES (?,?,?,?,?,?,?,?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setLong(3, product.getIngredientId());
            ps.setString(4, product.getBrand());
            ps.setInt(5, product.getPackageQuantity());
            ps.setInt(6, product.getValidity());
            ps.setString(7, product.getStore());
            ps.setInt(8, product.getRating());
            ps.executeUpdate();
        }
    }
    public void updateProduct(ProductDto product) throws SQLException {
        String query = "UPDATE PRODUCTS SET PRODUCT_NAME = ?, INGREDIENT_ID = ?, BRAND = ?, PACKAGE_QUANTITY = ?, VALIDITY = ?, STORE = ?, RATING = ? WHERE PRODUCT_ID = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, product.getProductName());
            ps.setLong(2, product.getIngredientId());
            ps.setString(3, product.getBrand());
            ps.setInt(4, product.getPackageQuantity());
            ps.setInt(5, product.getValidity());
            ps.setString(6, product.getStore());
            ps.setInt(7, product.getRating());
            ps.setInt(8, product.getProductId());
            ps.executeUpdate();
        }
    }
    public void deleteProduct(int productId) throws SQLException {
        String query = "DELETE FROM PRODUCTS WHERE PRODUCT_ID = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, productId);
            ps.executeUpdate();
        }
    }

    public List<ProductDto> loadAll() throws SQLException {
        String query = "SELECT * FROM PRODUCTS";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            List<ProductDto> products = new ArrayList<>();
            while (rs.next()) {
                products.add(extractProduct(rs));
            }
            return products;
        }
    }
    public boolean isProductAlreadyUsed(int productId) throws SQLException {
        String query = "SELECT * FROM RECIPES WHERE PRODUCT_ID = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }



}
//PRODUCT_ID	NUMBER
//PRODUCT_NAME	VARCHAR2(128 BYTE)
//INGREDIENT_ID	NUMBER
//BRAND	VARCHAR2(20 BYTE)
//PACKAGE_QUANTITY	NUMBER
//VALIDITY	NUMBER
//STORE	VARCHAR2(20 BYTE)
//RATING	VARCHAR2(20 BYTE)


