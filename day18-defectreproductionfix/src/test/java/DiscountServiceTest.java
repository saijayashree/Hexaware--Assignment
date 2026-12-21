import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class DiscountServiceTest {
    private static Path sharedWorkspace;
    private DiscountService service;

    @BeforeAll
    static void beforeAll() throws Exception {
        sharedWorkspace = Files.createTempDirectory("discount-tests");
        System.out.println("Shared test resource initialized");
    }

    @AfterAll
    static void afterAll() throws Exception {
        Files.deleteIfExists(sharedWorkspace);
        System.out.println("Shared test resource released");
    }

    @BeforeEach
    void setUp() {
        service = new DiscountService();
    }

    @Test
    @Tag("regression")
    @DisplayName("Coupon and loyalty discounts are applied only once")
    void combinedDiscountAppliedOnce() {
        BigDecimal actual = service.calculateFinalPrice(
                new BigDecimal("1000"), new BigDecimal("10"), new BigDecimal("5"));
        assertEquals(new BigDecimal("850.00"), actual);
    }

    @Test
    @Tag("smoke")
    @DisplayName("No discount keeps the original price")
    void noDiscount() {
        assertEquals(new BigDecimal("500.00"),
                service.calculateFinalPrice(new BigDecimal("500"), BigDecimal.ZERO, BigDecimal.ZERO));
    }

    @ParameterizedTest
    @CsvSource({
        "1000,10,5,850.00",
        "200,10,0,180.00",
        "200,0,5,190.00",
        "100,20,10,70.00",
        "100,25,20,70.00",
        "80,10,10,64.00"
    })
    void discountCombinations(String amount, String coupon, String loyalty, String expected) {
        BigDecimal actual = service.calculateFinalPrice(new BigDecimal(amount),
                new BigDecimal(coupon), new BigDecimal(loyalty));
        assertEquals(new BigDecimal(expected), actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100"})
    void rejectsInvalidAmounts(String amount) {
        assertThrows(IllegalArgumentException.class, () ->
                service.calculateFinalPrice(new BigDecimal(amount), BigDecimal.TEN, new BigDecimal("5")));
    }

    @Test
    void capsCombinedDiscountAtThirtyPercent() {
        assertEquals(new BigDecimal("700.00"), service.calculateFinalPrice(
                new BigDecimal("1000"), new BigDecimal("25"), new BigDecimal("20")));
    }

    @Test
    void acceptsExactThirtyPercentCap() {
        assertEquals(new BigDecimal("700.00"), service.calculateFinalPrice(
                new BigDecimal("1000"), new BigDecimal("20"), new BigDecimal("10")));
    }

    @Test
    void rejectsCouponAboveOneHundred() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateFinalPrice(
                new BigDecimal("100"), new BigDecimal("101"), BigDecimal.ZERO));
    }

    @Test
    void rejectsNegativeLoyalty() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateFinalPrice(
                new BigDecimal("100"), BigDecimal.ZERO, new BigDecimal("-1")));
    }

    @Test
    void rejectsNullInputs() {
        assertThrows(IllegalArgumentException.class, () ->
                service.calculateFinalPrice(null, BigDecimal.ZERO, BigDecimal.ZERO));
    }

    @Test
    void groupsRelatedAssertions() {
        BigDecimal price = service.calculateFinalPrice(
                new BigDecimal("1000"), new BigDecimal("10"), new BigDecimal("5"));
        assertAll(
                () -> assertEquals(new BigDecimal("850.00"), price),
                () -> assertEquals(2, price.scale()),
                () -> assertEquals(0, price.compareTo(new BigDecimal("850")))
        );
    }
}
