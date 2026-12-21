package com.hexaware.day17;

public class Main {

    public static void main(String[] args) {
        try {
            OrderDao dao = new OrderDao();

            System.out.println("--- Task 1: OrderDao CRUD ---");
            dao.create(1, 2, "NEW");
            System.out.println("All orders: " + dao.list());

            if (!dao.list().isEmpty()) {
                int id = dao.list().get(0).orderId();
                System.out.println("Find order: " + dao.findById(id));
                dao.updateStatus(id, "PROCESSING");
                System.out.println("After update: " + dao.findById(id));
                // Uncomment the next line to test delete:
                // dao.delete(id);
            }

            System.out.println("\n--- Task 2: Stored procedure ---");
            OrderService service = new OrderService();
            service.placeOrder(1, 1);       // successful order
            service.placeOrder(1, 100000);  // insufficient stock -> rollback

            System.out.println("\n--- Task 3: SQL injection ---");
            new SqlInjectionDemo().runDemo();

            System.out.println("\n--- Task 4: Read SQL view into records ---");
            System.out.println(new OrderSummaryDao().listSummary());

            System.out.println("\n--- Task 5: Concurrent orders ---");
            new ConcurrentOrderDemo().runWithPlatformThreads();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
