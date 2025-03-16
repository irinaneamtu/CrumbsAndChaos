package org.example.ws;

import io.javalin.Javalin;
import org.example.db.ConnectionManager;
import org.example.db.recipes.RecipeDao;
import org.example.db.users.UserDao;

import java.sql.SQLException;

import static org.eclipse.jetty.util.component.LifeCycle.start;

public class WsApp {
    public static void main(String[] args) throws SQLException {
        ConnectionManager.setPds();
      //  UserDao.loadAll();
        RecipeDao.loadAll();
        Javalin.create(javalinConfig -> {
   //         javalinConfig.bundledPlugins.enableDevLogging();
      //      javalinConfig.bundledPlugins.enableRouteOverview("/");  //creates a default page with summary of all defined urls
            javalinConfig.showJavalinBanner =true;})
                .get("/ws/recipes",RecipeWsController::getAllRecipes)
                .get("/ws/users",UserWsController::getAllUsers)
                        .start(8083);


        System.out.println("WS started");
    }
}
