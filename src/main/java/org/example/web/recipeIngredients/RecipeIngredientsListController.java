package org.example.web.recipeIngredients;

import io.javalin.http.Context;
import org.example.db.recipes.RecipeDao;
import org.example.db.recipes.RecipeDto;
import org.example.db.recipes.RecipeIngredientDao;
import org.example.db.recipes.RecipeIngredientDto;
import org.example.web.users.UsersController;

import java.sql.SQLException;
import java.util.*;

import static java.util.stream.Collectors.*;


/**
 * Controller for the Notes page - displaying the list of notes, with sorting/filtering options
 * <p>
 * Note that the small pages for add/edit note have a separate controller: {@link AddEditRecipeIngredientsController}
 */
public class RecipeIngredientsListController {
    /**
     * Called on GET, it builds and returns the transaction list page (as response to client GET request)
     */


    private static String fromQueryOrSession(Context ctx, String name) {
        String param = ctx.queryParam(name); //read it from current request (if sent)
        if (param != null) {
            ctx.sessionAttribute(name, param); //if found, save it to session for later
        } else {
            param = ctx.sessionAttribute(name); //if not found, try to read it from session
        }
        System.out.println("Paramater " + param);
        return param;
    }

    private static String getFilterFromQueryOrSes(Context ctx) {
        String param = fromQueryOrSession(ctx, "recipeId");
        return param == null ?
                null : param;
    }

    public static void showTransactionsPage(Context ctx) throws SQLException {

        // load recipe ingredients  notes from db
   //     List<RecipeIngredientDto> allRecipeIngredients = RecipeIngredientDao.loadAll();
      //  System.out.println("allRecipeIngredients " + allRecipeIngredients);
        // prepare the recipe ingredients list for display in UI (applying filtering and sorting)
       String filterRecipeId = getFilterFromQueryOrSes(ctx);
        Integer recipeId = filterRecipeId == null ? null : Integer.parseInt(filterRecipeId);
       // List<RecipeIngredientDto> allRecipeIngredientsFiltered = allRecipeIngredients.stream()
         //       .filter(n -> recipeId == null || n.getRecipeId() == recipeId)
           //     .collect(toList());

      //  List<Map<Integer, String>> recipeOptions = RecipeDao.loadAllRecipeIDsAndNames();
    // displays the ID ok
        //   List<Integer> recipeOptions =  RecipeDao.loadAllRecipeIDs();

        List<RecipeIngredientDto> recipeIngredientsOptions = RecipeIngredientDao.loadAllInfoByID(recipeId);

        List<RecipeDto> recipeOptions = RecipeDao.loadAll();
        System.out.println(recipeOptions);
    //    List<RecipeIngredientDto> allRecipeIngredients = RecipeIngredientDao.loadAllInfoByID(recipeId);
    //    List<RecipeIngredientDto> recipeIngredientDtos = RecipeIngredientDao.getRecipeIngredientByRecipeId(recipeId);
       // System.out.println(recipeIngredientDtos);
        Map<String, Object> model = new HashMap<>();
       // model.put("recipeIngredients", allRecipeIngredients);

        model.put("recipeId", recipeId);
      //  model.put("RECIPE_NAME", RecipeDao.loadRecipeNameById(recipeId));

      //  model.put("RECIPE_ID_UQ", recipeOptions.isEmpty() ? null : recipeOptions.get(0));
       // model.put("prevRecipeId", recipeId);
       // model.put("crtFilter", filterRecipeId);
        model.put("recipeOptions",recipeOptions);
     // working    model.put("recipeIngredientsOptions", recipeIngredientsOptions);
        model.put("recipeIngredientsOptions", recipeIngredientsOptions);

      //  model.put("recipes", RecipeDao.loadAll());
       // model.put("filter", recipeId);
        // render the page for client, based on Velocity file (.vm) and model with data
        ctx.render("secure/recipeIngredientsList.vm", model);
    }


        public static void showRecipeIngredientsByRecipeId(Context ctx) {

        int recipeId = Integer.parseInt(ctx.queryParam("recipeId"));
        // load all notes from db
        List<RecipeIngredientDto> allRecipeIngredients = RecipeIngredientDao.loadAllByRecipeId(recipeId);
        System.out.println(recipeId);
        // prepare the notes list for display in UI (applying filtering and sorting)
        String filterRecipeId = getFilterFromQueryOrSes(ctx);
        System.out.println("filterRecipeId " + filterRecipeId);
        //    Order order = getOrderFromQueryOrSes(ctx);
        List<RecipeIngredientDto> recipeIngredients = allRecipeIngredients.stream()
                .filter(n -> recipeId == 0 || n.getRecipeId() == recipeId)
                .collect(toList());
/*
      // prepare also the summary data (for graphs)
List<Integer> recipeOptions = RecipeDao.loadAllRecipeIDs();
        // put all relevant data on model
        Map<String, Object> model = new HashMap<>();
        model.put("recipeIngredients", recipeIngredients);
        model.put("recipeId", recipeId);
        model.put("prevRecipeId", recipeId);
        model.put("crtFilter", filterRecipeId);
        model.put("recipeOptions", recipeOptions);
        model.put("filter", recipeId);
        // render the page for client, based on Velocity file (.vm) and model with data
        ctx.render("secure/recipeIngredientsList.vm", model);

 */
    }

