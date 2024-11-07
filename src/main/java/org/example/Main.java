package org.example;

import java.sql.*;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {


    public static void main(String[] args) throws SQLException {
        String user="JAVAUSER";
        String password="vHvaYhKnRcyd6Bd";

        String   oracleJdbcUrl = "jdbc:oracle:thin:@" +
                "(DESCRIPTION=(ADDRESS=(PROTOCOL=TCPS)" +
                "(HOST=adb.uk-london-1.oraclecloud.com)(PORT=1522))" +
                "(CONNECT_DATA=(SERVICE_NAME=gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com)))";
        String   JdbcUrl = "jdbc:oracle:thin:@//adb.uk-london-1.oraclecloud.com:1522/gc23653da01dbbe_wc5thpiejdov5wxq_high.adb.oraclecloud.com";
String copiedURL ="(description= (retry_count=20)(retry_delay=3)(address=(protocol=tcps)(port=1522)(host=adb.uk-london-1.oraclecloud.com))(connect_data=(service_name=gc23653da01dbbe_wc5thpiejdov5wxq_medium.adb.oraclecloud.com))(security=(ssl_server_dn_match=yes)))";
        //java.security.Security.setProperty("networkaddress.cache.ttl" , "1");
      try(  Connection conn = DriverManager.getConnection(copiedURL, user, password);
            PreparedStatement ps = conn.prepareStatement("SELECT NAME from RECIPE;");
            ResultSet rs = ps.executeQuery())
      {while (rs.next())
      System.out.println(rs.getString(1));}


//TODO https://stackoverflow.com/questions/7634196/what-is-correct-jdbc-url-syntax-if-oracle-wallets-are-used
        

    }
//TODO https://github.com/albertattard/connect-to-autonomous-database-from-java-application


    //TODO https://docs.oracle.com/en/database/oracle/oracle-database/23/jajdb/
    //TODO https://www.oracle.com/database/technologies/appdev/jdbc-downloads.html


    }



