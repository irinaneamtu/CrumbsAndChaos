package org.example.web.ingredients;

import io.javalin.http.Context;
import org.example.db.ingredients.IngredientDao;
import org.example.db.recipes.RecipeDao;
import org.example.web.users.UsersController;

import java.util.HashMap;
import java.util.Map;

public class IngredientsListController {

    public static void showIngredientsPage(Context context) {
        renderIngredientsPage(context,null);
    }

    public static void renderIngredientsPage(Context ctx, String errorMsg){
        Map<String, Object> model = new HashMap<>();
        model.put("ingredients", IngredientDao.loadAll());
        model.put("errorMsg", errorMsg);
        UsersController.addUserInfoToModel(ctx, model);

        ctx.render("secure/ingredients.vm", model);

    }
    public static void handleDeleteRequest(Context ctx) {
        String errorMsg = null;
        try {
            int ingredientId = ctx.queryParamAsClass("ingredient_id_uq", Integer.class).get();
            IngredientDao.delete(ingredientId);
        } catch (Exception e) {
            errorMsg = e.getMessage();
        }
        renderIngredientsPage(ctx, errorMsg); //recipes page, possibly with error message (if error occurred)
    }


}
