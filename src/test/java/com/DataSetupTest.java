package com;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataSetupTest {

    @Test
    void databaseHasExpectedRows() throws Exception {
        Connection con = TestDatabase.create(false);

        assertEquals(2, countRows(con, "customers"));
        assertEquals(6, countRows(con, "orders"));
        assertEquals(6, countRows(con, "order_items"));

        con.close();
    }

    private int countRows(Connection con, String table) throws SQLException {
        ResultSet rs = con.createStatement().executeQuery("SELECT COUNT(*) FROM " + table);
        rs.next();
        int count = rs.getInt(1);
        rs.close();
        return count;
    }
}