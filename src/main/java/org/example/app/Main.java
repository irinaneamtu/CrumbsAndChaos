package org.example.app;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.*;

import io.javalin.rendering.template.JavalinVelocity;
import org.example.db.ConnectionManager;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.web.home.HomeController;
import org.example.web.users.UsersController;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.javalin.rendering.template.JavalinVelocity.*;

public class Main {
    public static final String HOME_PAGE = "/secure/home";
    public static final String LOGIN_PAGE = "/login";
    public static final String DEFAULT_PAGE = "/home";
public static final String SECURE_PREFIX = "/secure";

    public static void main(String[] args) throws SQLException {
        ConnectionManager.setPds();
     //   System.out.println(RecipeDao.loadAll());
        List<RecipeDto> recipes = RecipeDao.loadAll();
System.out.println(recipes);

            Javalin app = Javalin.create(config -> {
                config.staticFiles.add("/public");
            }).start(8083);

            JavalinVelocity.init(null);

            app.get("/", ctx -> {
                Map<String, Object> model = new HashMap<>();
                model.put("name", "User");
                model.put("recipes", recipes);
                ctx.render("templates/home.vm", model);


            });
        }  }