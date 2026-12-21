// OPTIONAL FILE: compile and run this only with JDK 21 or later.
// It uses the same DBConnection and stored procedure as the main project.

package com.hexaware.day17;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadDemo {

    private static void placeOneOrder(int taskNumber) throws Exception {
        String sql = "{CALL sp_place_order(?, ?, ?, ?)}";

        // A new connection is created for this task.
        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, 1);
            cs.setInt(2, 1);
            cs.registerOutParameter(3, Types.INTEGER);
            cs.registerOutParameter(4, Types.VARCHAR);
            cs.execute();

            System.out.println("Virtual task " + taskNumber
                    + ": " + cs.getString(4));
        }
    }

    public static void main(String[] args) throws Exception {
        try (ExecutorService executor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            List<Future<?>> tasks = new ArrayList<>();

            for (int i = 1; i <= 20; i++) {
                final int number = i;
                tasks.add(executor.submit(() -> {
                    placeOneOrder(number);
                    return null;
                }));
            }

            for (Future<?> task : tasks) {
                task.get();
            }
        }
    }
}
