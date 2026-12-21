package com.hexaware.day17;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderSummaryDao {

    public List<OrderSummary> listSummary() throws SQLException {
        String sql = "SELECT order_id, product_name, quantity, status, created_at "
                   + "FROM vw_order_summary";

        List<OrderSummary> summaries = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                OrderSummary summary = new OrderSummary(
                        rs.getInt("order_id"),
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at"));

                summaries.add(summary);
            }
        }
        return summaries;
    }
}
