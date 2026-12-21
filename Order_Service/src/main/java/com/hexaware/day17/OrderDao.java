package com.hexaware.day17;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    // CREATE
    public void create(int productId, int quantity, String status) throws SQLException {
        String sql = "INSERT INTO orders(product_id, quantity, status) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setInt(2, quantity);
            ps.setString(3, status);
            ps.executeUpdate();
        }
    }

    // READ ONE
    public Order findById(int orderId) throws SQLException {
        String sql = "SELECT order_id, product_id, quantity, status FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Order(
                            rs.getInt("order_id"),
                            rs.getInt("product_id"),
                            rs.getInt("quantity"),
                            rs.getString("status"));
                }
            }
        }
        return null;
    }

    // UPDATE
    public void updateStatus(int orderId, String status) throws SQLException {
        String sql = "UPDATE orders SET status = ? WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        }
    }

    // DELETE
    public void delete(int orderId) throws SQLException {
        String sql = "DELETE FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.executeUpdate();
        }
    }

    // READ ALL
    public List<Order> list() throws SQLException {
        String sql = "SELECT order_id, product_id, quantity, status FROM orders";
        List<Order> orders = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                orders.add(new Order(
                        rs.getInt("order_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity"),
                        rs.getString("status")));
            }
        }
        return orders;
    }
}
