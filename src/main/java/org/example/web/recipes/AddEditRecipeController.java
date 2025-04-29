package org.example.web.recipes;

import io.javalin.http.Context;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.web.users.UsersController;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import static org.example.app.Main.RECIPES_PAGE;

/**
 * Handles the user interaction for adding or updating a recipe.
 *
 *
 *
 */
public class AddEditRecipeController {


    public static void showAddEditPage(Context ctx) throws SQLException {
        // Read recipeId from query string


        Integer recipeId = ctx.queryParamAsClass("recipeId", Integer.class).getOrDefault(-1);
        String errorMsg = null;

        if (recipeId < 0) { // Add
            renderAddEditForm(ctx, -1,"test name", "", 0.0, 0, 0, "", false, "", null,  errorMsg); // Empty form
        } else { // Edit
            RecipeDto recipe = RecipeDao.loadById(recipeId)
                    .orElseThrow(() -> new RuntimeException("Recipe with id " + recipeId + " not found!"));

            // Show the page with the form pre-filled with Recipe details
            renderAddEditForm(ctx,
                    recipe.getRecipeId(),
                    recipe.getName(),
                    recipe.getType(),
                    recipe.getServings(),
                    recipe.getActiveDuration(),
                    recipe.getTotalTime(),
                    recipe.getInstructions(),
                    recipe.isPreparationRequired(),
                    recipe.getCreationDate(),
                    recipe.getUserIdFk(),
                    null);
            //     }
        }
    }

        private static void renderAddEditForm (Context ctx, Integer recipeId, String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions,boolean preparationRequired, String  creationDate, String userIdFk,  String errorMsg){
            Map<String, Object> model = new HashMap<>();

            // Need to know, in .vm, if we are on Add or Edit case
            model.put("isEdit", recipeId >= 0);
            model.put("recipeId", recipeId);
            // Set default values for all visible inputs (relevant for edit case)
            model.put("prevRecipeId", recipeId);
            // ctx.attribute("prevRecipeId", recipeId);
            model.put("prevName", name);
            model.put("prevType", type);
            model.put("prevServings", servings);
            model.put("prevActiveDuration", activeDuration);
            model.put("prevTotalTime", totalTime);
            model.put("prevInstructions", instructions);
            model.put("prevPreparationRequired", preparationRequired);
            model.put("prevCreationDate", creationDate);
            model.put("currentUser", userIdFk);


            // Relevant for error cases (show validations errors)
            model.put("errorMsg", errorMsg);

            // Add extra info for the common header (to show the username)
            UsersController.addUserInfoToModel(ctx, model);


            ctx.render("secure/add_edit_recipe.vm", model);
        }

