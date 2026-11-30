import java.util.List;

public class OrderPricing {
    private static final double FREE_DELIVERY_FROM = 30.0;

    private final List<CartItem> items;
    private final double distanceKm;

    public OrderPricing(List<CartItem> items, double distanceKm) {
        this.items = items;
        this.distanceKm = distanceKm;
    }

    public double total() {
        return subtotal() + deliveryFee();
    }

    private double subtotal() {
        return items.stream().mapToDouble(item -> item.price() * item.quantity()).sum();
    }

    private double deliveryFee() {
        return subtotal() >= FREE_DELIVERY_FROM ? 0 : 2.0 + 0.5 * distanceKm;
    }
}
