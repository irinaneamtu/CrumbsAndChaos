package org.example.db.shoppingList;

import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static java.sql.Date.*;

public class ShoppingListDao {
    //create insert query for shopping list
    public void insertShoppingList(ShoppingListDto shoppingListDto) {
        String sql = "INSERT INTO SHOPPING_LIST (SHOPPING_LIST_ID, CREATION_DATE, RECIPE, USER_ID_FK) VALUES (?, ?, ?, ?)";
        try {
            Connection connection = ConnectionManager.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1, shoppingListDto.getShoppingListId());
            preparedStatement.setDate(2, shoppingListDto.getCreationDate());
            preparedStatement.setString(3, String.valueOf(shoppingListDto.getRecipe()));
            preparedStatement.setString(4, shoppingListDto.getUserIdFk());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void selectShoppingList() {
        String sql = "SELECT * FROM SHOPPING_LIST";
        try {
            Connection connection = ConnectionManager.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteShoppingList() {
        String sql = "DELETE FROM SHOPPING_LIST WHERE SHOPPING_LIST_ID = ?";
        try {
            Connection connection = ConnectionManager.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateShoppingList() {
        String sql = "UPDATE SHOPPING_LIST SET RECIPE = ? WHERE SHOPPING_LIST_ID = ?";
        try {
            Connection connection = ConnectionManager.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void selectAllShoppingLists() {
        String sql = "SELECT * FROM SHOPPING_LIST";
        try {
            Connection connection = ConnectionManager.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    //create select query for shopping list
    //create delete query for shopping list
    //create update query for shopping list
    //create a method that returns all shopping lists



}


/**
 SHOPPING_LIST_ID	NUMBER
 CREATION_DATE	DATE
 RECIPE	VARCHAR2(20 BYTE)
 USER_ID_FK	VARCHAR2(20 BYTE)

 */