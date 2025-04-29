package org.example.web.recipeIngredients;

import io.javalin.http.Context;
import org.example.web.users.UsersController;


import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;



/**
 * Handles the user interaction for adding or updating a note.
 */
public class AddEditRecipeIngredientsController {
/*
    static LocalDate datenow;

    static {
        // Register first some custom convertors for all our non-standard data types (Java classes) for which we need
        // conversion from form input values (submitted as String), see details: https://javalin.io/documentation#validation
        JavalinValidation.register(LocalDate.class, s -> !s.isEmpty() ? LocalDate.parse(s) : null);
        // JavalinValidation.register(Priority.class, s -> !s.isEmpty() ? Priority.valueOf(s) : null);
        JavalinValidation.register(Type.class, s -> !s.isEmpty() ? Type.valueOf(s) : null);
    }

    */

    /**
     * Called on GET, for both Add and Edit cases, it renders the input form
     */
    /*
    public static void showAddEditPage(Context ctx) {
        //read id from url
        long id = ctx.queryParamAsClass("id", Long.class).getOrDefault(-1L);

        if (id < 0) { //Add case

            //show empty form (with right default value for each field)
            renderAddEditForm(ctx, -1, -1, Type.DEPOSIT, 1, "RO49AAAA1B310075938400", "", datenow, "");

        } else { //Edit case

            //try load existing transaction from db
            TransactionDto transaction = TransactionDao.load(id)
                    .orElseThrow(() -> new RuntimeException("Transaction with id " + id + " not found!"));

            //show the page with the form pre-filled with transaction details
            renderAddEditForm(ctx,
                    transaction.getId(),
                    transaction.getClientID(),
                    transaction.getType(),
                    transaction.getAmount(),
                    transaction.getIBAN(),
                    transaction.getDescription(),
                    transaction.getTransactionDate(),
                    null); //no error the first time
        }
    }

    /**
     * Render the add or edit form. If id>=0, we are on 'edit' case (else on 'add')
     */
   /* private static void renderAddEditForm(Context ctx, long id, int clientID, Type type, double amount, String IBAN, String description, LocalDate transactionDate, String errorMsg) {
        Map<String, Object> model = new HashMap<>();

        //need to know, in .vm, if we are on Add or Edit case
        model.put("isEdit", id >= 0);

        //set default values for all visible inputs (relevant for edit case)
        model.put("prevId", id);
        model.put("prevClientID", clientID);
        model.put("prevType", type);
        model.put("prevAmount", amount);
        model.put("prevIBAN", IBAN);
        model.put("prevDescription", description);
        model.put("prevTransactionDate", transactionDate);


        //relevant for error cases (show validations errors)
        model.put("errorMsg", errorMsg);

        //needed for populating the list of options in drop-down inputs
        model.put("clientOptions", ClientDao.loadAllClientIDs());

        //  model.put("priorityOptions", Priority.values());
        model.put("typeOptions", Type.values());

        //add extra info for the common header (to show the username)
        UsersController.addUserInfoToModel(ctx, model);
        ctx.render("secure/add_edit_transaction.vm", model);
    }
*/
    /**
     * Called on POST, to handle the Add/Edit operation (with details entered by user in the form)
     */

    /*
    public static void handleAddEditRequest(Context ctx) {

        //read form values (posted as params)
        long id = ctx.formParamAsClass("id", Long.class).getOrDefault(-1L); //id may be missing (for 'add' case), use -1 as default
        int clientID = ctx.formParamAsClass("clientID", Integer.class).get();
        Type type = ctx.formParamAsClass("type", Type.class).get();
        //     Priority priority = ctx.formParamAsClass("priority", Priority.class).get();
        double amount = ctx.formParamAsClass("amount", Double.class).get();
        String IBAN = ctx.formParam("IBAN");
        String description = ctx.formParam("description");
        LocalDate transactionDate = ctx.formParamAsClass("transactionDate", LocalDate.class).get();


        //handle separately the refresh case, if required (to just reload the page and recompute dynamic fields based on previous values from form)
        String serverAction = ctx.formParam("serverAction");
        if (Objects.equals(serverAction, "refresh")) { //'refresh' action - we recompute some values, but still stay on same page (show form)
            renderAddEditForm(ctx, id, clientID, type, amount, IBAN, description, transactionDate, "");
        } else { //the regular add/edit operation
            tryPerformAddEditAction(ctx, id, clientID, type, amount, IBAN, description, transactionDate);
        }
    }
*/
    /**
     * Perform the Add/Edit operation: builds new/updated Note from form data and tries to save it to db:
     * - on success go to parent page (/notes)
     * - on error stay on form page, showing also the error message (and previous values for fields)
     */

   /*
    private static void tryPerformAddEditAction(Context ctx, long id, int clientID, Type type, double amount, String IBAN, String description, LocalDate transactionDate) {
        try {
            TransactionDto transaction = validateAndBuildTransaction(id, clientID, type, amount, IBAN, description, transactionDate);

            if (id < 0) { //Add  case
                TransactionDao.insert(transaction);
            } else { //Edit case
                TransactionDao.update(transaction);
            }

            ctx.redirect(TRANSACTIONS_PAGE); //go back to parent page
        } catch (Exception e) {
            //remain on same page, reload form including also the error message
            renderAddEditForm(ctx, id, clientID, type, amount, IBAN, description, transactionDate, e.getMessage());
        }
    }
*/
    /**
     * Method which validates input data (read as string values from form),
     * converts the values to right types, and builds a note from it
     */

    /*
    private static TransactionDto validateAndBuildTransaction(long id, int clientID, Type type, double amount, String IBAN, String description, LocalDate transactionDate) {

        if (description == null || description.isEmpty()) {
            throw new RuntimeException("Description is required!");
        }

        if (amount <= 0) {
            throw new RuntimeException("Amount must be positive!");
        }
        if (IBAN == null || IBAN.isEmpty()) {
            throw new RuntimeException("IBAN is required!");
        }
        if (type == null) {
            throw new RuntimeException("Type is required!");
        }

        return new TransactionDto(id, clientID, type, amount, IBAN, description, transactionDate);
    }
    */
}
