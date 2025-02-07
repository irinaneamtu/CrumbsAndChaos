package org.example.db.shoppingList;

import org.example.db.recipes.RecipeDto;

import java.sql.Date;
import java.util.ArrayList;

public class ShoppingListDto {
    private Long shoppingListId;
    private Date creationDate;
    private ArrayList<RecipeDto> recipe;
    private String userIdFk;
    private ArrayList<ShoppingListLinesDto> shoppingListLines;

    public ShoppingListDto(Long shoppingListId, Date creationDate, ArrayList<RecipeDto> recipe, String userIdFk, ArrayList<ShoppingListLinesDto> shoppingListLines) {
        this.shoppingListId = shoppingListId;
        this.creationDate = creationDate;
        this.recipe = recipe;
        this.userIdFk = userIdFk;
        this.shoppingListLines = shoppingListLines;
    }

    public Long getShoppingListId() {
        return shoppingListId;
    }

    public void setShoppingListId(Long shoppingListId) {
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

    public String getUserIdFk() {
        return userIdFk;
    }

    public void setUserIdFk(String userIdFk) {
        this.userIdFk = userIdFk;
    }

    public ArrayList<ShoppingListLinesDto> getShoppingListLines() {
        return shoppingListLines;
    }

    public void setShoppingListLines(ArrayList<ShoppingListLinesDto> shoppingListLines) {
        this.shoppingListLines = shoppingListLines;
    }
}

