import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeliveryFeeTest {

    private final DeliveryFee fees = new DeliveryFee();

    @Test
    void standardFeeGrowsWithDistance() {
        assertEquals(5.70, fees.standardFee(4, 20.00));
    }

    @Test
    void bigOrdersPayHalfTheFee() {
        assertEquals(2.85, fees.standardFee(4, 35.00));
    }

    @Test
    void feeNeverGoesBelowTheMinimum() {
        assertEquals(1.99, fees.standardFee(0, 40.00));
    }

    @Test
    void expressAddsASurcharge() {
        assertEquals(8.70, fees.expressFee(4, 20.00));
    }

    @Test
    void bigExpressOrdersPayHalfToo() {
        assertEquals(4.35, fees.expressFee(4, 35.00));
    }
}
