
import java.util.Scanner;

class PaymentException extends Exception {

    PaymentException(String message) {
        super(message);
    }
}

class ValidationException extends PaymentException {

    ValidationException(String message) {
        super(message);
    }
}

class ReconciliationException extends PaymentException {

    ReconciliationException(String message) {
        super(message);
    }
}

public class task3 {

    static void validatePayment(double amount)
            throws PaymentException {

        if (amount <= 0) {
            throw new ValidationException(
                "Payment amount must be greater than zero."
            );
        }

        System.out.println("Payment validation successful.");
    }

    static void reconcilePayment(boolean matched)
            throws PaymentException {

        if (!matched) {
            throw new ReconciliationException(
                "Payment reconciliation failed."
            );
        }

        System.out.println("Payment reconciliation successful.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();

        try {
            validatePayment(amount);
            reconcilePayment(false);

        } catch (ValidationException e) {

            System.out.println(
                "Validation Error: " + e.getMessage()
            );

        } catch (ReconciliationException e) {

            System.out.println(
                "Reconciliation Error: " + e.getMessage()
            );

        } catch (PaymentException e) {

            System.out.println(
                "Payment Error: " + e.getMessage()
            );
        }

        sc.close();
    }
}
