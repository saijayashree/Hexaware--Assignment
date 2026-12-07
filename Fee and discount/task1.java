
@FunctionalInterface
interface DiscountRule {

    double applyDiscount(double fee);

    default void displayMessage(String discountName) {
        System.out.println(discountName + " discount applied.");
    }
}

public class task1 {
    public static void main(String[] args) {

        double originalFee = 50000;

        // Early-bird discount: 10%
        DiscountRule earlyBird =
            fee -> fee - (fee * 0.10);

        // Sibling discount: 5%
        DiscountRule sibling =
            fee -> fee - (fee * 0.05);

        // Scholarship discount: 20%
        DiscountRule scholarship =
            fee -> fee - (fee * 0.20);

        System.out.println("Original Fee: " + originalFee);

        System.out.println("\nEarly Bird:");
        System.out.println("Final Fee: " +
            earlyBird.applyDiscount(originalFee));
        earlyBird.displayMessage("Early Bird");

        System.out.println("\nSibling:");
        System.out.println("Final Fee: " +
            sibling.applyDiscount(originalFee));
        sibling.displayMessage("Sibling");

        System.out.println("\nScholarship:");
        System.out.println("Final Fee: " +
            scholarship.applyDiscount(originalFee));
        scholarship.displayMessage("Scholarship");
    }
}
