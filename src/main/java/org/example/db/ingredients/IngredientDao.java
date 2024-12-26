package org.example.db.ingredients;

public class IngredientDao {
    String  sqlSelectAllIngredients = "Select * from INGREDIENT;";


}
/**
 *
 *
 ------------------------------------------------------------------------------------------
 "CREATE TABLE ADMIN.INGREDIENT
 (
 INGREDIENT_ID_UQ NUMBER (5) GENERATED ALWAYS AS IDENTITY
 ( START WITH 1 CACHE 20 ) ,
 INGREDIENT_NAME  VARCHAR2 (4000)  NOT NULL ,
 PACKAGEQUANTITY  NUMBER ,
 EXPIRATIONDATE   DATE ,
 EXPIRATIONTIME   NUMBER ,
 FIELD1           VARCHAR2 (4000) ,
 FIELD2           VARCHAR2 (4000) ,
 FIELD3           VARCHAR2 (4000) ,
 FIELD4           VARCHAR2 (4000) ,
 FIELD5           VARCHAR2 (4000) ,
 FIELD6           NUMBER ,
 FIELD7           NUMBER ,
 FIELD8           NUMBER
 )
 TABLESPACE DATA
 LOGGING"
 "ALTER TABLE ADMIN.INGREDIENT
 ADD CONSTRAINT INGREDIENT_PK PRIMARY KEY ( INGREDIENT_ID_UQ )
 USING INDEX LOGGING"



insert into INGREDIENT (INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Cotlet de porc',500);
    insert into INGREDIENT (INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Cimbru',500);
    insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Usturoi',1);
    insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Sare',1);
    insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
    values ( 'Piper',1);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values ( 'Piept de pui dezosat',500);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values ( 'Boia de ardei dulce',500);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values (,'Oregano uscat',1);
 insert into INGREDIENT (INGREDIENT_ID_UQ,INGREDIENT_NAME,PACKAGEQUANTITY)
 values ( 'Ulei de masline',1);

 */

// TODO Add unitate masura pt ingrediente, ex oregano 1 lingura sau oregano 20 grame, sau o metoda care ca calculeze ambele