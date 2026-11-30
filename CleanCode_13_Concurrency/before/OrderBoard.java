import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OrderBoard {
    private final Map<String, String> assignments = new ConcurrentHashMap<>();

    public boolean isFree(String orderId) {
        return !assignments.containsKey(orderId);
    }

    public void assign(String orderId, String courier) {
        assignments.put(orderId, courier);
    }

    public String courierOf(String orderId) {
        return assignments.get(orderId);
    }
}
