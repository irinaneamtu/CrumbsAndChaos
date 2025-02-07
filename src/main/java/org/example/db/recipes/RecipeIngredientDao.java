package org.example.db.recipes;

import org.example.db.ingredients.IngredientDto;

import java.util.Objects;
import org.example.db.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecipeIngredientDao {
   // Method to fetch all RecipeIngredients
    public void insertRecipeIngredient(Long recipeId, Long ingredientId, Double optimalQuantity, Double minQuantity, Double maxQuantity) {
        String sql = "INSERT INTO RECIPE_INGREDIENTS (RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, recipeId);
            ps.setLong(2, ingredientId);
            ps.setDouble(3, optimalQuantity);
            ps.setDouble(4, minQuantity);
            ps.setDouble(5, maxQuantity);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting recipe ingredient: " + e.getMessage(), e);
        }
    }

    // Method to update an existing RecipeIngredient
    public void updateRecipeIngredient(Long recipeId, Long ingredientId, Double optimalQuantity, Double minQuantity, Double maxQuantity) {
        String sql = "UPDATE RECIPE_INGREDIENTS SET OPTIMAL_QUANTITY = ?, MINIMUM_QUANTITY = ?, MAXIMUM_QUANTITY = ? WHERE RECIPE_ID_FK = ? AND INGREDIENT_ID_FK = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, optimalQuantity);
            ps.setDouble(2, minQuantity);
            ps.setDouble(3, maxQuantity);
            ps.setLong(4, recipeId);
            ps.setLong(5, ingredientId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating recipe ingredient: " + e.getMessage(), e);
        }
    }

    // Method to delete a RecipeIngredient
    public void deleteRecipeIngredient(Long recipeId, Long ingredientId) {
        String sql = "DELETE FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK = ? AND INGREDIENT_ID_FK = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, recipeId);
            ps.setLong(2, ingredientId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting recipe ingredient: " + e.getMessage(), e);
        }
    }

    // Method to fetch a RecipeIngredient
    public RecipeIngredientDto getRecipeIngredient(Long recipeId, Long ingredientId) {
        String sql = "SELECT RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK = ? AND INGREDIENT_ID_FK = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, recipeId);
            ps.setLong(2, ingredientId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new RecipeIngredientDto(
                        rs.getLong("INGREDIENT_ID_FK"),
                        rs.getDouble("MINIMUM_QUANTITY"),
                        rs.getDouble("MAXIMUM_QUANTITY"),
                        rs.getDouble("OPTIMAL_QUANTITY")
                    );
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching recipe ingredient: " + e.getMessage(), e);
        }
    }

}


 /**
 RECIPE_ID_FK	NUMBER
 INGREDIENT_ID_FK	NUMBER
 OPTIMAL_QUANTITY	NUMBER
 MINIMUM_QUANTITY	NUMBER
 MAXIMUM_QUANTITY	NUMBER

 */



/**
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21117, 500);
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21118, 1);
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21119, 1);
 insert into RECIPE_INGREDIENTS (RECIPE,INGREDIENT, QUANTITY)
 values  (11111, 21110, 3);
  SELECT * FROM INGREDIENT;
 */