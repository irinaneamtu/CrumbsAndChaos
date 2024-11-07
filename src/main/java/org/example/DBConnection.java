package org.example;
import java.sql.*;
public class DBConnection {
 //      java.security.Security.setProperty("networkaddress.cache.ttl" , "0");
 String user="JAVAUSER";
 String password="vHvaYhKnRcyd6Bd";
   // jdbc:oracle:thin:[<user>/<password>]@<host>[:<port>]:<SID>
//   String oracleUrl= "jdbc:oracle:thin:["+user + "/"+ password+"]@adb.uk-london-1.oraclecloud.com[:1522]:gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com";
//service name
    String   oracleJdbcUrl = "jdbc;oracle;thin;@" +
               "(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)" +
               "(HOST=adb.uk-london-1.oraclecloud.com)(PORT=1522))" +
               "(CONNECT_DATA=(SERVICE_NAME=gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com)))";

    Connection conn = DriverManager.getConnection(oracleJdbcUrl, user, password);



 // Creating a statement
 Statement statement = conn.createStatement();
 String  sqlSelectAllRecipe = "Select * from RECIPE;";
 // Executing query


public void getResult() throws SQLException {
 boolean m = statement.execute(sqlSelectAllRecipe);
 if (m == true)
  System.out.println(
          "query successfully : " + sqlSelectAllRecipe);
 else
  System.out.println("query failed");
};
 public DBConnection() throws SQLException {
 }

}

/**
 * java db connection
 * (description= (retry_count=20)(retry_delay=3)
 * (address=(protocol=tcps)
 * (port=1522)
 * (host=adb.uk-london-1.oraclecloud.com))
 * (connect_data=(service_name=gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com))
 * (security=(ssl_server_dn_match=yes)))
 *
 *
 *
 * oracleJdbcUrl = "jdbc:oracle:thin:@" +
 *       "(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)" +
 *       "(HOST=adb.uk-london-1.oraclecloud.com)(PORT=1522))" +
 *       "(CONNECT_DATA=(SERVICE_NAME=gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com)))";
 */
