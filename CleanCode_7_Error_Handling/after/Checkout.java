void main() {
    Restaurant pizzeria = new Restaurant("Bella Napoli", true, List.of("Margherita"));
    try {
        placeOrder(pizzeria, "Tiramisu", 23.0, 30.0);
        IO.println("Order placed");
    } catch (OrderRefused e) {
        IO.println("Refused: " + e.getMessage());
    }
    IO.println("Promo codes: " + promoCodes("Sam").size());
}

record Restaurant(String name, boolean open, List<String> menu) {}

class OrderRefused extends RuntimeException {
    OrderRefused(String reason) {
        super(reason);
    }
}

void placeOrder(Restaurant restaurant, String dish, double total, double balance) {
    requireOpen(restaurant);
    requireOnMenu(restaurant, dish);
    charge(total, balance);
}

void requireOpen(Restaurant restaurant) {
    if (!restaurant.open())
        throw new OrderRefused(restaurant.name() + " is closed");
}

void requireOnMenu(Restaurant restaurant, String dish) {
    if (!restaurant.menu().contains(dish))
        throw new OrderRefused(dish + " is sold out at " + restaurant.name());
}

void charge(double total, double balance) {
    if (balance < total)
        throw new OrderRefused("Payment of " + total + " refused");
    IO.println("Charged " + total);
}

List<String> promoCodes(String customer) {
    if (customer.equals("Lina")) return List.of("WELCOME10");
    return List.of();
}
