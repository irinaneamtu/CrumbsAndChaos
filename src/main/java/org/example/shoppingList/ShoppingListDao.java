package org.example.shoppingList;

import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.db.users.UserDto;

import java.sql.Date;
import java.util.ArrayList;

public class ShoppingListDao {
    private String shoppingListId;
    private Date creationDate;
    private ArrayList<RecipeDto> recipe;
    private UserDto user;
    private ArrayList<ShoppingListLinesDto> shoppingListLines;

    public ShoppingListDao(String shoppingListId, Date creationDate, ArrayList<RecipeDto> recipe, UserDto user, ArrayList<ShoppingListLinesDto> shoppingListLines) {
        this.shoppingListId = shoppingListId;
        this.creationDate = creationDate;
        this.recipe = recipe;
        this.user = user;
        this.shoppingListLines = shoppingListLines;
    }

    public String getShoppingListId() {
        return shoppingListId;
    }

    public void setShoppingListId(String shoppingListId) {
        this.shoppingListId = shoppingListId;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public ArrayList<RecipeDto> getRecipe() {
        return recipe;
    }

    public void setRecipe(ArrayList<RecipeDto> recipe) {
        this.recipe = recipe;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public ArrayList<ShoppingListLinesDto> getShoppingListLines() {
        return shoppingListLines;
    }

    public void setShoppingListLines(ArrayList<ShoppingListLinesDto> shoppingListLines) {
        this.shoppingListLines = shoppingListLines;
    }
}

/**
 12/22/2024, 5:29:14 PM
 -------------------------------------------------------------------------------------------
 "CREATE TABLE ADMIN.SHOPPING_LIST
 (
 SHOPPING_LIST_ID NUMBER GENERATED ALWAYS AS IDENTITY
 ( START WITH 1 CACHE 20 ) ,
 CREATION_DATE    DATE ,
 RECIPE           VARCHAR2 (20)
 )
 LOGGING"
 Table ADMIN.SHOPPING_LIST created.


 12/22/2024, 5:29:14 PM
 -------------------------------------------------------------------------------------------
 "ALTER TABLE ADMIN.SHOPPING_LIST
 ADD CONSTRAINT SHOPPING_LIST_PK PRIMARY KEY ( SHOPPING_LIST_ID )
 USING INDEX LOGGING"
 Table ADMIN.SHOPPING_LIST altered.

 12/22/2024, 5:41:46 PM
 -------------------------------------------------------------------------------------------
 "CREATE TABLE ADMIN.SHOPPING_LIST_LINES
 (
 SHOPPING_LIST_ID_FK     NUMBER ,
 SL_LINE                 NUMBER ,
 PRODUCT_ID_FK           NUMBER ,
 QUANTITY_NEEDED         NUMBER ,
 MINIMUM_QUANTITY        NUMBER ,
 NOTES                   VARCHAR2 (20) ,
 MINIMUM_EXPIRATION_DATE DATE
 )
 LOGGING"
 Table ADMIN.SHOPPING_LIST_LINES created.


 12/22/2024, 5:41:46 PM
 -------------------------------------------------------------------------------------------
 "ALTER TABLE ADMIN.SHOPPING_LIST_LINES
 ADD CONSTRAINT SHOPPING_LIST_LINES_PK PRIMARY KEY ( SHOPPING_LIST_ID_FK, SL_LINE )
 USING INDEX LOGGING"
 Table ADMIN.SHOPPING_LIST_LINES altered.


 12/22/2024, 5:41:46 PM
 -------------------------------------------------------------------------------------------
 "ALTER TABLE ADMIN.SHOPPING_LIST_LINES
 ADD CONSTRAINT FK_SL_ID FOREIGN KEY
 (
 SHOPPING_LIST_ID_FK
 )
 REFERENCES ADMIN.SHOPPING_LIST ( SHOPPING_LIST_ID )
 ON DELETE CASCADE
 NOT DEFERRABLE NOVALIDATE"
 Table ADMIN.SHOPPING_LIST_LINES altered.

 12/22/2024, 5:41:46 PM
 -------------------------------------------------------------------------------------------
 "CREATE TABLE ADMIN.SHOPPING_LIST_LINES
 (
 SHOPPING_LIST_ID_FK     NUMBER ,
 SL_LINE                 NUMBER ,
 PRODUCT_ID_FK           NUMBER ,
 QUANTITY_NEEDED         NUMBER ,
 MINIMUM_QUANTITY        NUMBER ,
 NOTES                   VARCHAR2 (20) ,
 MINIMUM_EXPIRATION_DATE DATE
 )
 LOGGING"
 Table ADMIN.SHOPPING_LIST_LINES created.


 12/22/2024, 5:41:46 PM
 -------------------------------------------------------------------------------------------
 "ALTER TABLE ADMIN.SHOPPING_LIST_LINES
 ADD CONSTRAINT SHOPPING_LIST_LINES_PK PRIMARY KEY ( SHOPPING_LIST_ID_FK, SL_LINE )
 USING INDEX LOGGING"
 Table ADMIN.SHOPPING_LIST_LINES altered.


 12/22/2024, 5:41:46 PM
 -------------------------------------------------------------------------------------------
 "ALTER TABLE ADMIN.SHOPPING_LIST_LINES
 ADD CONSTRAINT FK_SL_ID FOREIGN KEY
 (
 SHOPPING_LIST_ID_FK
 )
 REFERENCES ADMIN.SHOPPING_LIST ( SHOPPING_LIST_ID )
 ON DELETE CASCADE
 NOT DEFERRABLE NOVALIDATE"
 Table ADMIN.SHOPPING_LIST_LINES altered.



 12/22/2024, 5:42:28 PM
 -------------------------------------------------------------------------------------------
 "DROP INDEX ADMIN.SHOPPING_LIST_LINES_PK"
 Error starting at line : 2 in command -
 DROP INDEX ADMIN.SHOPPING_LIST_LINES_PK
 Error report -
 ORA-02429: cannot drop index used for enforcement of unique/primary key

 https://docs.oracle.com/error-help/db/ora-02429/02429. 00000 -  "cannot drop index used for enforcement of unique/primary key"
 *Cause:    user attempted to drop an index that is being used as the
 enforcement mechanism for unique or primary key.
 *Action:   drop the constraint instead of the index.


 12/22/2024, 5:42:28 PM
 -------------------------------------------------------------------------------------------
 "ALTER TABLE ADMIN.SHOPPING_LIST_LINES
 ADD CONSTRAINT FK_PRODUCT FOREIGN KEY
 (
 PRODUCT_ID_FK
 )
 REFERENCES ADMIN.PRODUCT
 (
 PRODUCT_ID
 )
 ON DELETE CASCADE
 NOT DEFERRABLE NOVALIDATE"
 Table ADMIN.SHOPPING_LIST_LINES altered.




 */