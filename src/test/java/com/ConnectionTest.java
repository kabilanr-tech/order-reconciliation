package com;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ConnectionTest {

    @Test
    void canConnectToSqlite() throws Exception {
        Connection con = DriverManager.getConnection("jdbc:sqlite::memory:");
        assertNotNull(con);
        con.close();
    }
}