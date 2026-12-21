 class PaymentService {

    public void processPayment(double amount) {

        if (amount > 0) {
            System.out.println("Payment successful: " + amount);
        } else {
            System.out.println("Invalid payment amount");
        }
    }
}
