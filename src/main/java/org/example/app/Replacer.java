package org.example.app;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.rendering.template.JavalinVelocity;
import org.example.db.ConnectionManager;
import org.example.db.recipes.RecipeDao;
import org.example.web.home.HomeController;
import org.example.web.users.UsersController;

import java.sql.SQLException;





/*
public class Replacer {

    public static final String RECIPE_PAGE = "/recipe";
    public static final String DEFAULT_PAGE =  "/home";
    public static final String SECURE_PREFIX = "/secure";
    public static final String HOME_PAGE = SECURE_PREFIX + "/home";
    public static final String LOGIN_PAGE =  "/login";

    public static void main(String[] args) throws SQLException {
        ConnectionManager.setPds();
        System.out.println(RecipeDao.loadAll());


        Javalin app = Javalin.create(javalinConfig ->
                {javalinConfig.showJavalinBanner =true;
                    JavalinVelocity.init();
                }) .start(8082);
                app.before(UsersController::checkUserIsLoggedIn) // check, run before all requests
                .exception(Exception.class, HomeController::showErrorPage) // generic error handling
                .get("hello1", ctx -> hello1_message(ctx))
                .get("/", ctx -> ctx.redirect(DEFAULT_PAGE)) // set default page

                .get(HOME_PAGE, HomeController::showHomePage)

                //--- USER ---//
                .get(LOGIN_PAGE, UsersController::showLoginPage);


        System.out.println("Server started on default 8082");
  //      app.get("/login", ctx -> {
    //        ctx.render("login.vm");
      //  });
    }

    private static void hello1_message(Context ctx){
        ctx.result("Hello !");
    }
}

//TODO: how to display the login page?
*/