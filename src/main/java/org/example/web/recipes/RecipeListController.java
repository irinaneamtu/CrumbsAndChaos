package org.example.web.recipes;

import io.javalin.http.Context;

import java.util.HashMap;
import java.util.Map;

import org.example.db.recipes.RecipeDao;

import org.example.web.users.UsersController;


/**
 * Controller for the Clients page - displaying the list of clients
 * <p>
 * Note that the small pages for add/edit a client have a separate controller: {@link AddEditRecipeController}
 */
public class RecipeListController {

    public static void showRecipesPage(Context ctx) {
        renderRecipesPage(ctx, null); //no error message the first time
    }

    private static void renderRecipesPage(Context ctx, String errorMsg) {
        Map<String, Object> model = new HashMap<>();
        model.put("recipes", RecipeDao.loadAll());
        model.put("errorMsg", errorMsg);
        UsersController.addUserInfoToModel(ctx, model);

        ctx.render("secure/recipes.vm", model);
    }

    public static void handleDeleteRequest(Context ctx) {
        String errorMsg = null;
        try {
            int id = ctx.queryParamAsClass("id", Integer.class).get();
            RecipeDao.delete(id);
        } catch (Exception e) {
            errorMsg = e.getMessage();
        }
        renderRecipesPage(ctx, errorMsg); //clients page, possibly with error message (if error occurred)
    }

}