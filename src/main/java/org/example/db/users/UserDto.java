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
}