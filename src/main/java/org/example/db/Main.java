package org.example.db;

import java.sql.*;

import oracle.jdbc.OracleDriver;
import oracle.ucp.jdbc.PoolDataSource;
import oracle.ucp.jdbc.PoolDataSourceFactory;

import static org.example.db.ConnectionManager.*;

public class Main {

    public static void main(String[] args) throws SQLException {

        ConnectionManager.setPds();
        ConnectionManager.doSQL();

    }
}
