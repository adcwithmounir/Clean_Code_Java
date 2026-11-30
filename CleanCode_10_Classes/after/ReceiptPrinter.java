import java.util.List;

public class ReceiptPrinter {
    private static final int WIDTH = 32;

    public String print(String restaurant, List<CartItem> items, double total) {
        StringBuilder text = new StringBuilder(restaurant + "\n" + "-".repeat(WIDTH) + "\n");
        for (CartItem item : items) {
            text.append(item.quantity() + " x " + item.name() + "\n");
        }
        return text + "Total: %.2f".formatted(total);
    }
}