    // Method to retrieve all recipe ingredients for a specific recipe ID
    public List<RecipeIngredientDto> getRecipeIngredientsByRecipeId(int recipeId) {
        // Call the service or DAO layer to fetch the data
        return RecipeIngredientDao.loadAllByRecipeId(recipeId);
    }

    // Method to retrieve all available recipe IDs (for populating the dropdown)
    public List<Integer> getAllRecipeIds() {
        // Call the service or DAO layer to fetch the data
        return RecipeDao.loadAllRecipeIDs();
    }

    public static void showTransactionsPageByClient(Context ctx) {
        //  int clientID = ctx.pathParamAsClass("clientID", Integer.class).get();
        int recipeId = Integer.parseInt(ctx.queryParam("recipeId"));
        // load all notes from db

        // prepare the notes list for display in UI (applying filtering and sorting)
        String filterRecipeId = getFilterFromQueryOrSes(ctx);
        System.out.println("filterRecipeId " + filterRecipeId);
        //    Order order = getOrderFromQueryOrSes(ctx);
        List<RecipeIngredientDto> allRecipeIngredients = RecipeIngredientDao.loadAllByRecipeId(recipeId);
        System.out.println(recipeId);

        // prepare also the summary data (for graphs)



        // put all relevant data on model
        Map<String, Object> model = new HashMap<>();
        model.put("recipeIngredients", allRecipeIngredients);
        model.put("recipeId", recipeId);
        model.put("prevRecipeId", recipeId);
        model.put("crtFilter", filterRecipeId);
        model.put("recipeOptions", RecipeIngredientDao.loadAll());
        model.put("filter", recipeId);
        model.put("recipeOptions", RecipeDao.loadAllRecipeIDs());

        model.put("filter", recipeId);
        UsersController.addUserInfoToModel(ctx, model); //adds info needed by common header

        // render the page for client, based on Velocity file (.vm) and model with data
        ctx.render("secure/transactions.vm", model);
    }
}
    /**
     * Get the value for Type filter to use - either Active/Completed, or null if no filter is applied (All)
     * Tries to get it first from the query params of current request,
     * and if not found, also check on user session (for a filter saved from a previous request)
     */



/**
 * Generic helper method which helps us get a param given by name from multiple possible locations:
 * - either from the query params of current request (in which case also saves it on session)
 * - or else from the user session (if found at least there)
 * - or else return null (so default should apply)

private static String fromQueryOrSession(Context ctx, String name) {
    String param = ctx.queryParam(name); //read it from current request (if sent)
    if (param != null) {
        ctx.sessionAttribute(name, param); //if found, save it to session for later
    } else {
        param = ctx.sessionAttribute(name); //if not found, try to read it from session
    }
    System.out.println("Paramater " + param);
    return param;
}

/**
 * Get the list of notes ready for display, after applying the specified Type filter and sorting

private static List<TransactionDto> getTransactionsToDisplay(List<TransactionDto> allTransactions,
                                                             String typeFilter) {
    return allTransactions.stream()
            // .filter(n -> typeFilter == null || n.getType() == typeFilter)
            //    .sorted(getDisplayComparator(order))
            .collect(toList());
}


/**
 * Called on Change Type action from UI, it toggles the type (between Active/Completed)
 * for the given note (identified based on query param)

public static void handleChangeTypeRequest(Context ctx) {
    long id = ctx.queryParamAsClass("id", Long.class).get();
    TransactionDao.load(id).ifPresent(transaction -> {
        TransactionDto updatedNote = new TransactionDto(
                transaction.getId(), transaction.getClientID(), transaction.getType(), transaction.getAmount(), transaction.getIBAN(), transaction.getDescription(), transaction.getTransactionDate());
        TransactionDao.update(updatedNote);
    });
    ctx.redirect(TRANSACTIONS_PAGE);
}

private static Type nextType(Type type) {
    return type == Type.WITHDRAWAL ? Type.DEPOSIT : Type.WITHDRAWAL;
}

/**
 * Called on Delete note request from UI, it deletes given note

public static void handleDeleteRequest(Context ctx) {
    long id = ctx.queryParamAsClass("id", Long.class).get();
    TransactionDao.delete(id);
    ctx.redirect(TRANSACTIONS_PAGE);
}

 }
 */