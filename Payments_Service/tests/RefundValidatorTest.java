
public class RefundValidatorTest {

    public static void main(String[] args) {

        RefundValidator validator = new RefundValidator();

        System.out.println(
            "Valid refund: " +
            validator.isValidRefund(500, 1000)
        );

        System.out.println(
            "Invalid refund: " +
            validator.isValidRefund(1500, 1000)
        );

        System.out.println(
            "Zero refund: " +
            validator.isValidRefund(0, 1000)
        );
    }
}
