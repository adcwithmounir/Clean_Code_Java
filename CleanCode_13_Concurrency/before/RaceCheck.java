static final int ORDERS = 100_000;
static final List<String> COURIERS = List.of("Amira", "Ben", "Chloe", "Dev");

Callable<Integer> courier(OrderBoard board, String name) {
    return () -> {
        int accepted = 0;
        for (int i = 0; i < ORDERS; i++) {
            String orderId = "order-" + i;
            if (board.isFree(orderId)) {
                board.assign(orderId, name);
                accepted++;
            }
        }
        return accepted;
    };
}

void main() throws Exception {
    var board = new OrderBoard();
    var tasks = COURIERS.stream().map(name -> courier(board, name)).toList();
    try (var pool = Executors.newFixedThreadPool(COURIERS.size())) {
        int total = 0;
        for (var result : pool.invokeAll(tasks)) {
            total += result.get();
        }
        IO.println("Orders accepted twice: " + (total - ORDERS));
    }
}
