package org.example.app;

import io.javalin.Javalin;



import io.javalin.rendering.template.JavalinVelocity;
import org.example.web.home.HomeController;
import org.example.web.users.UsersController;

/**
 * Main class for web-based UI version.
 */
public class WhatDoICookWebApp {


     //* Main class for web-based UI version.


        // unsecure pages (can be accesses before login)
        public static final String LOGIN_PAGE = "/login";
        public static final String REGISTER_PAGE ="/register";
        public static final String LOGOUT_PAGE = "/logout";
        // secure pages (can be accesses only after login)
        public static final String SECURE_PREFIX = "/secure";
        public static final String HOME_PAGE = SECURE_PREFIX + "/home";
        public static final String TRANSACTIONS_PAGE = SECURE_PREFIX + "/transactions";
        public static final String TRANSACTIONS_PAGE_CHANGE_TYPE_ACTION = TRANSACTIONS_PAGE + "/change_state";
        public static final String TRANSACTIONS_CLIENT_LIST = TRANSACTIONS_PAGE + "/list";
        public static final String TRANSACTIONS_PAGE_DELETE_ACTION = TRANSACTIONS_PAGE + "/delete";
        public static final String TRANSACTIONS_PAGE_ADD_EDIT_ACTION = TRANSACTIONS_PAGE + "/add_edit";
        public static final String CLIENTS_PAGE = SECURE_PREFIX + "/clients";
        public static final String CLIENTS_PAGE_DELETE_ACTION = CLIENTS_PAGE + "/delete";
        public static final String CLIENTS_PAGE_ADD_EDIT_ACTION = CLIENTS_PAGE + "/add_edit";
        public static final String DEFAULT_PAGE = HOME_PAGE;

        public static void main(String[] args) {


          
            // enable the optional Velocity rendering engine (to recognize .vm files)
           // JavalinVelocity.init();
      //   JavalinVelocity.init(null);
     //  JavalinVelocity.init(null);
            //    JavalinVelocity.init();
            // configure and start web server
            Javalin clientWebApp =     Javalin.create(config -> {

                     config.staticFiles.add("/static"); // location of static resources (like images, .css ..), relative to '/src/main/resources' dir
              //       config.plugins.enableDevLogging(); // extra logging, for development/debug
                     //config.plugins.enableRouteOverview("/urls"); // creates a page with summary of all defined urls (on path /urls)
                     config.showJavalinBanner = false;
                   })

                    //--- COMMON ---//
                //    .before(UsersController::checkUserIsLoggedIn) // check, run before all requests
         //           .exception(Exception.class, ErrorPageController::showErrorPage) // generic error handling
                    .get("/", ctx -> ctx.redirect(DEFAULT_PAGE)) // set default page

                    //--- HOME ---//
                   .get(HOME_PAGE, HomeController::showHomePage)

          //          //--- USER ---//
                    .get(LOGIN_PAGE, UsersController::showLoginPage)
          //          .post(LOGIN_PAGE, UsersController::handleLoginRequest)
          //          .get(LOGOUT_PAGE, UsersController::handleLogoutRequest)
         //           .get(REGISTER_PAGE,UsersController::showRegisterPage)
         //           .post(REGISTER_PAGE,UsersController::handleRegisterRequest)
         //           //--- TRANSACTIONS ---//
         //           .get(TRANSACTIONS_PAGE, TransactionsListController::showTransactionsPage)
         //           .get(TRANSACTIONS_PAGE_CHANGE_TYPE_ACTION, TransactionsListController::handleChangeTypeRequest)
         //           .get(TRANSACTIONS_PAGE_DELETE_ACTION, TransactionsListController::handleDeleteRequest)
        //            .get(TRANSACTIONS_PAGE_ADD_EDIT_ACTION, AddEditTransactionController::showAddEditPage)
        //            .get(TRANSACTIONS_CLIENT_LIST, TransactionsListController::showTransactionsPageByClient)
        //            .post(TRANSACTIONS_PAGE_ADD_EDIT_ACTION, AddEditTransactionController::handleAddEditRequest)

         //           //--- CLIENTS ---//
       //             .get(CLIENTS_PAGE, ClientsListController::showClientsPage)
   //                 .get(CLIENTS_PAGE_DELETE_ACTION, ClientsListController::handleDeleteRequest)
     //               .get(CLIENTS_PAGE_ADD_EDIT_ACTION, AddEditClientController::showAddEditPage)
 //                   .post(CLIENTS_PAGE_ADD_EDIT_ACTION, AddEditClientController::handleAddEditRequest)
//
                   .start(8080); // use default port (8080; could specify a custom one here, if needed)
        }
    }

