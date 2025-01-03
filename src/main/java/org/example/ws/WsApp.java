package org.example.ws;

import io.javalin.Javalin;

import static org.eclipse.jetty.util.component.LifeCycle.start;

public class WsApp {
    public static void main(String[] args){
        Javalin.create(javalinConfig -> {
            javalinConfig.bundledPlugins.enableDevLogging();
            javalinConfig.bundledPlugins.enableRouteOverview("/");  //creates a default page with summary of all defined urls
            javalinConfig.showJavalinBanner =true;})
                .get("ws/recipes",RecipeWsController::getAllRecipes)
                        .start();


        System.out.println("WS started");
    }
}
