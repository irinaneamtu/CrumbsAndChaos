package org.example.web.home;

import io.javalin.http.Context;


import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import org.example.db.users.UserDao.*;
import static org.example.app.Main.*;
import static org.example.db.users.UserDao.isUsernameAndPassCorrect;


/**
 * Controller handling all action related to user authentication.
 * <p>
 * NOTE: for a more complex way to do authentication, with checking per url, including specific user roles, see:
 * https://javalin.io/documentation#access-manager
 */
public class UsersController {

    public static void checkUserIsLoggedIn(Context ctx) {
        if (isRestrictedPage(ctx.path()) //only some pages should be checked (the rest are always allowed, like /login or static resources)
                && ctx.sessionAttribute("currentUser") == null) { //no user on session (not logged in yet, or has expired)
            ctx.redirect(LOGIN_PAGE);
        }
    }

    private static boolean isRestrictedPage(String path) {
        return path.startsWith(SECURE_PREFIX);
    }

    public static void showLoginPage(Context ctx) {
        renderLoginPage(ctx, null, null);
    }

    public static void showRegisterPage(Context ctx) {
        renderRegisterPage(ctx, null, null);
    }


    public static void handleLoginRequest(Context ctx) {
        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        if (isUsernameAndPassCorrect(username, password)) { //login ok
            ctx.sessionAttribute("currentUser", username); //save user on session
            ctx.redirect(DEFAULT_PAGE); //go to default page
        } else { //login failed
            renderLoginPage(ctx, username, "Invalid username or password");
        }
    }

    public static void handleRegisterRequest(Context ctx) {
        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        if (!isUserAlreadyUsed(username)) { //register ok
            ctx.sessionAttribute("currentUser", username); //save user on session
            ctx.redirect(DEFAULT_PAGE); //go to default page
            insertNewUserAndPass(username,password);
        } else { //login failed
            renderLoginPage(ctx, username, "Invalid username or password");
        }
    }


    public static void handleLogoutRequest(Context ctx) {
        ctx.sessionAttribute("currentUser", null); //remove user from session (by setting value to null)
        ctx.redirect(LOGIN_PAGE);
    }

    private static void renderLoginPage(Context ctx, String username, String error) {
        Map<String, Object> model = new HashMap<>();
        model.put("username", username);
        model.put("error", error);
        ctx.render("login.vm", model);
    }

    private static void renderRegisterPage(Context ctx, String username, String error) {
        Map<String, Object> model = new HashMap<>();
        model.put("username", username);
        model.put("error", error);
        ctx.render("register.vm", model);
    }

    /**
     * To be called from other controllers, when preparing response page.
     * Adds to model the info about current user as expected by the common header.vm
     */
    public static void addUserInfoToModel(Context ctx, Map<String, Object> model) {
        model.put("currentUser", ctx.sessionAttribute("currentUser"));
    }
}
