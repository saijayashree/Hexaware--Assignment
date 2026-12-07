
public class task4 {

    // Correct exception handling
    static double readAmount(String input) {

        try {
            return Double.parseDouble(input);

        } catch (NumberFormatException e) {

            System.out.println(
                "Invalid amount entered: " + input
            );

            // Preserve and pass the exception to the caller
            throw e;
        }
    }

    public static void main(String[] args) {

        // Valid amount
        try {
            double amount = readAmount("2500");
            System.out.println("Payment Amount: " + amount);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }

        System.out.println();

        // Invalid amount
        try {
            double amount = readAmount("abc");
            System.out.println("Payment Amount: " + amount);

        } catch (NumberFormatException e) {
            System.out.println(
                "Error handled: " + e.getClass().getSimpleName()
            );
        }
    }
}
