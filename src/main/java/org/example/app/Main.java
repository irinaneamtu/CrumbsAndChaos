package org.example.app;

import io.javalin.Javalin;

import io.javalin.rendering.template.JavalinVelocity;
import org.example.db.ConnectionManager;
import org.example.db.ingredients.IngredientDao;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.db.recipes.RecipeIngredientDao;
import org.example.db.recipes.RecipeIngredientDto;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.example.db.recipes.IngredientListDao.*;
import static org.example.db.recipes.RecipeIngredientDao.createTotalList;
import static org.example.db.recipes.RecipeIngredientDao.extractByIngredientIDRecipeIngredientDtoAndTotalOptimal_Quantity;

public class Main {
    public static final String HOME_PAGE = "/secure/home";
    public static final String LOGIN_PAGE = "/login";
    public static final String DEFAULT_PAGE = "/home";
public static final String SECURE_PREFIX = "/secure";

    public static void main(String[] args) throws SQLException {
        ConnectionManager.setPds();
     //   System.out.println(RecipeDao.loadAll());
      //  List<RecipeDto> recipes = RecipeDao.loadAll();

    //    RecipeDao.insert(new RecipeDto(4,"Piept de pui cu rosii", "fel principal", 1.0, 1, 1, "instructions", true, "2024-11-15", "userId"));
  //      RecipeDao.insert(new RecipeDto(5,"Piept de pui cu usturoi", "fel principal", 1.0, 1, 1, "instructions", true, "2024-11-15", "userId"));

       // IngredientDao.insertNewIngredient("Rosii");
       // IngredientDao.insertNewIngredient("Usturoi");
       // IngredientDao.deleteIngredient(21);
      //  System.out.println(IngredientDao.loadAll());
 //       RecipeIngredientDao.insertRecipeIngredient(25, 22, 300.0, 150.0, 350.0);
   //     RecipeIngredientDao.insertRecipeIngredient(24, 22, 300.0, 150.0, 350.0);
     //   RecipeIngredientDao.insertRecipeIngredient(23, 22, 300.0, 150.0, 350.0);
       // RecipeIngredientDao.insertRecipeIngredient(24, 23, 200.0, 150.0, 350.0);
       // RecipeIngredientDao.insertRecipeIngredient(25, 24, 2.0, 1.0, 2.0);

     //   System.out.println(RecipeIngredientDao.getRecipeIngredientByRecipeId(25));
      //  System.out.println(RecipeIngredientDao.getRecipeIngredientByRecipeId(24));
      //  System.out.println(RecipeIngredientDao.getRecipeIngredientByRecipeId(23));
        List<RecipeIngredientDto> recipeIngredients = RecipeIngredientDao.loadAll();
      //  System.out.println(recipeIngredients);
        List<RecipeDto> recipes = RecipeDao.loadAll();
        List<Integer> listOfIDs= new ArrayList<>();
      //  listOfIDs.add(25);
       //listOfIDs.add(24);
     //   listOfIDs.add(23);
     //   System.out.println(listOfIDs);
      //  System.out.println(RecipeIngredientDao.extractTotalIngiredientsByRecipeIdsSQL(listOfIDs));
   //    System.out.println(extractByIngredientIDRecipeIngredientDtoAndTotalOptimal_Quantity(listOfIDs));
       // insertIngredientList(null);
      // System.out.println(extractIngredientListDto());
     //   insertIngredientList(extractIngredientListDto());

        System.out.println( extractIngredientListDtoLastUsedID());
        /**

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public");
        }).start(8081);

JavalinVelocity.init(null);
        app.get("/", ctx -> ctx.redirect(DEFAULT_PAGE));

        app.get(DEFAULT_PAGE, ctx -> {
            Map<String, Object> model = new HashMap<>();
            model.put("name", "User");
            model.put("recipes", recipes);
            ctx.render("templates/home.vm", model);
        });

        app.get("/login", ctx -> {
            ctx.render("templates/login.vm");
        });

        app.post("/login", ctx -> {
            String username = ctx.formParam("username");
            String password = ctx.formParam("password");
            if (username.equals("admin") && password.equals("admin")) {
                ctx.sessionAttribute("user", username);
                ctx.redirect(HOME_PAGE);
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get(HOME_PAGE, ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("templates/secure/home.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipes", ctx -> {
            Map<String, Object> model = new HashMap<>();
            model.put("name", "User");
            model.put("recipes", recipes);
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("templates/secure/recipes.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/{id}", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("templates/secure/recipe.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/{id}/edit", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("templates/secure/recipe-edit.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/{id}/delete", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("templates/secure/recipe-delete.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/new", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("templates/secure/recipe-new.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
   */


/**
            Javalin app = Javalin.create(config -> {
                config.staticFiles.add("/public");
            }).start(8081);

            JavalinVelocity.init(null);

            app.get("/", ctx -> {
                Map<String, Object> model = new HashMap<>();
                model.put("name", "User");
                model.put("recipes", recipes);
                ctx.render("templates/home.vm", model);


            });
 */

     //   });

    }}