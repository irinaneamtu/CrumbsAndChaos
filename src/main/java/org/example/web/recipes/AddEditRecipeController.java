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
 * Handles the user interaction for adding or updating a client.
 */
public class AddEditRecipeController {


        public static void showAddEditPage(Context ctx) throws SQLException {

            //read id from url
            int recipeId = ctx.queryParamAsClass("id", Integer.class).getOrDefault(-1);

            if (recipeId < 0) { //Add
                renderAddEditForm(ctx, -1, "", null); //empty form
            } else { //Edit
                RecipeDto recipe = RecipeDao.loadById(recipeId)
                        .orElseThrow(() -> new RuntimeException("Recipe with id " + recipeId + " not found!"));

                //show the page with the form pre-filled with Recipe details
                renderAddEditForm(ctx,
                        recipe.getRecipeId(),
                        recipe.getName(),
                  //      recipe.getType(),
                   //     recipe.getInstructions(),
                  //      recipe.getServings(),
                  //      recipe.getActiveDuration(),
                  //      recipe.getTotalTime(),
                  //      recipe.getUserIdFk(),
                   //     recipe.isPreparationRequired(),
                   //     recipe.getCreationDate(),
                        null); //no error the first time
            }
        }

        /**
         * Render the add or edit form. If id>=0, we are on 'edit' case (else on 'add')
         */
        private static void renderAddEditForm(Context ctx, Integer id, String description, String errorMsg) {
            Map<String, Object> model = new HashMap<>();

            //need to know, in .vm, if we are on Add or Edit case
            model.put("isEdit", id >= 0);

            //set default values for all visible inputs (relevant for edit case)
            model.put("prevId", id);
            model.put("prevDescription", description);

            //relevant for error cases (show validations errors)
            model.put("errorMsg", errorMsg);

            //add extra info for the common header (to show the username)
            UsersController.addUserInfoToModel(ctx, model);

            ctx.render("secure/add_edit_recipe.vm", model);
        }

        public static void handleAddEditRequest(Context ctx) {
            //read form values (posted as params)
            Integer recipeId = ctx.formParamAsClass("recipeId", Integer.class).getOrDefault(-1);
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
                renderAddEditForm(ctx, recipeId, name, e.getMessage());
            }
        }


    }
