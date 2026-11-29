void main() {
    Restaurant pizzeria = new Restaurant("Bella Napoli", true, List.of("Margherita"));
    int result = placeOrder(pizzeria, "Tiramisu", 23.0, 30.0);
    if (result == 0) IO.println("Order placed");
    else IO.println("Error " + result);
    List<String> promos = promoCodes("Sam");
    if (promos != null) IO.println("Promo codes: " + promos.size());
}

record Restaurant(String name, boolean open, List<String> menu) {}

int placeOrder(Restaurant restaurant, String dish, double total, double balance) {
    if (restaurant.open()) {
        if (restaurant.menu().contains(dish)) {
            if (balance >= total) {
                IO.println("Charged " + total);
                return 0;
            } else {
                return -3;
            }
        } else {
            return -2;
        }
    } else {
        return -1;
    }
}

List<String> promoCodes(String customer) {
    if (customer.equals("Lina")) return List.of("WELCOME10");
    return null;
}
