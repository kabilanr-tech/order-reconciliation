package com;
import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDatabase {

    public static Connection create(boolean clean) throws SQLException {
        Connection con = DriverManager.getConnection("jdbc:sqlite::memory:");
        Statement st = con.createStatement();

        st.execute("CREATE TABLE customers (customer_id INTEGER PRIMARY KEY)");
        st.execute("CREATE TABLE orders (order_id INTEGER PRIMARY KEY, customer_id INTEGER, "
                + "total_cents INTEGER, status TEXT, payment_ref TEXT)");
        st.execute("CREATE TABLE order_items (order_id INTEGER, quantity INTEGER, unit_price_cents INTEGER)");

        st.execute("INSERT INTO customers VALUES (1), (2)");

        insertOrder(con, 101, 1, 1000, "PAID", "pay-101");
        insertOrder(con, 102, clean ? 1 : 99, 2000, "PAID", "pay-102");
        insertOrder(con, 103, 1, 1500, "PAID", clean ? "pay-103" : "pay-dup");
        insertOrder(con, 104, 2, 1500, "PAID", clean ? "pay-104" : "pay-dup");
        insertOrder(con, 105, 2, clean ? 3000 : 2999, "PAID", "pay-105");
        insertOrder(con, 106, 2, 500, clean ? "PENDING" : "INVALID", "pay-106");

        st.execute("INSERT INTO order_items VALUES "
                + "(101, 1, 1000), (102, 1, 2000), (103, 1, 1500), "
                + "(104, 1, 1500), (105, 3, 1000), (106, 1, 500)");

        st.close();
        return con;
    }

    private static void insertOrder(Connection con, int orderId, int customerId,
                                    int totalCents, String status, String paymentRef) throws SQLException {
        PreparedStatement ps = con.prepareStatement("INSERT INTO orders VALUES (?, ?, ?, ?, ?)");
        ps.setInt(1, orderId);
        ps.setInt(2, customerId);
        ps.setInt(3, totalCents);
        ps.setString(4, status);
        ps.setString(5, paymentRef);
        ps.executeUpdate();
        ps.close();
    }
}