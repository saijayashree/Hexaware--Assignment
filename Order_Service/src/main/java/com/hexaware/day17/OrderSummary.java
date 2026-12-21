package com.hexaware.day17;

import java.sql.Timestamp;

public record OrderSummary(
        int orderId,
        String productName,
        int quantity,
        String status,
        Timestamp createdAt) {
}
