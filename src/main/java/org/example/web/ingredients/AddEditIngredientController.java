package org.example.web.ingredients;

import io.javalin.http.Context;
import org.example.db.ingredients.IngredientDao;
import org.example.db.ingredients.IngredientDto;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.web.users.UsersController;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import static org.example.app.Main.INGREDIENTS_PAGE;
import static org.example.app.Main.RECIPES_PAGE;
import static org.example.web.ingredients.IngredientsListController.renderIngredientsPage;

/**
 * Handles the user interaction for adding or updating a recipe.
 *
 *
 *
 */
public class AddEditIngredientController {


    public static void showAddEditPage(Context ctx) throws SQLException {
        // Read ingredient_id_uq from query string


        Integer ingredient_id_uq = ctx.queryParamAsClass("ingredient_id_uq", Integer.class).getOrDefault(-1);
        String errorMsg = null;

        if (ingredient_id_uq < 0) { // Add
            renderAddEditForm(ctx, -1,"ingredient name",  errorMsg); // Empty form
        } else { // Edit
            IngredientDto ingredient = IngredientDao.loadById(ingredient_id_uq)
                    .orElseThrow(() -> new RuntimeException("Ingredient with id " + ingredient_id_uq + " not found!"));

            // Show the page with the form pre-filled with Recipe details
            renderAddEditForm(ctx,
                    ingredient.getIngredient_id_uq(),
                    ingredient.getIngredient_name(),
                    null

                    );
            //     }
        }
    }

        private static void renderAddEditForm (Context ctx,Integer ingredient_id_uq, String ingredient_name ,  String errorMsg){
            Map<String, Object> model = new HashMap<>();

            // Need to know, in .vm, if we are on Add or Edit case
            model.put("isEdit", ingredient_id_uq >= 0);
            model.put("ingredient_id_uq", ingredient_id_uq);
            // Set default values for all visible inputs (relevant for edit case)
            model.put("prevIngredient_id_uq", ingredient_id_uq);
            model.put("prevIngredient_name", ingredient_name);



            // Relevant for error cases (show validations errors)
            model.put("errorMsg", errorMsg);

            // Add extra info for the common header (to show the username)
            UsersController.addUserInfoToModel(ctx, model);


            ctx.render("secure/add_edit_ingredients.vm", model);
        }

        public static void handleAddEditRequest (Context ctx){
            // Read form values (posted as params)
            Integer ingredient_id_uq = ctx.formParam("ingredient_id_uq") == null ? -1 : Integer.parseInt(ctx.formParam("ingredient_id_uq"));
            String ingredient_name = ctx.formParam("ingredient_name");



            try {
                IngredientDto ingredientForInsert = new IngredientDto(ingredient_name);
                IngredientDto ingredientForUpdate = new IngredientDto(ingredient_id_uq,ingredient_name) ;

                if (ingredient_id_uq < 0) { // Add case
                    IngredientDao.insertNewIngredient(ingredientForInsert);
                } else { // Edit case
                    IngredientDao.updateIngredient(ingredientForUpdate);
                }

                ctx.redirect(INGREDIENTS_PAGE); // Go back to parent page
            } catch (Exception e) {
                // Remain on same page, reload form including also the error message
                renderAddEditForm(ctx, ingredient_id_uq, ingredient_name,e.getMessage());
            }
        }
    public static void handleDeleteRequest(Context context) {
        Integer ingredient_id_uq = context.queryParamAsClass("ingredient_id_uq", Integer.class).getOrDefault(-1);
        String errorMsg = null;

        if (ingredient_id_uq < 0) {
            errorMsg = "Invalid ingredient ID";
        } else {
            try {
                IngredientDao.deleteIngredient(ingredient_id_uq);
            } catch (Exception e) {
                errorMsg = "Error deleting ingredient: " + e.getMessage();
            }
        }

        renderIngredientsPage(context, errorMsg);
    }

    }
