public class DeliveryFee {

    public double standardFee(double distanceKm, double orderTotal) {
        double fee = 2.50 + distanceKm * 0.80;
        if (orderTotal >= 30.00) {
            fee = fee / 2;
        }
        if (fee < 1.99) {
            fee = 1.99;
        }
        return Math.round(fee * 100) / 100.0;
    }

    public double expressFee(double distanceKm, double orderTotal) {
        double fee = 2.50 + distanceKm * 0.80 + 3.00;
        if (orderTotal >= 30.00) {
            fee = fee / 2;
        }
        if (fee < 1.99) {
            fee = 1.99;
        }
        return Math.round(fee * 100) / 100.0;
    }
}
