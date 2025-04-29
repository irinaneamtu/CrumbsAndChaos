package org.example.db.ingredients;

import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class IngredientDao {
    private static IngredientDto extractIngredient(ResultSet rs) throws SQLException {
        return new IngredientDto(
                rs.getInt("INGREDIENT_ID_UQ"),
                rs.getString("INGREDIENT_NAME"));

    }
    public static List<IngredientDto> loadAll() {

        String sql = "SELECT * FROM INGREDIENT"+
                " ORDER BY INGREDIENT_NAME ASC";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<IngredientDto> ingredients = new ArrayList<>();
            while (rs.next()) {
                ingredients.add(extractIngredient(rs));
            }
            return ingredients;

        } catch (SQLException e) {
            throw new RuntimeException("Error loading INGREDIENT: " + e.getMessage(), e);
        }
    }

    public static void deleteIngredient(int ingredientId) {

    }
    public static boolean isIngredientAlreadyUsed(String ingredientName) {
        boolean checkIngredient = false;
        String sql = "SELECT * FROM INGREDIENT WHERE INGREDIENT_NAME =?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ingredientName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                checkIngredient = true;
            }
            return checkIngredient;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }



    public static Optional<IngredientDto> loadById(Integer ingredientIdUq) {
        String sql = "SELECT * FROM INGREDIENT WHERE INGREDIENT_ID_UQ =?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ingredientIdUq);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(extractIngredient(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error loading ingredient " + ingredientIdUq + ": " + e.getMessage(), e);
        }
    }
    public static void updateIngredient(IngredientDto ingredient) {
        String sql = "UPDATE INGREDIENT SET INGREDIENT_NAME = ? WHERE INGREDIENT_ID_UQ = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ingredient.getIngredient_name());
            ps.setLong(2, ingredient.getIngredient_id_uq());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }


    public static void insertNewIngredient(IngredientDto ingredientForInsert) {
        String sql = "INSERT INTO INGREDIENT (INGREDIENT_NAME) VALUES (?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ingredientForInsert.getIngredient_name());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static void delete(Integer ingredientIdUq) {
    }
}

    
/**
 *
 *
 ------------------------------------------------------------------------------------------
 "CREATE TABLE ADMIN.INGREDIENT
 (
 INGREDIENT_ID_UQ NUMBER (5) GENERATED ALWAYS AS IDENTITY
 ( START WITH 1 CACHE 20 ) ,
 INGREDIENT_NAME  VARCHAR2 (4000)  NOT NULL ,
 PACKAGEQUANTITY  NUMBER ,
 EXPIRATIONDATE   DATE ,
 EXPIRATIONTIME   NUMBER ,
 FIELD1           VARCHAR2 (4000) ,
 FIELD2           VARCHAR2 (4000) ,
 FIELD3           VARCHAR2 (4000) ,
 FIELD4           VARCHAR2 (4000) ,
 FIELD5           VARCHAR2 (4000) ,
 FIELD6           NUMBER ,
 FIELD7           NUMBER ,
 FIELD8           NUMBER
 )
 TABLESPACE DATA
 LOGGING"
 "ALTER TABLE ADMIN.INGREDIENT
 ADD CONSTRAINT INGREDIENT_PK PRIMARY KEY ( INGREDIENT_ID_UQ )
 USING INDEX LOGGING"



insert into INGREDIENT (INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Cotlet de porc',500);
    insert into INGREDIENT (INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Cimbru',500);
    insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Usturoi',1);
    insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Sare',1);
    insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Piper',1);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values ( 'Piept de pui dezosat',500);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values ( 'Boia de ardei dulce',500);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values ('Oregano uscat',1);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values ( 'Ulei de masline',1);

 */

// TODO Add unitate masura pt ingrediente, ex oregano 1 lingura sau oregano 20 grame, sau o metoda care ca calculeze ambele