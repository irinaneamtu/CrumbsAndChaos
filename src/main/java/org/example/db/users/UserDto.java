package org.example.db.users;




public class UserDto {
    public  String USER_ID_UQ;
    public String salt;
    public  String hashedPassword;

    public UserDto(String USER_ID_UQ, String salt, String hashedPassword) {
        this.USER_ID_UQ = USER_ID_UQ;
        this.salt = salt;
        this.hashedPassword = hashedPassword;
    }

    public UserDto(String userIdUq) {
        this.USER_ID_UQ = userIdUq;
    }

    public String getUSER_ID_UQ() {
        return USER_ID_UQ;
    }

    public void setUSER_ID_UQ(String USER_ID_UQ) {
        this.USER_ID_UQ = USER_ID_UQ;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }
}