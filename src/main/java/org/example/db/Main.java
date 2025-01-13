package org.example.db;

import java.sql.*;
import java.time.LocalDate;
import java.util.Date;

import io.javalin.*;
import oracle.jdbc.OracleDriver;
import oracle.ucp.jdbc.PoolDataSource;
import oracle.ucp.jdbc.PoolDataSourceFactory;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;

import static org.example.db.ConnectionManager.*;
import static org.example.db.users.UserDao.*;

public class Main {

    public static void main(String[] args) throws SQLException {

       ConnectionManager.setPds();
       //ConnectionManager.doSQL();

 //       RecipeDao.insert(new RecipeDto("Piept de pui la cuptor","Fel principal",5.0, 30,60,"Steps", false, LocalDate.now(),"userId"));
        System.out.println(RecipeDao.loadAll());

    //    isUserAlreadyUsed("userId");
     //   insertNewUserAndPass("userId", "pass");
       // ConnectionManager.SelectAllIngredients();
 // public static void addSomething(Context context){};

    }
}
