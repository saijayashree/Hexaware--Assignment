package com.hexaware.day17;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SqlInjectionDemo {

    // Intentionally unsafe: demonstrates why concatenating input is dangerous.
    public void unsafeSearch(String userInput) throws SQLException {
        String sql = "SELECT * FROM orders WHERE status = '" + userInput + "'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Unsafe query results:");
            while (rs.next()) {
                System.out.println("Order ID: " + rs.getInt("order_id"));
            }
        }
    }

    // Safe: input is passed as a value, not as SQL code.
    public void safeSearch(String userInput) throws SQLException {
        String sql = "SELECT * FROM orders WHERE status = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, userInput);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("PreparedStatement results:");
                while (rs.next()) {
                    System.out.println("Order ID: " + rs.getInt("order_id"));
                }
            }
        }
    }

    public void runDemo() throws SQLException {
        String testInput = "' OR '1'='1";

        System.out.println("\n--- SQL Injection demonstration ---");
        System.out.println("Test input: " + testInput);

        unsafeSearch(testInput);
        safeSearch(testInput);
    }
}
