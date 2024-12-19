package org.example.db.user;

import io.javalin.Javalin;

public class User {
    String userId;
    String password;

}

/**
 create table APPUSERS (
 USER_ID_UQ varchar2(4000) not null constraint USER_ID_UQ primary key,
 PASSWORD varchar2(4000) not null,
 CREATIONDATE DATE,
 FIELD1 varchar2(4000),
 FIELD2 varchar2(4000),
 FIELD3 varchar2(4000),
 FIELD4 varchar2(4000),
 FIELD5 varchar2(4000),
 FIELD6 number,
 FIELD7 number,
 FIELD8 number
 );

 insert into APPUSERS  (USER_ID_UQ, PASSWORD)
 values ('user','pass');
*/