package org.example.db.users;

import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//import wantsome.iCredit.db.service.ConnectionManager;

public class UserDao {
    public static boolean isUserAlreadyUsed(String USER_ID_UQ) {
        boolean checkUser = false;
        String sql = "SELECT * FROM APP_USER WHERE USER_ID_UQ =?;";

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

    public static boolean isUSER_ID_UQAndPassCorrect(String USER_ID_UQ, String pass) {
        boolean checkUser = false;
        String sql = "SELECT * FROM APP_USER WHERE USER_ID_UQ =? AND password=?";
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
        String sql = "INSERT INTO APP_USER(USER_ID_UQ,password) VALUES (?,?);";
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
}

/**
 12/23/2024, 2:59:59 PM
 -------------------------------------------------------------------------------------------
 "CREATE TABLE ADMIN.APP_USER
 (
 USER_ID_UQ   VARCHAR2 (5) ,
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


 12/23/2024, 2:59:59 PM
 -------------------------------------------------------------------------------------------
 "ALTER TABLE ADMIN.APP_USER
 ADD CONSTRAINT APP_USER_PK PRIMARY KEY ( USER_ID_UQ )
 USING INDEX LOGGING"
 Table ADMIN.APP_USER altered.


 12/23/2024, 2:59:59 PM
 -------------------------------------------------------------------------------------------
 "CREATE SEQUENCE ADMIN.APP_USER_USER_ID_UQ_SEQ
 START WITH 1
 MINVALUE
 MAXVALUE
 CACHE 20"
 Error starting at line : 24 in command -
 CREATE SEQUENCE ADMIN.APP_USER_USER_ID_UQ_SEQ
 START WITH 1
 MINVALUE
 MAXVALUE
 CACHE 20
 Error report -
 ORA-01722: invalid number

 https://docs.oracle.com/error-help/db/ora-01722/01722. 00000 -  "unable to convert string value containing %s to a number: %s"
 *Document: YES
 *Cause:    The attempted conversion of a character string for column or
 expression to a number failed because the character string is not
 a valid numeric literal. Only numeric fields or character fields
 containing numeric data can be used in arithmetic functions or
 expressions. Only numeric fields can be added to or subtracted from
 dates. If "UNISTR" appears in the error message, the value is
 not compatible with the national character set and cannot be
 represented directly.
 *Action:   Use the LIKE expression to identify the problematic value. Ensure
 that it contains only digits, a sign, a decimal separator, and
 the character "E" or "e", and retry the operation.
 *Params:   1) invalid_char
 the character string that is being converted to a number or
 UNISTR (character string) if the character is not compatible
 with the database character set.
 2) column_or_expression: The column or expression from where the
 invalid character comes.


 12/23/2024, 2:59:59 PM
 -------------------------------------------------------------------------------------------
 "CREATE OR REPLACE TRIGGER ADMIN.APP_USER_USER_ID_UQ_TRG
 BEFORE INSERT ON ADMIN.APP_USER
 FOR EACH ROW
 BEGIN
 :NEW.USER_ID_UQ := ADMIN.APP_USER_USER_ID_UQ_SEQ.NEXTVAL;
 END;"
 Trigger ADMIN.APP_USER_USER_ID_UQ_TRG compiled


 */