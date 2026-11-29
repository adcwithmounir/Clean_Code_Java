import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PricingServiceTest {

    @Test
    void test1() throws Exception {
        PricingService ps = new PricingService();
        double f = ps.deliveryFee(25.0, 4.0);
        assertTrue(f == 4.0);
        f = ps.deliveryFee(30.0, 4.0);
        assertTrue(f == 0.0);
        double t = ps.applyPromo(40.0, "WELCOME10");
        assertTrue(t == 36.0);
        t = ps.applyPromo(3.0, "FIVEOFF");
        assertTrue(t == 0.0);
        try {
            ps.applyPromo(40.0, "XYZ");
            fail();
        } catch (IllegalArgumentException e) {
        }
    }
}
