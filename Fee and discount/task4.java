
import java.util.function.Function;
import java.util.function.DoubleFunction;

class Fee {

    double amount;

    Fee(double amount) {
        this.amount = amount;
    }

    void display() {
        System.out.println("Fee Amount: " + amount);
    }
}

public class task4 {

    static double applyDiscount(double fee) {
        return fee - (fee * 0.10);
    }

    public static void main(String[] args) {

        // 1. Static Method Reference
        Function<Double, Double> discount =
            task4::applyDiscount;

        System.out.println("Static Method Reference:");
        System.out.println("Discounted Fee: "
                + discount.apply(50000.0));

        // 2. Bound Instance Method Reference
        Fee fee = new Fee(45000);

        System.out.println("\nBound Instance Method Reference:");
        Runnable displayFee = fee::display;
        displayFee.run();

        // 3. Unbound Instance Method Reference
        Function<String, String> convert =
            String::toUpperCase;

        System.out.println("\nUnbound Instance Method Reference:");
        System.out.println(convert.apply("school fee"));

        // 4. Constructor Method Reference
        DoubleFunction<Fee> constructorReference = Fee::new;

        Fee newFee = constructorReference.apply(30000);

        System.out.println("\nConstructor Method Reference:");
        newFee.display();
    }
}
