
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Custom checked exception
class InvalidAmountException extends Exception {

    InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }

    InvalidAmountException(String message) {
        super(message);
    }
}

public class task1 {

    static int validCount = 0;
    static int failedCount = 0;

    // Generate CSV file with 200 records
    static void generateCSV() throws IOException {

        List<String> records = new ArrayList<>();

        records.add("PaymentID,PaymentMode,Amount");

        for (int i = 1; i <= 200; i++) {

            String id = String.format("P%03d", i);
            String mode = (i % 2 == 0) ? "UPI" : "Card";

            String amount;

            if (i == 25) {
                amount = "abc";
            } else if (i == 50) {
                amount = "-500";
            } else {
                amount = String.valueOf(1000 + i);
            }

            records.add(id + "," + mode + "," + amount);
        }

        Files.write(Path.of("payments.csv"), records);
    }

    // Process each payment
    static void processPayment(String record)
            throws InvalidAmountException {

        String[] data = record.split(",");

        String paymentId = data[0];
        String paymentMode = data[1];

        double amount;

        try {
            amount = Double.parseDouble(data[2]);

        } catch (NumberFormatException e) {

            throw new InvalidAmountException(
                "Invalid numeric amount for " + paymentId, e
            );
        }

        if (amount < 0) {
            throw new InvalidAmountException(
                "Negative amount for " + paymentId
            );
        }

        validCount++;

        System.out.println(
            "Valid Payment: " + paymentId
            + " | " + paymentMode
            + " | " + amount
        );
    }

    public static void main(String[] args) {

        try {
            generateCSV();

            System.out.println("CSV file created with 200 records.\n");

            List<String> records =
                Files.readAllLines(Path.of("payments.csv"));

            for (int i = 1; i < records.size(); i++) {

                try {
                    processPayment(records.get(i));

                } catch (InvalidAmountException e) {

                    failedCount++;

                    System.out.println(
                        "Payment Error: " + e.getMessage()
                    );

                    if (e.getCause() != null) {
                        System.out.println(
                            "Original Cause: "
                            + e.getCause().getClass().getSimpleName()
                        );
                    }
                }
            }

            System.out.println("\n--- Payment Summary ---");
            System.out.println("Total Records: " + (records.size() - 1));
            System.out.println("Successful Payments: " + validCount);
            System.out.println("Failed Payments: " + failedCount);

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}
