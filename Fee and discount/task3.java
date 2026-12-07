
import java.util.Optional;
import java.util.function.Function;

class FeeCalculator {

    double calculateFee(double fee, double discount) {
        return fee - (fee * discount / 100);
    }
}

public class task3 {
    public static void main(String[] args) {

        double originalFee = 50000;

        // Procedural approach
        FeeCalculator calculator = new FeeCalculator();

        double oldResult = calculator.calculateFee(originalFee, 10);

        System.out.println("Before Refactoring:");
        System.out.println("Final Fee: " + oldResult);

        // Refactored using Lambda
        Function<Double, Double> discountRule =
            fee -> fee - (fee * 10 / 100);

        double newResult = discountRule.apply(originalFee);

        System.out.println("\nAfter Refactoring:");
        System.out.println("Final Fee: " + newResult);

        // Method Reference
        Function<Double, String> formatter =
            String::valueOf;

        System.out.println("Formatted Fee: "
                + formatter.apply(newResult));

        // Optional to handle possible null value
        Optional<Double> optionalFee =
            Optional.ofNullable(newResult);

        System.out.println("Optional Fee: "
                + optionalFee.orElse(0.0));
    }
}
