package org.example.web.home;
import io.javalin.http.Context;
import org.example.web.users.UsersController;
import org.jetbrains.annotations.NotNull;


import java.util.HashMap;
import java.util.Map;

public class HomeController {
    public static void showHomePage(Context ctx) {
        Map<String, Object> model = new HashMap<>();
        UsersController.addUserInfoToModel(ctx, model);
        ctx.render("secure/home.vm", model);
    }

    public static void showErrorPage(@NotNull Exception e, @NotNull Context context) {
    }
}
