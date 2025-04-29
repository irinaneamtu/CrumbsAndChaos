package org.example.web.recipeIngredients;

import io.javalin.http.Context;
import io.javalin.validation.JavalinValidation;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeIngredientDao;
import org.example.db.recipes.RecipeIngredientDto;
import org.example.web.users.UsersController;


import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.example.app.Main.INGREDIENTS_RECIPE_PAGE;


/**
 * Handles the user interaction for adding or updating a note.
 */
public class AddEditRecipeIngredientsController {


    static LocalDate datenow;

    static {
        // Register first some custom convertors for all our non-standard data types (Java classes) for which we need
        // conversion from form input values (submitted as String), see details: https://javalin.io/documentation#validation
        JavalinValidation.register(LocalDate.class, s -> !s.isEmpty() ? LocalDate.parse(s) : null);
        // JavalinValidation.register(Priority.class, s -> !s.isEmpty() ? Priority.valueOf(s) : null);
     //   JavalinValidation.register(Type.class, s -> !s.isEmpty() ? Type.valueOf(s) : null);
    }



    /**
     * Called on GET, for both Add and Edit cases, it renders the input form
     */

    public static void showAddEditPage(Context ctx) {
        //read id from url
        Integer recipeId = ctx.queryParamAsClass("recipeId", Integer.class).getOrDefault(-1);
        Integer ingredientId = ctx.queryParamAsClass("ingredientId", Integer.class).getOrDefault(-1);
        if (recipeId < 0 || ingredientId < 0) { //Add case

            //show empty form (with right default value for each field)
            renderAddEditForm(ctx, -1, -1,  "",  1.0, 1.0,1.00, "");

        } else { //Edit case

            //try load existing transaction from db
            List<RecipeIngredientDto> recipeIngredientDto = RecipeIngredientDao.loadAllInfoByIDs(recipeId, ingredientId);
            if (recipeIngredientDto.isEmpty()) {
                throw new RuntimeException("Recipe with id " + recipeId + " and ingredient id " + ingredientId + " not found!");
            }
            //show the page with the form pre-filled with transaction details
            renderAddEditForm(ctx,
                    recipeIngredientDto.get(0).getRecipeId(),
                    recipeIngredientDto.get(0).getIngredientId(),
                    recipeIngredientDto.get(0).getIngredientName(),
                    recipeIngredientDto.get(0).getMinQuantity(),
                    recipeIngredientDto.get(0).getMaxQuantity(),
                    recipeIngredientDto.get(0).getOptimalQuantity(),
                    null); //no error the first time
        }
    }

    /**
     * Render the add or edit form. If id>=0, we are on 'edit' case (else on 'add')
     */
  private static void renderAddEditForm(Context ctx, Integer  recipeId, Integer ingredientId , String ingredientName, Double minQuantity, Double maxQuantity, Double optimalQuantity,String errorMsg) {
        Map<String, Object> model = new HashMap<>();

        //need to know, in .vm, if we are on Add or Edit case
        model.put("isEdit", recipeId >= 0 && ingredientId >= 0);

        //set default values for all visible inputs (relevant for edit case)
        model.put("prevId", recipeId);
    //    model.put("prevRecipeId", recipeId);
    //  model.put("prevIngredientId", ingredientId);
        model.put("prevName", ingredientName);
        model.put("prevMinQuantity", minQuantity);
        model.put("prevMaxQuantity", maxQuantity);
        model.put("prevOptimalQuantity", optimalQuantity);
        //set default values for all hidden inputs (relevant for edit case)
        model.put("prevRecipeId", recipeId);
        model.put("prevIngredientId", ingredientId);
        //set default values for all hidden inputs (relevant for edit case)
        model.put("recipeId", recipeId);
        model.put("ingredientId", ingredientId);


        //relevant for error cases (show validations errors)
        model.put("errorMsg", errorMsg);

        //needed for populating the list of options in drop-down inputs
        model.put("ingredientRecipeOptions", RecipeIngredientDao.loadAllInfoByID(recipeId));

       // model.put("recipeOptions", RecipeDao.loadAllRecipeIDsAndNames());

        //add extra info for the common header (to show the username)
        UsersController.addUserInfoToModel(ctx, model);
        ctx.render("secure/add_edit_recipeIngredients.vm", model); //render the page for client, based on Velocity file (.vm) and model with data
    }

    /**
     * Called on POST, to handle the Add/Edit operation (with details entered by user in the form)
     */


    public static void handleAddEditRequest(Context ctx) {

        //read form values (posted as params)
        Integer recipeId = ctx.formParamAsClass("recipeId", Integer.class).getOrDefault(-1);
        Integer ingredientId = ctx.formParamAsClass("ingredientId", Integer.class).getOrDefault(-1);
        String ingredientName = ctx.formParam("ingredientName");
        Double minQuantity = ctx.formParamAsClass("minQuantity", Double.class).get();
        Double maxQuantity = ctx.formParamAsClass("maxQuantity", Double.class).get();
        Double optimalQuantity = ctx.formParamAsClass("optimalQuantity", Double.class).get();


        //handle separately the refresh case, if required (to just reload the page and recompute dynamic fields based on previous values from form)
        String serverAction = ctx.formParam("serverAction");
        if (Objects.equals(serverAction, "refresh")) { //'refresh' action - we recompute some values, but still stay on same page (show form)
            renderAddEditForm(ctx, recipeId, ingredientId, ingredientName, minQuantity,maxQuantity,optimalQuantity, null);
        } else { //the regular add/edit operation
            tryPerformAddEditAction(ctx, recipeId, ingredientId, minQuantity, maxQuantity, optimalQuantity,null);}
    }

    /**
     * Perform the Add/Edit operation: builds new/updated Note from form data and tries to save it to db:
     * - on success go to parent page (/notes)
     * - on error stay on form page, showing also the error message (and previous values for fields)
     */
    private static void tryPerformAddEditAction(Context ctx, Integer recipeId, Integer ingredientId, Double minQuantity, Double maxQuantity, Double optimalQuantity, String errorMsg) {
        try {
            RecipeIngredientDto recipeIngredientDto = validateAndBuildRecipeIngredient(recipeId, ingredientId, minQuantity, maxQuantity, optimalQuantity);

            if (ingredientId < 0) { //Add  case

                RecipeIngredientDao.insertRecipeIngredient(recipeId, ingredientId, minQuantity, maxQuantity, optimalQuantity);
            } else { //Edit case
                RecipeIngredientDao.updateRecipeIngredient(recipeId, ingredientId, minQuantity, maxQuantity, optimalQuantity);
            }

            ctx.redirect(INGREDIENTS_RECIPE_PAGE); //go back to parent page
        } catch (Exception e) {
            //remain on same page, reload form including also the error message
            renderAddEditForm(ctx, recipeId, ingredientId, null, minQuantity, maxQuantity, optimalQuantity, e.getMessage());

        }
    }
    /**
     * Method which validates input data (read as string values from form),
     * converts the values to right types, and builds a note from it
     */

    /**
     * Method which validates input data (read as string values from form),
     * converts the values to right types, and builds a note from it
     */
    private static RecipeIngredientDto validateAndBuildRecipeIngredient( Integer recipeId, Integer ingredientId, Double minQuantity, Double maxQuantity, Double optimalQuantity) {
        //validate input data
        if (recipeId < 0) {
            throw new RuntimeException(" Recipe ID must be positive!");


        }
        if (minQuantity <= 0) {
            throw new RuntimeException(" Min Quantity must be positive!");
        }
        return new RecipeIngredientDto(recipeId, ingredientId, minQuantity, maxQuantity, optimalQuantity);}
}
