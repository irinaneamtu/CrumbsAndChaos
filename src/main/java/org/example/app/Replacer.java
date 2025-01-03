package org.example.app;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class Replacer {

    public static void main(String[] args){
        Javalin.create(javalinConfig -> {javalinConfig.showJavalinBanner =true;})
                .get("hello1", ctx -> hello1_message(ctx))
                .start(8081);
        System.out.println("Server started on default 8080");
    }

    private static void hello1_message(Context ctx){
        ctx.result("Hello !");
    }
}
