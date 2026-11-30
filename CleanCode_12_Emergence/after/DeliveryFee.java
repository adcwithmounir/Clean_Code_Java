public class DeliveryFee {

    private static final double BASE_FEE = 2.50;
    private static final double PRICE_PER_KM = 0.80;
    private static final double EXPRESS_SURCHARGE = 3.00;
    private static final double HALF_PRICE_FROM = 30.00;
    private static final double MINIMUM_FEE = 1.99;

    public double standardFee(double distanceKm, double orderTotal) {
        return finalFee(distanceFee(distanceKm), orderTotal);
    }

    public double expressFee(double distanceKm, double orderTotal) {
        return finalFee(distanceFee(distanceKm) + EXPRESS_SURCHARGE, orderTotal);
    }

    private double distanceFee(double distanceKm) {
        return BASE_FEE + distanceKm * PRICE_PER_KM;
    }

    private double finalFee(double fee, double orderTotal) {
        double discounted = orderTotal >= HALF_PRICE_FROM ? fee / 2 : fee;
        double atLeastMinimum = Math.max(discounted, MINIMUM_FEE);
        return Math.round(atLeastMinimum * 100) / 100.0;
    }
}
