package org.example.db.recipes;

import org.example.db.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class RecipeDao {

    public static Optional<RecipeDto> loadById(int id) throws SQLException {

        String sql = "SELECT RECIPE_ID_UQ, RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION, CREATIONDATE, USER_ID_FK FROM RECIPE WHERE RECIPE_ID_UQ = ?";

        try (Connection conn = ConnectionManager.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(extractRecipes(rs)) : Optional.empty();
                } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }

         catch (SQLException e) {
            throw new RuntimeException("Error loading recipe with id: " + id, e);
        }
    }

   public static List<RecipeDto> loadAll() {

      String sql = "SELECT RECIPE_ID_UQ, RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION, CREATIONDATE, USER_ID_FK FROM RECIPE order by RECIPE_ID_UQ desc";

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
    public static List<Integer> loadAllRecipeIDs() {

        String sql = "SELECT RECIPE_ID_UQ FROM RECIPE order by RECIPE_ID_UQ desc";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Integer> recipes = new ArrayList<>();
            while (rs.next()) {
                recipes.add(rs.getInt("RECIPE_ID_UQ"));
            }
            return recipes;

        } catch (SQLException e) {
            throw new RuntimeException("Error loading recipes: " + e.getMessage(), e);
        }
    }


    public static List<Map<Integer, String>> loadAllRecipeIDsAndNames() {

        String sql = "SELECT RECIPE_ID_UQ, RECIPE_NAME FROM RECIPE order by RECIPE_NAME asc";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Map<Integer, String>> recipesIDsAndNames = new ArrayList<>();
            while (rs.next()) {
              recipesIDsAndNames.add(Map.of(
                      rs.getInt("RECIPE_ID_UQ"),
                      rs.getString("RECIPE_NAME")
              ));
            }
            return recipesIDsAndNames;

        } catch (SQLException e) {
            throw new RuntimeException("Error loading recipes: " + e.getMessage(), e);
        }
    }

    public static List<RecipeDto> loadAllRecipeIDsAndNamesDto() {

        String sql = "SELECT RECIPE_ID_UQ, RECIPE_NAME FROM RECIPE order by RECIPE_NAME asc";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<RecipeDto> recipesIDsAndNames = new ArrayList<>();
            while (rs.next()) {
                recipesIDsAndNames.add(extractRecipesIDsAndName(rs));
            }
            return recipesIDsAndNames;

        } catch (SQLException e) {
            throw new RuntimeException("Error loading recipes: " + e.getMessage(), e);
        }
    }
   private static RecipeDto extractRecipes(ResultSet rs) throws SQLException {
      return new RecipeDto(
             rs.getInt("RECIPE_ID_UQ"),
              rs.getString("RECIPE_NAME"),
      rs.getString("RECIPE_TYPE"),
        rs.getDouble("SERVINGS"),
        rs.getInt("ACTIVEDURATION"),
        rs.getInt("TOTALDURATION"),
        rs.getString("OTHERINSTRUCTIONS"),
        rs.getBoolean("NEEDSPREPARATION"),
        rs.getString("CREATIONDATE"),
        rs.getString("USER_ID_FK")        );
   }
    private static RecipeDto extractRecipesID(ResultSet rs) throws SQLException {
        return new RecipeDto(
                rs.getInt("RECIPE_ID_UQ"),
                rs.getString("RECIPE_NAME"),
                rs.getString("RECIPE_TYPE"),
                rs.getDouble("SERVINGS"),
                rs.getInt("ACTIVEDURATION"),
                rs.getInt("TOTALDURATION"),
                rs.getString("OTHERINSTRUCTIONS"),
                rs.getBoolean("NEEDSPREPARATION"),
                rs.getString("CREATIONDATE"),
                rs.getString("USER_ID_FK")        );

    }
    private static RecipeDto extractRecipesIDsAndName(ResultSet rs) throws SQLException {
        return new RecipeDto(
                rs.getInt("RECIPE_ID_UQ"),
                rs.getString("RECIPE_NAME"));

    }
   public static void insert(RecipeDto recipe) {

      String sql = "INSERT INTO RECIPE (RECIPE_NAME, RECIPE_TYPE, SERVINGS, ACTIVEDURATION, TOTALDURATION, OTHERINSTRUCTIONS, NEEDSPREPARATION, CREATIONDATE, USER_ID_FK)"
               + "VALUES (?,?,?,?,?,?,?,?,?)";

      try (Connection conn = ConnectionManager.getConnection();
           PreparedStatement ps = conn.prepareStatement(sql)) {

          ps.setString(1, recipe.getName());
          ps.setString(2, recipe.getType());
          ps.setDouble(3, recipe.getServings());
          ps.setInt(4, recipe.getActiveDuration());
          ps.setInt(5, recipe.getTotalTime());
          ps.setString(6, recipe.getInstructions());
          ps.setBoolean(7, recipe.isPreparationRequired());
          ps.setDate(8, Date.valueOf(recipe.getCreationDate()));
          ps.setString(9, recipe.getUserIdFk());

          int affectedRows = ps.executeUpdate();
          if (affectedRows == 0) {
              throw new RuntimeException("Error saving recipe: no rows affected");
          } else if (affectedRows > 1) {
              throw new RuntimeException("Error saving recipe: more than one row affected");
          }

        } catch (SQLException e) {
         throw new RuntimeException("Error saving recipe: " + e.getMessage(), e);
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
            ps.setInt(10, recipe.getId());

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
    public static void delete(int id) {
        String sql = "DELETE FROM RECIPE WHERE RECIPE_ID_UQ = ?";


        try (Connection conn = ConnectionManager.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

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


    public static String loadRecipeNameById(Integer recipeId) {
        String sql = "SELECT RECIPE_NAME FROM RECIPE WHERE RECIPE_ID_UQ = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, recipeId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("RECIPE_NAME") : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error loading recipe name by id: " + e.getMessage(), e);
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

"CREATE SEQUENCE ADMIN.recipe_sequence 
    START WITH 1000 
    INCREMENT BY 1"
	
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
