package org.example.ws;

import io.javalin.http.Context;
import org.example.db.recipes.RecipeDao;

public class RecipeWsController {
    public static void getAllRecipes(Context ctx) {
        ctx.json(RecipeDao.loadAll());
    }
}
