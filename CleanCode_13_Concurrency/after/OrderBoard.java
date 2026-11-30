import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OrderBoard {
    private final Map<String, String> assignments = new ConcurrentHashMap<>();

    public boolean accept(String orderId, String courier) {
        return assignments.putIfAbsent(orderId, courier) == null;
    }

    public String courierOf(String orderId) {
        return assignments.get(orderId);
    }
}
