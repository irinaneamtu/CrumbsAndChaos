package org.example.app;

import io.javalin.Javalin;

import io.javalin.rendering.template.JavalinVelocity;
import org.example.db.ConnectionManager;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.db.recipes.RecipeIngredientDao;
import org.example.web.recipes.AddEditRecipeController;
import org.example.web.recipes.RecipeListController;
import org.example.web.users.UsersController;
import org.example.web.home.HomeController;
import org.example.web.util.ErrorPageController;

import java.sql.SQLException;
import java.util.List;

import static org.example.db.recipes.RecipeDao.loadById;

public class Main {
    // unsecure pages (can be accesses before login)
    public static final String LOGIN_PAGE = "/login";
    public static final String REGISTER_PAGE = "/register";
    public static final String LOGOUT_PAGE = "/logout";
    // secure pages (can be accesses only after login)
    public static final String SECURE_PREFIX = "/secure";
    public static final String HOME_PAGE = SECURE_PREFIX + "/home";
    public static final String TRANSACTIONS_PAGE = SECURE_PREFIX + "/transactions";
    public static final String TRANSACTIONS_PAGE_CHANGE_TYPE_ACTION = TRANSACTIONS_PAGE + "/change_state";
    public static final String TRANSACTIONS_CLIENT_LIST = TRANSACTIONS_PAGE + "/list";
    public static final String TRANSACTIONS_PAGE_DELETE_ACTION = TRANSACTIONS_PAGE + "/delete";
    public static final String TRANSACTIONS_PAGE_ADD_EDIT_ACTION = TRANSACTIONS_PAGE + "/add_edit";
    public static final String RECIPES_PAGE = SECURE_PREFIX + "/recipes";
    public static final String CLIENTS_PAGE_DELETE_ACTION = RECIPES_PAGE + "/delete";
    public static final String CLIENTS_PAGE_ADD_EDIT_ACTION = RECIPES_PAGE + "/add_edit";
    public static final String DEFAULT_PAGE = HOME_PAGE;

    public static void main(String[] args) throws SQLException {
        ConnectionManager.setPds();
     //   System.out.println(RecipeIngredientDao.loadAll());
        List<RecipeDto> recipes = RecipeDao.loadAll();
        loadById(25);
        System.out.println(loadById(25));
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
          .get(RECIPES_PAGE, RecipeListController::showRecipesPage)
          .get(CLIENTS_PAGE_DELETE_ACTION, RecipeListController::handleDeleteRequest)
          .get(CLIENTS_PAGE_ADD_EDIT_ACTION, AddEditRecipeController::showAddEditPage)
          .post(CLIENTS_PAGE_ADD_EDIT_ACTION, AddEditRecipeController::handleAddEditRequest)

/*
                //--- TRANSACTIONS ---//
          .get(TRANSACTIONS_PAGE, TransactionsListController::showTransactionsPage)
          .get(TRANSACTIONS_PAGE_CHANGE_TYPE_ACTION, TransactionsListController::handleChangeTypeRequest)
          .get(TRANSACTIONS_PAGE_DELETE_ACTION, TransactionsListController::handleDeleteRequest)
          .get(TRANSACTIONS_PAGE_ADD_EDIT_ACTION, AddEditTransactionController::showAddEditPage)
          .get(TRANSACTIONS_CLIENT_LIST, TransactionsListController::showTransactionsPageByClient)
           .post(TRANSACTIONS_PAGE_ADD_EDIT_ACTION, AddEditTransactionController::handleAddEditRequest)
*/
                .start(8081)
;
    }
}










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

        //  System.out.println(RecipeIngredientDao.getRecipeIngredientByRecipeId(25));
        //  System.out.println(RecipeIngredientDao.getRecipeIngredientByRecipeId(24));
        //    System.out.println(RecipeIngredientDao.getRecipeIngredientByRecipeId(23));

        // List<Integer> listOfIDs= new ArrayList<>();
        //  listOfIDs.add(25);
        //listOfIDs.add(24);
        //   listOfIDs.add(23);
        //   System.out.println(listOfIDs);
        //  System.out.println(RecipeIngredientDao.extractTotalIngiredientsByRecipeIdsSQL(listOfIDs));
        //    System.out.println(extractByIngredientIDRecipeIngredientDtoAndTotalOptimal_Quantity(listOfIDs));
        // insertIngredientList(null);
        // System.out.println(extractIngredientListDto());
        //   insertIngredientList(extractIngredientListDto());

/*
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public");
        }).start(8081);

        JavalinVelocity.init(null);
        app.get("/", ctx -> ctx.redirect(DEFAULT_PAGE));

        app.get(DEFAULT_PAGE, ctx -> {
            Map<String, Object> model = new HashMap<>();
            model.put("name", "User");
            model.put("recipes", recipes);
            ctx.render("secure/homeOld.vm", model);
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
                ctx.render("secure/homeOld.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipes", ctx -> {
            Map<String, Object> model = new HashMap<>();
            model.put("name", );
            model.put("recipes", recipes);
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("secure/recipesOld.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/{id}", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("secure/recipe.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/{id}/edit", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("secure/recipe-edit.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/{id}/delete", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("secure/recipe-delete.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

        app.get("/secure/recipe/new", ctx -> {
            if (ctx.sessionAttribute("user") != null) {
                ctx.render("secure/recipe-new.vm");
            } else {
                ctx.redirect(LOGIN_PAGE);
            }
        });

    }



}

*/
