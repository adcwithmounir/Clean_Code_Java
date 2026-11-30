import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TipsTest {

    private final Tips tips = new Tips();

    @Test
    void percentTipIsAShareOfTheTotal() {
        assertEquals(2.34, tips.tip("10%", 23.40));
    }

    @Test
    void fixedTipIsTheAmountTyped() {
        assertEquals(3.00, tips.tip("3", 23.40));
    }

    @Test
    void roundUpTipCompletesTheEuro() {
        assertEquals(0.60, tips.tip("round", 23.40));
    }

    @Test
    void noTipMeansZero() {
        assertEquals(0.00, tips.tip("none", 23.40));
    }
}
