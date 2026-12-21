package com.hexaware.day17;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentOrderDemo {

    // Each task opens its own connection inside this method.
    private void placeOneOrder(int taskNumber) throws SQLException {
        String sql = "{CALL sp_place_order(?, ?, ?, ?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, 1); // product ID 1
            cs.setInt(2, 1); // one item
            cs.registerOutParameter(3, Types.INTEGER);
            cs.registerOutParameter(4, Types.VARCHAR);
            cs.execute();

            System.out.println("Task " + taskNumber
                    + ": " + cs.getString(4)
                    + ", order ID = " + cs.getInt(3));
        }
    }

    public void runWithPlatformThreads() throws Exception {
        System.out.println("\n--- 20 orders using ExecutorService ---");

        ExecutorService executor = Executors.newFixedThreadPool(5);
        List<Future<?>> results = new ArrayList<>();

        try {
            for (int i = 1; i <= 20; i++) {
                final int taskNumber = i;
                results.add(executor.submit(() -> {
                    placeOneOrder(taskNumber);
                    return null;
                }));
            }

            // get() waits for each task and reports task errors.
            for (Future<?> result : results) {
                result.get();
            }
        } finally {
            executor.shutdown();
        }
    }
}
