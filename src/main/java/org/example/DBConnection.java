package org.example;
import java.sql.*;
import oracle.ucp.jdbc.PoolDataSource;
import oracle.ucp.jdbc.PoolDataSourceFactory;
import oracle.jdbc.OracleDriver;
public class DBConnection {
 private static final String DB_USER= "ADMIN" ; //"JAVAUSER";
 private static final String DB_PASSWORD="Hpy*Java2023";//"vHvaYhKnRcyd6Bd";

 //    String DB_URL ="jdbc:oracle:thin:@adb.uk-london-1.oraclecloud.com:1522:gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com";
 private static final String DB_URL="jdbc:oracle:thin:@WC5THPIEJDOV5WXQ_medium?TNS_ADMIN=C:/irina/JAVA/Wallet_WC5THPIEJDOV5WXQ";
 private static final String CONN_FACTORY_CLASS_NAME="oracle.jdbc.pool.OracleDataSource";
 // Get the PoolDataSource for UCP
 PoolDataSource pds1 = PoolDataSourceFactory.getPoolDataSource();
 PoolDataSource pds = PoolDataSourceFactory.getPoolDataSource();

 public DBConnection() throws SQLException {
 }
 // Set the connection factory first before all other properties

 public void setPds(PoolDataSource pds) throws SQLException {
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

  this.pds = pds;
 }

        Connection conn = pds.getConnection();
// PreparedStatement ps = conn.prepareStatement("SELECT NAME FROM RECIPE");
 public static void doSQLWork(Connection conn) throws SQLException {
  String queryStatement = "SELECT RECIPE_NAME FROM RECIPE";

  System.out.println("\n Query is " + queryStatement);

  conn.setAutoCommit(false);
  // Prepare a statement to execute the SQL Queries.
  try (Statement statement = conn.createStatement();
       // Select 20 rows from the CUSTOMERS table from SH schema.
       ResultSet resultSet = statement.executeQuery(queryStatement)) {
   System.out.println(String.join(" ", "\nCUST_ID", "CUST_FIRST_NAME",
           "CUST_LAST_NAME", "CUST_CITY", "CUST_CREDIT_LIMIT"));
   System.out.println("-----------------------------------------------------------");
   while (resultSet.next()) {
    System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " +
            resultSet.getString(3)+ " " + resultSet.getString(4) + " " +
            resultSet.getInt(5));
   }
   System.out.println("\nCongratulations! You have successfully used Oracle Autonomous Database\n");
  }
 } // End of doSQLWork
}

