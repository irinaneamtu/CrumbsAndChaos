package org.example.db.users;

import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
//import wantsome.iCredit.db.service.ConnectionManager;

public class UserDao {
    public static boolean isUserAlreadyUsed(String USER_ID_UQ) {
        boolean checkUser = false;
        String sql = "SELECT * FROM APPL_USER WHERE USER_ID_UQ =?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, USER_ID_UQ);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                checkUser = true;
            }
            return checkUser;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
    public static List<UserDto> loadAll() {
        String sql = "SELECT USER_ID_UQ FROM APPL_USER";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<UserDto> users = new ArrayList<>();
            while (rs.next()) {
                users.add(extractUsers(rs));
            }
            return users;

        } catch (SQLException e) {
            throw new RuntimeException("Error loading users: " + e.getMessage(), e);
        }
    }

    private static UserDto extractUsers(ResultSet rs) {
        try {
            return new UserDto(
                    rs.getString("USER_ID_UQ"));

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static boolean isUSER_ID_UQAndPassCorrect(String USER_ID_UQ, String pass) {
        boolean checkUser = false;
        String sql = "SELECT * FROM APPL_USER WHERE USER_ID_UQ =? AND password=?;";
        try (
                Connection conn = ConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, USER_ID_UQ);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                checkUser = true;
            }
            return checkUser;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
    public static void insertNewUserAndPass(String USER_ID_UQ, String pass) {
        String sql = "INSERT INTO APPL_USER(USER_ID_UQ,password) VALUES (?,?)";
        try (
                Connection conn = ConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, USER_ID_UQ);
            ps.setString(2,  pass);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

public static void checkAndCreateNewUser (String USER_ID_UQ, String pass){
        if (isUserAlreadyUsed(USER_ID_UQ))
            insertNewUserAndPass(USER_ID_UQ,pass);
                    else System.out.println("Invalid user.");;
}
}

/**
 12/23/2024, 2:59:59 PM
 -------------------------------------------------------------------------------------------
 "CREATE TABLE ADMIN.APPL_USER
 (
 USER_ID_UQ   VARCHAR2 (4000)  ,
 PASSWORD     VARCHAR2 (4000)  NOT NULL ,
 CREATIONDATE DATE ,
 EMAIL        VARCHAR2 (4000) ,
 FIELD2       VARCHAR2 (4000) ,
 FIELD3       VARCHAR2 (4000) ,
 FIELD4       VARCHAR2 (4000) ,
 FIELD5       VARCHAR2 (4000) ,
 FIELD6       NUMBER ,
 FIELD7       NUMBER ,
 FIELD8       NUMBER
 )
 TABLESPACE DATA
 LOGGING"
 Table ADMIN.APP_USER created.

 */