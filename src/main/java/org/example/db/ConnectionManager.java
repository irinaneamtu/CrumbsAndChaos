package org.example.db;

import oracle.ucp.jdbc.PoolDataSource;
import oracle.ucp.jdbc.PoolDataSourceFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConnectionManager {
    static final String DB_USER = "ADMIN"; //"JAVAUSER";
    static final String DB_PASSWORD = "UUBYLIHMPUSZPV22p";//"vHvaYhKnRcyd6Bd";

 //    static final String DB_URL = "jdbc:oracle:thin:@wc5thpiejdov5wxq_high?TNS_ADMIN=C:/irina/JAVA/Wallet_WC5THPIEJDOV5WXQ";
// linux url
  static final String DB_URL = "jdbc:oracle:thin:@gc23653da01dbbe_uubylihmpuszpv22_medium?TNS_ADMIN=/home/irina_neamtu/WhatDoICook/Wallet_UUBYLIHMPUSZPV22";
//windows url
  //  static final String DB_URL = "jdbc:oracle:thin:@WC5THPIEJDOV5WXQ_medium?TNS_ADMIN=C:/irina/JAVA/Wallet_WC5THPIEJDOV5WXQ";


// (description= (retry_count=20)(retry_delay=3)(address=(protocol=tcps)(port=1522)(host=adb.uk-london-1.oraclecloud.com))(connect_data=(service_name=gc23653da01dbbe_uubylihmpuszpv22_medium.adb.oraclecloud.com))(security=(ssl_server_dn_match=yes)))




    
    static final String CONN_FACTORY_CLASS_NAME = "oracle.jdbc.pool.OracleDataSource";
    static PoolDataSource pds = PoolDataSourceFactory.getPoolDataSource();

    public ConnectionManager() throws SQLException {
    }

    public static void setPds() throws SQLException {

        // Set the connection factory first before all other properties
        pds.setConnectionFactoryClassName(CONN_FACTORY_CLASS_NAME);
        pds.setURL(DB_URL);
        pds.setUser(DB_USER);
        pds.setPassword(DB_PASSWORD);
        pds.setConnectionPoolName("JDBC_UCP_POOL");

        // Default is 0. Set the initial number of connections to be created
        // when UCP is started.
        pds.setInitialPoolSize(20);

        // Default is 0. Set the minimum number of connections
        // that is maintained by UCP at runtime.
        pds.setMinPoolSize(20);

        // Default is Integer.MAX_VALUE (2147483647). Set the maximum number of
        // connections allowed on the connection pool.
        pds.setMaxPoolSize(20);

    }

    /**
     * Provides a connection to the db, taken from the connection pool.
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = pds.getConnection();
        return pds.getConnection();
    }

    final static void doSQL() throws SQLException {


        PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM RECIPE");
        ResultSet rs = ps.executeQuery();
        {
            while (rs.next()) {
                System.out.print(rs.getString(1)+ " ");

                System.out.println(rs.getString(2));
            }
            }

    }
    final static void SelectAllIngredients() throws SQLException {


        PreparedStatement ps = getConnection().prepareStatement("SELECT INGREDIENT_NAME FROM INGREDIENT");
        ResultSet rs = ps.executeQuery();
        {
            while (rs.next())
                System.out.println(rs.getString(1));
        }

    }
}
