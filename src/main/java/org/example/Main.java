package org.example;

import java.sql.*;
import oracle.jdbc.OracleDriver;
import oracle.ucp.jdbc.PoolDataSource;
import oracle.ucp.jdbc.PoolDataSourceFactory;

public class Main {

    public static void main(String[] args) throws SQLException {

        //TODO move DB connection from main
        /*
DBConnection ADB = new DBConnection();
        PoolDataSource pds = PoolDataSourceFactory.getPoolDataSource();
ADB.setPds(pds);
        // Get the database connection from UCP.
        try (Connection conn = pds.getConnection()) {
            System.out.println("Available connections after checkout: "
                    + pds.getAvailableConnectionsCount());
            System.out.println("Borrowed connections after checkout: "
                    + pds.getBorrowedConnectionsCount());
            // Perform a database operation
            DBConnection.doSQLWork(conn);
        } catch (SQLException e) {
            System.out.println("ADBQuickStart - "
                    + "doSQLWork()- SQLException occurred : " + e.getMessage());
        }

        */
           String DB_USER= "ADMIN" ; //"JAVAUSER";
        String DB_PASSWORD="Hpy*Java2023";//"vHvaYhKnRcyd6Bd";

    //    String DB_URL ="jdbc:oracle:thin:@adb.uk-london-1.oraclecloud.com:1522:gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com";
         final String DB_URL="jdbc:oracle:thin:@WC5THPIEJDOV5WXQ_medium?TNS_ADMIN=C:/irina/JAVA/Wallet_WC5THPIEJDOV5WXQ";
        final String CONN_FACTORY_CLASS_NAME="oracle.jdbc.pool.OracleDataSource";
        // Get the PoolDataSource for UCP


        PoolDataSource pds = PoolDataSourceFactory.getPoolDataSource();

        // Set the connection factory first before all other properties
        pds.setConnectionFactoryClassName(CONN_FACTORY_CLASS_NAME);
        pds.setURL(DB_URL);
        pds.setUser(DB_USER);
        pds.setPassword(DB_PASSWORD);
        pds.setConnectionPoolName("JDBC_UCP_POOL");

        // Default is 0. Set the initial number of connections to be created
        // when UCP is started.
        pds.setInitialPoolSize(5);

        // Default is 0. Set the minimum number of connections
        // that is maintained by UCP at runtime.
        pds.setMinPoolSize(5);

        // Default is Integer.MAX_VALUE (2147483647). Set the maximum number of
        // connections allowed on the connection pool.
        pds.setMaxPoolSize(20);



        try(Connection conn = pds.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT RECIPE_NAME FROM RECIPE");
            ResultSet rs = ps.executeQuery())
        {while (rs.next())
            System.out.println(rs.getString(1));}


   }
}
