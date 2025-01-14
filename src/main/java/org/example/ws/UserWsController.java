package org.example.ws;

import io.javalin.http.Context;
import org.example.db.users.UserDao;

public class UserWsController {

    public static void getAllUsers(Context ctx) {
        ctx.json(UserDao.loadAll());
    }
}

