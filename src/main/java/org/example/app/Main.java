package org.example.app;

import io.javalin.Javalin;

import io.javalin.rendering.template.JavalinVelocity;
import org.example.db.ConnectionManager;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.db.recipes.RecipeIngredientDao;
import org.example.web.ingredients.AddEditIngredientController;
import org.example.web.ingredients.IngredientsListController;
import org.example.web.recipeIngredients.AddEditRecipeIngredientsController;
import org.example.web.recipeIngredients.RecipeIngredientsListController;
import org.example.web.recipes.AddEditRecipeController;
import org.example.web.recipes.RecipesListController;
import org.example.web.users.UsersController;
import org.example.web.home.HomeController;
import org.example.web.util.ErrorPageController;

import java.sql.SQLException;
import java.util.List;

public class Main {
    // unsecure pages (can be accesses before login)
    public static final String LOGIN_PAGE = "/login";
    public static final String REGISTER_PAGE = "/register";
    public static final String LOGOUT_PAGE = "/logout";
    // secure pages (can be accesses only after login)
    public static final String SECURE_PREFIX = "/secure";
    public static final String HOME_PAGE = SECURE_PREFIX + "/home";
    public static final String INGREDIENTS_PAGE = SECURE_PREFIX + "/ingredients";

    public static final String INGREDIENTS_RECIPE_PAGE = SECURE_PREFIX + "/recipeIngredients";
    public static final String INGREDIENTS_PAGE_CHANGE_TYPE_ACTION = INGREDIENTS_RECIPE_PAGE + "/change_state";
    public static final String INGREDIENTS_RECIPES_LIST = INGREDIENTS_RECIPE_PAGE + "/list";
    public static final String INGREDIENTS_RECIPES_PAGE_DELETE_ACTION = INGREDIENTS_RECIPE_PAGE + "/delete";
    public static final String INGREDIENTS_RECIPES_PAGE_ADD_EDIT_ACTION = INGREDIENTS_RECIPE_PAGE + "/add_edit";

    public static final String RECIPES_PAGE = SECURE_PREFIX + "/recipes";
    public static final String RECIPES_PAGE_DELETE_ACTION = RECIPES_PAGE + "/delete";
    public static final String RECIPES_PAGE_ADD_EDIT_ACTION = RECIPES_PAGE + "/add_edit";
    public static final String DEFAULT_PAGE = HOME_PAGE;

    public static void main(String[] args) throws SQLException {
        ConnectionManager.setPds();
     //   System.out.println(RecipeIngredientDao.loadAll());
      // List<RecipeDto> recipes = RecipeDao.loadAll();
      //  System.out.println(recipes);

        System.out.println(RecipeIngredientDao.loadAllInfoByID(42));
     //   System.out.println(loadById(25));
        // enable also  the optional Velocity rendering engine (to recognize .vm files)
        JavalinVelocity.init(null);

        // configure and start web server
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/static");
              config.plugins.enableDevLogging();
        })

                //--- COMMON ---//
          .before(UsersController::checkUserIsLoggedIn) // check, run before all requests
          .exception(Exception.class, ErrorPageController::showErrorPage) // generic error handling
          .get("/", ctx -> ctx.redirect(DEFAULT_PAGE)) // set default page
                //--- HOME ---//
          .get(HOME_PAGE, HomeController::showHomePage)

                //--- USER ---//
          .get(LOGIN_PAGE, UsersController::showLoginPage)
          .post(LOGIN_PAGE, UsersController::handleLoginRequest)
          .get(LOGOUT_PAGE, UsersController::handleLogoutRequest)
          .get(REGISTER_PAGE,UsersController::showRegisterPage)
          .post(REGISTER_PAGE,UsersController::handleRegisterRequest)

                //--- CLIENTS ---//
          .get(RECIPES_PAGE, RecipesListController::showRecipesPage)
          .get(RECIPES_PAGE_DELETE_ACTION, RecipesListController::handleDeleteRequest)
          .get(RECIPES_PAGE_ADD_EDIT_ACTION, AddEditRecipeController::showAddEditPage)
          .post(RECIPES_PAGE_ADD_EDIT_ACTION, AddEditRecipeController::handleAddEditRequest)
                //--- INGREDIENTS ---//
          .get(INGREDIENTS_PAGE, IngredientsListController::showIngredientsPage)
        //  .post(INGREDIENTS_PAGE, AddEditIngredientController::handleAddEditRequest)
           // .post("/secure/ingredients/delete", IngredientsListController::handleDeleteRequest)
                .get("/secure/ingredients/delete", IngredientsListController::handleDeleteRequest)

                .post("/secure/ingredients/add_edit", AddEditIngredientController::handleAddEditRequest)
            .get("/secure/ingredients/add_edit", AddEditIngredientController::showAddEditPage)

                //--- TRANSACTIONS ---//
          .get("secure/recipeIngredients/list", RecipeIngredientsListController::showTransactionsPage)
                .post("secure/recipeIngredients/add_edit", AddEditRecipeIngredientsController::handleAddEditRequest)
            .get("secure/recipeIngredients/add_edit", AddEditRecipeIngredientsController::showAddEditPage)
            //.get("secure/recipeIngredients/delete", RecipeIngredientsListController::handleDeleteRequest)


                // .get(INGREDIENTS_PAGE_CHANGE_TYPE_ACTION, RecipeIngredientsListController::handleChangeTypeRequest)
         // .get(INGREDIENTS_RECIPES_PAGE_DELETE_ACTION, RecipeIngredientsListController::handleDeleteRequest)
         // .get(INGREDIENTS_RECIPES_PAGE_ADD_EDIT_ACTION, AddEditRecipeIngredientsController::showAddEditPage)
         // .get(INGREDIENTS_RECIPES_LIST, RecipeIngredientsListController::showIngredientsPageByRecipe)
         // .post(INGREDIENTS_RECIPES_PAGE_ADD_EDIT_ACTION, AddEditRecipeIngredientsController::handleAddEditRequest)

          .start(8081);

    }
}

//TODO another type of login to ORacle  / one time 516517736963
//TODO check the aws machine - add tomcat
//TODO 3 Recipes page  - Edit button - default creation date
//TODO 4 Recipes page  - Add button - longer instructions field
//TODO 4 Recipes page  - Add button - Type field
//TODO 4 Recipes page  - Add button -  default creation date
//TODO 2 Recipes page  - selection fields for the recepies
//TODO 1 Recipes page  - recipeIngredients - add button
//TODO 2 Ingredients page  - recipe Ingredients button list
//TODO 3 Exception occurred while getting connection: oracle.ucp.UniversalConnectionPoolException: All connections in the Universal Connection Pool are in use
//TODO 3 Ingredients page - Delete button - not working