        public static void handleAddEditRequest (Context ctx){
            // Read form values (posted as params)
            Integer recipeId = ctx.formParam("recipeId") == null ? -1 : Integer.parseInt(ctx.formParam("recipeId"));
            String name = ctx.formParam("name");
            String type = ctx.formParam("type");
            Double servings = ctx.formParamAsClass("servings", Double.class).getOrDefault(0.0);
            Integer activeDuration = ctx.formParamAsClass("activeDuration", Integer.class).getOrDefault(0);
            Integer totalTime = ctx.formParamAsClass("totalTime", Integer.class).getOrDefault(0);
            String instructions = ctx.formParam("instructions");
            boolean preparationRequired = ctx.formParamAsClass("preparationRequired", Boolean.class).getOrDefault(false);
            String creationDate = ctx.formParam("creationDate");
            String userIdFk = ctx.formParam("currentUser");

            try {
                RecipeDto recipeForInsert = new RecipeDto( name, type, servings, activeDuration, totalTime, instructions, preparationRequired, creationDate, userIdFk);
                RecipeDto recipeForUpdate = new RecipeDto(recipeId, name, type, servings, activeDuration, totalTime, instructions, preparationRequired, creationDate, userIdFk);

                if (recipeId < 0) { // Add case
                    RecipeDao.insert(recipeForInsert);
                } else { // Edit case
                    RecipeDao.update(recipeForUpdate);
                }

                ctx.redirect(RECIPES_PAGE); // Go back to parent page
            } catch (Exception e) {
                // Remain on same page, reload form including also the error message
                renderAddEditForm(ctx, recipeId,
                         name, type, servings, activeDuration, totalTime, instructions, preparationRequired, creationDate, userIdFk,
                        e.getMessage());
            }
        }

    }



    /*
            public static void showAddEditPage(Context ctx) throws SQLException {

                //read recipeId from url
             //   Integer id = ctx.formParamAsClass("id", Integer.class).getOrDefault(-1);   //

                // Read recipeId from query string
                Integer id = ctx.queryParamAsClass("id", Integer.class).getOrDefault(-1);
                String errorMsg = null;


                if (id < 0) { //Add
                    renderAddEditForm(ctx, -1, "test name", "", 0.0, 0, 0, "", false, "", null,  errorMsg); //empty form

                } else { //Edit
                    RecipeDto recipe = RecipeDao.loadById(id)
                            .orElseThrow(() -> new RuntimeException("Recipe with id " + id + " not found!"));

                    //show the page with the form pre-filled with Recipe details
                    renderAddEditForm(ctx,

                            recipe.getRecipeId(),
                            recipe.getName(),
                            recipe.getType(), recipe.getServings(), recipe.getActiveDuration(), recipe.getTotalTime(), recipe.getInstructions(), recipe.isPreparationRequired(), recipe.getCreationDate(), recipe.getUserIdFk(), null);
     //no error the first time
                }
            }

            /**
             * Render the add or edit form. If id>=0, we are on 'edit' case (else on 'add')
             */
     /*   private static void renderAddEditForm(Context ctx,Integer recipeId, String name, String type, Double servings, Integer activeDuration, Integer totalTime, String instructions, boolean preparationRequired, String creationDate, String userIdFk, String errorMsg) {
            Map<String, Object> model = new HashMap<>();

            //need to know, in .vm, if we are on Add or Edit case
            model.put("isEdit", recipeId >= 0);

            //set default values for all visible inputs (relevant for edit case)
            model.put("prevRecipeId", recipeId);
            ctx.attribute("prevRecipeId", recipeId);
            model.put("prevName", name);
            model.put("prevType", type);
            model.put("prevServings", servings);
            model.put("prevActiveDuration", activeDuration);
            model.put("prevTotalTime", totalTime);
            model.put("prevInstructions", instructions);
            model.put("prevPreparationRequired", preparationRequired);
            model.put("prevCreationDate", creationDate);
            model.put("prevUserIdFk", userIdFk);


            //relevant for error cases (show validations errors)
            model.put("errorMsg", errorMsg);

            //add extra info for the common header (to show the username)
            UsersController.addUserInfoToModel(ctx, model);

            ctx.render("secure/add_edit_recipe.vm", model);
        }

        public static void handleAddEditRequest(Context ctx) {
            //read form values (posted as params)
            Integer recipeId = ctx.formParamAsClass("recipeId", Integer.class).getOrDefault(0);
          //  ctx.attribute("recipeId", recipeId);
            String name = ctx.formParam("name");
            String type = ctx.formParam("type");
             Double servings=  ctx.formParamAsClass("servings", Double.class).getOrDefault(0.0);
             Integer activeDuration = ctx.formParamAsClass("activeDuration", Integer.class).getOrDefault(0);

             Integer totalTime = ctx.formParamAsClass("totalTime", Integer.class).getOrDefault(0);
            String instructions = ctx.formParam("instructions");
            boolean preparationRequired = ctx.formParamAsClass("preparationRequired", Boolean.class).getOrDefault(false);
            String creationDate = ctx.formParam("creationDate");
             String userIdFk = ctx.formParam("userIdFk");

            try {
                RecipeDto recipe = new RecipeDto( recipeId,  name,  type,  servings,  activeDuration,  totalTime,  instructions,  preparationRequired,  creationDate,  userIdFk);

                if (recipeId < 0) { //Add  case
                    RecipeDao.insert(recipe);
                } else { //Edit case
                    RecipeDao.update(recipe);
                }

                ctx.redirect(RECIPES_PAGE); //go back to parent page
            } catch (Exception e) {
                //remain on same page, reload form including also the error message
                renderAddEditForm(ctx, recipeId, name, type, servings, activeDuration, totalTime, instructions, preparationRequired, creationDate, userIdFk, e.getMessage());
            }
        }


    }
*/