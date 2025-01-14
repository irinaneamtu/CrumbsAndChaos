package org.example.app;

import io.javalin.Javalin;
import io.javalin.http.Context;
import org.example.web.home.HomeController;
import org.example.web.users.UsersController;

public class Replacer {

    public static final String RECIPE_PAGE = "/recipe";
    public static final String DEFAULT_PAGE =  "/home";
    public static final String SECURE_PREFIX = "/secure";
    public static final String HOME_PAGE = SECURE_PREFIX + "/home";
    public static final String LOGIN_PAGE =  "/login";

    public static void main(String[] args){
        Javalin.create(javalinConfig -> {javalinConfig.showJavalinBanner =true;})
                .before(UsersController::checkUserIsLoggedIn) // check, run before all requests
                .exception(Exception.class, HomeController::showErrorPage) // generic error handling
                .get("hello1", ctx -> hello1_message(ctx))
                .get("/", ctx -> ctx.redirect(DEFAULT_PAGE)) // set default page

                .get(HOME_PAGE, HomeController::showHomePage)

                //--- USER ---//
                .get(LOGIN_PAGE, UsersController::showLoginPage)

                .start(8082);
        System.out.println("Server started on default 8082");
    }

    private static void hello1_message(Context ctx){
        ctx.result("Hello !");
    }
}
