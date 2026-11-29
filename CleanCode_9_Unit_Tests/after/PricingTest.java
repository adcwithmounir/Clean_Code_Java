import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PricingTest {

    PricingService pricing = new PricingService();

    @Test
    void feeIsBasePlusFiftyCentsPerKm() {
        assertEquals(4.0, pricing.deliveryFee(25.0, 4.0));
    }

    @Test
    void deliveryIsFreeFromThirtyEuros() {
        assertEquals(0.0, pricing.deliveryFee(30.0, 4.0));
    }

    @Test
    void welcomeCodeTakesTenPercentOff() {
        assertEquals(36.0, totalWithCode(40.0, "WELCOME10"));
    }

    @Test
    void fiveOffNeverGoesBelowZero() {
        assertEquals(0.0, totalWithCode(3.0, "FIVEOFF"));
    }

    @Test
    void unknownCodeIsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> totalWithCode(40.0, "XYZ"));
    }

    private double totalWithCode(double subtotal, String code) {
        return pricing.applyPromo(subtotal, code);
    }
}
