
import java.util.function.Function;

public class task2 {
    public static void main(String[] args) {

        double originalFee = 50000;

        // Early-bird discount: 10%
        Function<Double, Double> earlyBird =
            fee -> fee - (fee * 0.10);

        // Sibling discount: Rs. 2000
        Function<Double, Double> sibling =
            fee -> fee - 2000;

        // Scholarship discount: 5%
        Function<Double, Double> scholarship =
            fee -> fee - (fee * 0.05);

        // Using andThen()
        Function<Double, Double> andThenDiscount =
            earlyBird.andThen(sibling).andThen(scholarship);

        double result1 = andThenDiscount.apply(originalFee);

        System.out.println("Using andThen():");
        System.out.println("Original Fee: " + originalFee);
        System.out.println("Final Fee: " + result1);

        // Using compose()
        Function<Double, Double> composeDiscount =
            scholarship.compose(sibling).compose(earlyBird);

        double result2 = composeDiscount.apply(originalFee);

        System.out.println("\nUsing compose():");
        System.out.println("Original Fee: " + originalFee);
        System.out.println("Final Fee: " + result2);
    }
}
