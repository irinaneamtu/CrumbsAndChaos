package org.example.db.user;

import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//import wantsome.iCredit.db.service.ConnectionManager;

public class UserDao {
    public static boolean isUserAlreadyUsed(String username) {
        boolean checkUser = false;
        String sql = "SELECT * FROM APP_USERS WHERE username =?;";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                checkUser = true;
            }
            return checkUser;
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static boolean isUsernameAndPassCorrect(String username, String pass) {
        boolean checkUser = false;
        String sql = "SELECT * FROM APP_USERS WHERE username =? AND pass =?";
        try (
                Connection conn = ConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, username);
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
    public static void insertNewUserAndPass(String username, String pass) {
        String sql = "INSERT INTO APP_USERS(username,pass ) VALUES (?,?);";
        try (
                Connection conn = ConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2,  pass);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}