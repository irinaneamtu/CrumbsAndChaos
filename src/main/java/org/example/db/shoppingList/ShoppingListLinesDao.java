package org.example.db.shoppingList;

import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ShoppingListLinesDao {
    //create insert method for shopping list lines
    public static void insertShoppingListLines() {
        String sql = "INSERT INTO SHOPPING_LIST_LINES (SHOPPING_LIST_ID_FK, SL_LINE, PRODUCT_ID_FK, QUANTITY_NEEDED, MINIMUM_QUANTITY, NOTES, MINIMUM_EXPIRATION_DATE) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection connection = ConnectionManager.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //create select method for shopping list lines
public  void selectShoppingListLines() {
    String sql = "SELECT * FROM SHOPPING_LIST_LINES";
    try {
        Connection connection = ConnectionManager.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.executeQuery();
    } catch (SQLException e) {
        e.printStackTrace();
    }

}
//create delete method for shopping list lines
public  void deleteShoppingListLines() {
    String sql = "DELETE FROM SHOPPING_LIST_LINES WHERE SHOPPING_LIST_ID_FK = ?";
    try {
        Connection connection = ConnectionManager.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
//create update method for shopping list lines
public  void updateShoppingListLines() {
    String sql = "UPDATE SHOPPING_LIST_LINES SET SL_LINE = ? WHERE SHOPPING_LIST_ID_FK = ?";
    try {
        Connection connection = ConnectionManager.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
//create a method that returns all shopping list lines
public  void selectAllShoppingListLines() {
    String sql = "SELECT * FROM SHOPPING_LIST_LINES";
    try {
        Connection connection = ConnectionManager.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.executeQuery();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}

/**
 SHOPPING_LIST_ID_FK	NUMBER
 SL_LINE	NUMBER
 PRODUCT_ID_FK	NUMBER
 QUANTITY_NEEDED	NUMBER
 MINIMUM_QUANTITY	NUMBER
 NOTES	VARCHAR2(20 BYTE)
 MINIMUM_EXPIRATION_DATE	DATE

 */