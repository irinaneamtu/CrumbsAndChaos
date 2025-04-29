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


}
