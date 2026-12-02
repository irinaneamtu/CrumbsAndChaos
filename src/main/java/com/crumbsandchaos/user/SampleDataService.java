package com.crumbsandchaos.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import javax.sql.DataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gives a user their own copy of the sample data (stores, ingredients, recipes, family,
 * calendar and shopping lists): the same set the demo user starts with.
 * The data lives in {@code sample-data/sample-data.sql}, which uses the MySQL session
 * variable {@code @uid} as the owner of every row.
 */
@Service
public class SampleDataService {

    static final Resource SCRIPT = new ClassPathResource("sample-data/sample-data.sql");

    private final DataSource dataSource;

    public SampleDataService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Inserts the sample data for the given user. Must run inside the transaction that
     * created the user, so the account and its data are saved together or not at all.
     */
    @Transactional(propagation = Propagation.MANDATORY)
    public void seedFor(long userId) {
        // The connection bound to the current transaction, so @uid and the inserts share it.
        Connection connection = DataSourceUtils.getConnection(dataSource);
        try {
            try (PreparedStatement setUid = connection.prepareStatement("SET @uid = ?")) {
                setUid.setLong(1, userId);
                setUid.execute();
            }
            ScriptUtils.executeSqlScript(connection, SCRIPT);
            try (Statement clearUid = connection.createStatement()) {
                clearUid.execute("SET @uid = NULL");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not add sample data for user " + userId, e);
        } finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }
    }
}
