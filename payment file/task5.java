
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Custom checked exception
class InvalidAmountException extends Exception {

    InvalidAmountException(String message) {
        super(message);
    }
}

// Payment record
record Payment(String paymentId, String paymentMode, double amount) {}

// Failure record
record PaymentFailure(String errorType) {}

public class task5 {

    public static void main(String[] args) {

        List<Payment> payments = new ArrayList<>();
        List<PaymentFailure> failures = new ArrayList<>();

        try {
            List<String> records =
                Files.readAllLines(Path.of("payments.csv"));

            // Read and validate payment records
            for (int i = 1; i < records.size(); i++) {

                String[] data = records.get(i).split(",");

                try {
                    double amount = Double.parseDouble(data[2]);

                    if (amount < 0) {
                        throw new InvalidAmountException(
                            "Negative payment amount"
                        );
                    }

                    payments.add(new Payment(
                        data[0], data[1], amount
                    ));

                } catch (NumberFormatException e) {

                    failures.add(new PaymentFailure(
                        "NumberFormatException"
                    ));

                } catch (InvalidAmountException e) {

                    failures.add(new PaymentFailure(
                        "InvalidAmountException"
                    ));
                }
            }

            // Count failures by error type using Streams
            Map<String, Long> failureSummary =
                failures.stream()
                    .collect(Collectors.groupingBy(
                        PaymentFailure::errorType,
                        Collectors.counting()
                    ));

            // Calculate total amount by payment mode
            Map<String, Double> paymentSummary =
                payments.stream()
                    .collect(Collectors.groupingBy(
                        Payment::paymentMode,
                        Collectors.summingDouble(Payment::amount)
                    ));

            // Display failure summary
            System.out.println("--- Failure Count by Error Type ---");

            failureSummary.forEach((error, count) ->
                System.out.println(error + ": " + count)
            );

            // Display payment totals
            System.out.println("\n--- Total Amount by Payment Mode ---");

            paymentSummary.forEach((mode, total) ->
                System.out.println(mode + ": " + total)
            );

            System.out.println("\n--- Overall Summary ---");
            System.out.println("Successful Payments: " + payments.size());
            System.out.println("Failed Payments: " + failures.size());

        } catch (java.io.IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }
    }
}
