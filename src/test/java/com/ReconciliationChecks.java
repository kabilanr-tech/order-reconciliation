package com;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ReconciliationChecks {

    public static final String ORPHAN_CUSTOMER =
            "SELECT o.order_id FROM orders o "
          + "LEFT JOIN customers c ON c.customer_id = o.customer_id "
          + "WHERE c.customer_id IS NULL "
          + "ORDER BY o.order_id";

    public static final String DUPLICATE_PAYMENT =
            "SELECT payment_ref FROM orders "
          + "WHERE payment_ref IS NOT NULL "
          + "GROUP BY payment_ref "
          + "HAVING COUNT(*) > 1 "
          + "ORDER BY payment_ref";

    public static final String INCORRECT_TOTAL =
            "SELECT o.order_id FROM orders o "
          + "LEFT JOIN (SELECT order_id, SUM(quantity * unit_price_cents) AS expected "
          + "           FROM order_items GROUP BY order_id) i "
          + "ON i.order_id = o.order_id "
          + "WHERE o.total_cents <> COALESCE(i.expected, 0) "
          + "ORDER BY o.order_id";

    public static final String INVALID_STATUS =
            "SELECT order_id FROM orders "
          + "WHERE status IS NULL OR status NOT IN ('PAID', 'PENDING', 'CANCELLED') "
          + "ORDER BY order_id";

    public static List<String> run(Connection con, String sql) throws SQLException {
        List<String> results = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            results.add(rs.getString(1));
        }
        rs.close();
        st.close();
        return results;
    }
}