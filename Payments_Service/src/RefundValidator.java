 class RefundValidator {

    public boolean isValidRefund(double amount, double balance) {

        if (amount > 0 && amount <= balance) {
            return true;
        }

        return false;
    }
}
