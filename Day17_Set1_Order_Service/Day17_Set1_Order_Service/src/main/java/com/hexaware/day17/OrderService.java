package com.hexaware.day17;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class OrderService {

    public void placeOrder(int productId, int quantity) throws SQLException {
        String sql = "{CALL sp_place_order(?, ?, ?, ?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, productId);       // IN parameter
            cs.setInt(2, quantity);        // IN parameter
            cs.registerOutParameter(3, Types.INTEGER);
            cs.registerOutParameter(4, Types.VARCHAR);

            cs.execute();

            int orderId = cs.getInt(3);    // OUT parameter
            String status = cs.getString(4);

            System.out.println("Procedure status: " + status);
            if ("SUCCESS".equals(status)) {
                System.out.println("New order ID: " + orderId);
            } else {
                System.out.println("Order was not placed. No stock was deducted.");
            }
        }
    }
}
