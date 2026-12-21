import java.math.BigDecimal;
import java.math.RoundingMode;

public class DiscountService {
    private static final BigDecimal MAX_DISCOUNT = new BigDecimal("30");

    public BigDecimal calculateFinalPrice(BigDecimal amount, BigDecimal coupon, BigDecimal loyalty) {
        validate(amount, coupon, loyalty);
        BigDecimal percent = coupon.add(loyalty).min(MAX_DISCOUNT);
        BigDecimal discount = amount.multiply(percent).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
        return amount.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }

    private void validate(BigDecimal amount, BigDecimal coupon, BigDecimal loyalty) {
        if (amount == null || coupon == null || loyalty == null) {
            throw new IllegalArgumentException("Inputs cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Order amount must be greater than zero");
        }
        if (coupon.compareTo(BigDecimal.ZERO) < 0 || coupon.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Coupon percentage must be between 0 and 100");
        }
        if (loyalty.compareTo(BigDecimal.ZERO) < 0 || loyalty.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Loyalty percentage must be between 0 and 100");
        }
    }
}
