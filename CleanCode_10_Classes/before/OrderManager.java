import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private final List<CartItem> items = new ArrayList<>();
    private String restaurant;
    private double distanceKm;
    private String customerPhone;
    private int receiptWidth = 32;

    public void setRestaurant(String name) { restaurant = name; }
    public void setDistanceKm(double km) { distanceKm = km; }
    public void setCustomerPhone(String phone) { customerPhone = phone; }
    public void addItem(CartItem item) { items.add(item); }

    public double total() {
        double subtotal = 0;
        for (CartItem item : items) subtotal += item.price() * item.quantity();
        double fee = subtotal >= 30 ? 0 : 2.0 + 0.5 * distanceKm;
        return subtotal + fee;
    }

    public String receipt() {
        String text = restaurant + "\n" + "-".repeat(receiptWidth) + "\n";
        for (CartItem item : items) text += item.quantity() + " x " + item.name() + "\n";
        return text + "Total: %.2f".formatted(total());
    }

    public void notifyCustomer() {
        System.out.println("SMS to " + customerPhone + ": order from " + restaurant + " on its way");
    }

    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        manager.setRestaurant("Bella Napoli");
        manager.setDistanceKm(4);
        manager.setCustomerPhone("+33 6 12 34 56 78");
        manager.addItem(new CartItem("Pizza", 12.0, 2));
        manager.addItem(new CartItem("Tiramisu", 5.5, 1));
        System.out.println(manager.receipt());
        manager.notifyCustomer();
    }
}
