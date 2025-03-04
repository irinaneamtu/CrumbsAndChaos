package org.example;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class UtilsForSQL {
    public static void setINParameterValues (List<Integer> IDs, PreparedStatement preparedStatement ) throws SQLException {
        for (int i = 0; i<IDs.size(); i++) {
            System.out.println(IDs.size());
            System.out.println(IDs.get(i));
            preparedStatement.setInt(i+1, IDs.get(i));
        }
    }
}
