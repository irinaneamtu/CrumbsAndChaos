package org.example.db;

import java.sql.*;
import io.javalin.*;
import oracle.jdbc.OracleDriver;
import oracle.ucp.jdbc.PoolDataSource;
import oracle.ucp.jdbc.PoolDataSourceFactory;

import static org.example.db.ConnectionManager.*;
import static org.example.db.users.UserDao.*;

public class Main {

    public static void main(String[] args) throws SQLException {

       ConnectionManager.setPds();
 //      ConnectionManager.doSQL();

    //    isUserAlreadyUsed("userId");
     //   insertNewUserAndPass("userId", "pass");
       // ConnectionManager.SelectAllIngredients();
 // public static void addSomething(Context context){};

    }
}
