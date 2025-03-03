package org.example.db.recipes;

import org.example.db.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.example.UtilsForSQL.setINParameterValues;

public class RecipeIngredientDao {
    static StringBuilder sqlCondition = new StringBuilder();
   // Method to fetch all RecipeIngredients
    public static void insertRecipeIngredient(int recipeId, int ingredientId, Double optimalQuantity, Double minQuantity, Double maxQuantity) {
        String sql = "INSERT INTO RECIPE_INGREDIENTS (RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, recipeId);
            ps.setInt(2, ingredientId);
            ps.setDouble(3, optimalQuantity);
            ps.setDouble(4, minQuantity);
            ps.setDouble(5, maxQuantity);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting recipe ingredient: " + e.getMessage(), e);
        }
    }

    // Method to update an existing RecipeIngredient
    public static void updateRecipeIngredient(int recipeId, int ingredientId, Double optimalQuantity, Double minQuantity, Double maxQuantity) {
        String sql = "UPDATE RECIPE_INGREDIENTS SET OPTIMAL_QUANTITY = ?, MINIMUM_QUANTITY = ?, MAXIMUM_QUANTITY = ? WHERE RECIPE_ID_FK = ? AND INGREDIENT_ID_FK = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, optimalQuantity);
            ps.setDouble(2, minQuantity);
            ps.setDouble(3, maxQuantity);
            ps.setInt(4, recipeId);
            ps.setInt(5, ingredientId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating recipe ingredient: " + e.getMessage(), e);
        }
    }

    // Method to delete a RecipeIngredient
    public static void deleteRecipeIngredient(Long recipeId, Long ingredientId) {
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
    public static RecipeIngredientDto getRecipeIngredient(int recipeId, int ingredientId) {
        String sql = "SELECT RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK = ? AND INGREDIENT_ID_FK = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, recipeId);
            ps.setInt(2, ingredientId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new RecipeIngredientDto(
                            rs.getInt("RECIPE_ID_FK"),
                        rs.getInt("INGREDIENT_ID_FK"),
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
    public static RecipeIngredientDto getRecipeIngredientByRecipeId(int recipeId) {
        String sql = "SELECT RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, recipeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new RecipeIngredientDto(
                            rs.getInt("RECIPE_ID_FK"),
                            rs.getInt("INGREDIENT_ID_FK"),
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
    public static RecipeIngredientDto getRecipeIngredientByIngredientId( int ingredientId) {
        String sql = "SELECT RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS WHERE INGREDIENT_ID_FK = ?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
                  ps.setInt(1, ingredientId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new RecipeIngredientDto(
                            rs.getInt("INGREDIENT_ID_FK"),
                            rs.getInt("INGREDIENT_ID_FK"),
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

    public static List<RecipeIngredientDto> loadAll() { // Method to fetch all RecipeIngredients
        String sql = "SELECT RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<RecipeIngredientDto> recipeIngredients = new ArrayList<>();
            while (rs.next()) {
                recipeIngredients.add(extractRecipeIngredient(rs));
            }
            return recipeIngredients;
        } catch (SQLException e) {
            throw new RuntimeException("Error loading recipe ingredients: " + e.getMessage(), e);
        }
    }
public static void buildINParametersForUnknownArrayLength(List<Integer> IDs ) {

    sqlCondition.append('(');
    for (int i = 0; i<IDs.size(); i++){
        sqlCondition.append("?");
        if ( i < IDs.size()-1)
        {sqlCondition.append(',');}
    }
    sqlCondition.append(')');
    sqlCondition.toString();

}

    public static List<RecipeIngredientDto> extractTotalIngiredientsByRecipeIds(List<Integer> recipeIDs) throws SQLException {

        buildINParametersForUnknownArrayLength(recipeIDs);

      String sql = "SELECT RECIPE_ID_FK, INGREDIENT_ID_FK, OPTIMAL_QUANTITY, MINIMUM_QUANTITY, MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK IN "+ sqlCondition;
     try( Connection connection = ConnectionManager.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
        ResultSet resultSet=null;
        setINParameterValues(recipeIDs, preparedStatement);
        resultSet = preparedStatement.executeQuery();

        List<RecipeIngredientDto> ingredintsTotals = new ArrayList<>();
            while (resultSet.next()) {
                ingredintsTotals.add(extractRecipeIngredient(resultSet));
            }
            createTotalList(ingredintsTotals);
                return ingredintsTotals;
    } catch (RuntimeException e) {
        throw new RuntimeException(e);
    }

    }

 public static List<IngredientListDto> extractByIngredientIDRecipeIngredientDtoAndTotalOptimal_Quantity(List<Integer> recipeIDs) throws SQLException {
     buildINParametersForUnknownArrayLength(recipeIDs);

   String sql="WITH TOTALS AS  (SELECT  INGREDIENT_ID_FK, SUM(OPTIMAL_QUANTITY) AS OPTIMAL_QUANTITY, SUM(MINIMUM_QUANTITY) AS MINIMUM_QUANTITY, SUM(MAXIMUM_QUANTITY) AS MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK IN \n" +
           sqlCondition +
           " GROUP     BY  INGREDIENT_ID_FK order by INGREDIENT_ID_FK) \n" +
           "SELECT TOTALS.INGREDIENT_ID_FK, INGREDIENT.INGREDIENT_NAME,  TOTALS.MINIMUM_QUANTITY, TOTALS.MAXIMUM_QUANTITY, TOTALS.OPTIMAL_QUANTITY\n" +
           "FROM INGREDIENT\n" +
           "INNER JOIN TOTALS ON TOTALS.INGREDIENT_ID_FK= INGREDIENT.INGREDIENT_ID_UQ\n";

     //  String sql = "SELECT RECIPE_ID_FK, INGREDIENT_ID_FK, SUM(OPTIMAL_QUANTITY) AS OPTIMAL_QUANTITY, SUM(MINIMUM_QUANTITY) AS MINIMUM_QUANTITY, SUM(MAXIMUM_QUANTITY) AS MAXIMUM_QUANTITY FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK IN " + sqlCondition + " GROUP BY RECIPE_ID_FK, INGREDIENT_ID_FK";
     try (Connection connection = ConnectionManager.getConnection();
          PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
         ResultSet resultSet = null;
         setINParameterValues(recipeIDs, preparedStatement);
         resultSet = preparedStatement.executeQuery();

         List<IngredientListDto> ingredintsTotals = new ArrayList<>();
         while (resultSet.next()) {
             ingredintsTotals.add(new IngredientListDto(

                 resultSet.getInt("INGREDIENT_ID_FK"),
                 resultSet.getString("INGREDIENT_NAME"),
                 resultSet.getDouble("MINIMUM_QUANTITY"),
                 resultSet.getDouble("MAXIMUM_QUANTITY"),
                 resultSet.getDouble("OPTIMAL_QUANTITY")
             ));
         }
         return ingredintsTotals;
     } catch (RuntimeException e) {
         throw new RuntimeException(e);
     }
 }
        public static List<RecipeIngredientDto> extractTotalIngiredientsByRecipeIdsSQL(List<Integer> recipeIDs) throws SQLException {

        buildINParametersForUnknownArrayLength(recipeIDs);

        String sql = "SELECT INGREDIENT_ID_FK, SUM(OPTIMAL_QUANTITY) AS OPTIMAL_QUANTITY FROM RECIPE_INGREDIENTS WHERE RECIPE_ID_FK IN "+ sqlCondition + " GROUP BY INGREDIENT_ID_FK";
        try( Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            ResultSet resultSet=null;
            setINParameterValues(recipeIDs, preparedStatement);
            resultSet = preparedStatement.executeQuery();

            List<RecipeIngredientDto> ingredintsTotals = new ArrayList<>();
            while (resultSet.next()) {
                ingredintsTotals.add(extractRecipeIngredientSmall(resultSet));
            }
            return ingredintsTotals;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public static void createTotalList(List<RecipeIngredientDto> ingredintsTotals) {

        Map<Integer, Double> totalOptimalQuantityByIngredientId = ingredintsTotals.stream()
                .collect(Collectors.groupingBy(RecipeIngredientDto::getIngredientId, Collectors.summingDouble(RecipeIngredientDto::getOptimalQuantity)));

        System.out.println(totalOptimalQuantityByIngredientId);


    }

    private static RecipeIngredientDto extractRecipeIngredientSmall(ResultSet rs) {
        try {
            return new RecipeIngredientDto(
              //     rs.getInt("RECIPE_ID_FK"),
                    rs.getInt("INGREDIENT_ID_FK"),
                  //  rs.getDouble("MINIMUM_QUANTITY"),
                  //  rs.getDouble("MAXIMUM_QUANTITY"),
                    rs.getDouble("OPTIMAL_QUANTITY")
            );
        } catch (SQLException e) {
            throw new RuntimeException("Error extracting recipe ingredient: " + e.getMessage(), e);
        }
    }
    private static RecipeIngredientDto extractRecipeIngredient(ResultSet rs) {
        try {
            return new RecipeIngredientDto(
                    rs.getInt("RECIPE_ID_FK"),
                    rs.getInt("INGREDIENT_ID_FK"),
                    rs.getDouble("MINIMUM_QUANTITY"),
                    rs.getDouble("MAXIMUM_QUANTITY"),
                    rs.getDouble("OPTIMAL_QUANTITY")
            );
        } catch (SQLException e) {
            throw new RuntimeException("Error extracting recipe ingredient: " + e.getMessage(), e);
        }
    }
}
