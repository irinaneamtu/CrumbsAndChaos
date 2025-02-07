package org.example.db.recipes;

import org.example.db.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class RecipeDao {

    public static RecipeDto loadById(String id) {

        String sql = "SELECT RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION, CREATIONDATE, USER_ID_FK FROM RECIPE WHERE RECIPE_ID_UQ = ?";

        try (Connection conn = ConnectionManager.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                return extractRecipes(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error loading recipe with id: " + id, e);
        }
        return null;
    }
   public static List<RecipeDto> loadAll() {

      String sql = "SELECT RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION, CREATIONDATE, USER_ID_FK FROM RECIPE";

      try (Connection conn = ConnectionManager.getConnection();
           PreparedStatement ps = conn.prepareStatement(sql);
           ResultSet rs = ps.executeQuery()) {

         List<RecipeDto> recipes = new ArrayList<>();
         while (rs.next()) {
            recipes.add(extractRecipes(rs));
         }
         return recipes;

      } catch (SQLException e) {
         throw new RuntimeException("Error loading recipes: " + e.getMessage(), e);
      }
   }

   private static RecipeDto extractRecipes(ResultSet rs) throws SQLException {
      return new RecipeDto(
              rs.getString("RECIPE_NAME"),
      rs.getString("RECIPE_TYPE"),
        rs.getDouble("SERVINGS"),
        rs.getInt("ACTIVEDURATION"),
        rs.getInt("TOTALDURATION"),
        rs.getString("OTHERINSTRUCTIONS"),
        rs.getBoolean("NEEDSPREPARATION"),
        rs.getDate("CREATIONDATE").toLocalDate(),
        rs.getString("USER_ID_FK")        );
   }
   public static long insert(RecipeDto recipe) {

      String sql = "INSERT INTO RECIPE (RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION, CREATIONDATE, USER_ID_FK)"
               + "VALUES (?,?,?,?,?,?,?,?,?)";

      try (Connection conn = ConnectionManager.getConnection();
           PreparedStatement ps = conn.prepareStatement(sql)) {

         ps.setString(1, recipe.getName());
         ps.setString(2, recipe.getType());
         ps.setDouble(3,recipe.getServings());
         ps.setInt(4,recipe.getActiveDuration());
         ps.setInt(5,recipe.getTotalTime());
         ps.setString(6,recipe.getInstructions());
         ps.setBoolean(7, recipe.isPreparationRequired());
         ps.setDate(8, Date.valueOf(recipe.getCreationDate()));
            ps.setString(9, recipe.getUserIdFk());

         int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new RuntimeException("Error saving recipe: no rows affected");
            }  else if (affectedRows > 1) {
                throw new RuntimeException("Error saving recipe: more than one row affected");
            }
         throw new RuntimeException("Error saving recipe: failed to get the id of the new recipe");

      } catch (SQLException e) {
         //translate some expected errors to user-friendly messages
         String details = e.getMessage().contains("UNIQUE constraint failed: RECIPE.ID") ?
                 "a recipe with same ID already exists" :
                 e.getMessage();
         throw new RuntimeException("Error saving new recipe: " + details, e);
      }
   }

   //create update method
    public static void update(RecipeDto recipe) {
        String sql = "UPDATE RECIPE SET RECIPE_NAME = ?, RECIPE_TYPE = ?, SERVINGS = ?, ACTIVEDURATION = ?, TOTALDURATION = ?, OTHERINSTRUCTIONS = ?, NEEDSPREPARATION = ?, CREATIONDATE = ?, USER_ID_FK = ? WHERE RECIPE_ID_UQ = ?";

        try (Connection conn = ConnectionManager.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, recipe.getName());
            ps.setString(2, recipe.getType());
            ps.setDouble(3,recipe.getServings());
            ps.setInt(4,recipe.getActiveDuration());
            ps.setInt(5,recipe.getTotalTime());
            ps.setString(6,recipe.getInstructions());
            ps.setBoolean(7, recipe.isPreparationRequired());
            ps.setDate(8, Date.valueOf(recipe.getCreationDate()));
            ps.setString(9, recipe.getUserIdFk());
            ps.setString(10, recipe.getId());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new RuntimeException("Error updating recipe: no rows affected");
            } else if (affectedRows > 1) {
                throw new RuntimeException("Error updating recipe: more than one row affected");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating recipe: " + e.getMessage(), e);
        }
    }
    //create delete method
    public static void delete(String id) {
        String sql = "DELETE FROM RECIPE WHERE RECIPE_ID_UQ = ?";

        try (Connection conn = ConnectionManager.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new RuntimeException("Error deleting recipe: no rows affected");
            } else if (affectedRows > 1) {
                throw new RuntimeException("Error deleting recipe: more than one row affected");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting recipe: " + e.getMessage(), e);
        }
    }




}


/*
RECIPE_ID_UQ	NUMBER(5,0)
RECIPE_NAME	VARCHAR2(4000 BYTE)
RECIPE_TYPE	VARCHAR2(4000 BYTE)
SERVINGS	NUMBER
ACTIVEDURATION	NUMBER
TOTALDURATION	NUMBER
OTHERINSTRUCTIONS	VARCHAR2(4000 BYTE)
NEEDSPREPARATION	VARCHAR2(5 BYTE)
CREATIONDATE	DATE
FIELD2	VARCHAR2(4000 BYTE)
FIELD3	VARCHAR2(4000 BYTE)
FIELD4	VARCHAR2(4000 BYTE)
FIELD5	VARCHAR2(4000 BYTE)
FIELD6	NUMBER
FIELD7	NUMBER
FIELD8	NUMBER
USER_ID_FK	VARCHAR2(20 BYTE)



create table RECIPE (
    RECIPE_ID_UQ number(5) not null constraint recipe_pk primary key,
    RECIPE_NAME varchar2(4000) not null,
	RECIPE_TYPE varchar2(4000),
	SERVINGS number,
    ACTIVEDURATION number,
    TOTALDURATION number,
	OTHERINSTRUCTIONS varchar2(4000),
	NEEDSPREPARATION varchar2(5),
	CREATIONDATE DATE,
	FIELD1 varchar2(4000),
	FIELD2 varchar2(4000),
	FIELD3 varchar2(4000),
	FIELD4 varchar2(4000),
	FIELD5 varchar2(4000),
	FIELD6 number,
	FIELD7 number,
	FIELD8 number
);

create or replace trigger ADMIN.biu_recipe
before insert or update on RECIPE
for each row
begin
    if inserting then
        if :new.RECIPE_ID_UQ is null then
            :new.RECIPE_ID_UQ := recipe_sequence.nextval;
        end if;
    end if;
    if updating then
         null;
    end if;
end;

// TODO SQL ID not working for trigger
insert into recipe  (RECIPE_NAME, OTHERINSTRUCTIONS, ACTIVEDURATION, TOTALDURATION)
values ('Cotlet de porc','Over night preparation', 1, 4);
// insert working
insert into recipe  (RECIPE_ID_UQ,RECIPE_NAME, OTHERINSTRUCTIONS, ACTIVEDURATION, TOTALDURATION)
values (12345,'Cotlet de porc','Over night preparation', 1, 4);

insert into recipe (RECIPE_ID_UQ , RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION , CREATIONDATE )
values (11111,'Pui la cuptor','Cina;Pranz;', 4, 30, 90, 'No instructions', 'No', (DATE '2024-11-15'));

insert into recipe (RECIPE_ID_UQ , RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION , CREATIONDATE )
values (11112,'Cotlet de porc','Cina;Pranz;', 4, 30, 90, 'No instructions', 'No', (DATE '2024-12-20'));
 */