record Item(String name, double price, int qty) {
    double subtotal() {
        return price * qty;
    }
}

enum Delivery {
    STANDARD(2.99), EXPRESS(5.99);

    final double fee;

    Delivery(double fee) {
        this.fee = fee;
    }
}

static final double FREE_DELIVERY_FROM = 25.00;

String receipt(List<Item> items, Delivery delivery) {
    double itemsTotal = itemsTotal(items);
    double fee = freeDelivery(itemsTotal, delivery) ? 0 : delivery.fee;
    return "Items: %.2f | Delivery: %.2f | Total: %.2f".formatted(itemsTotal, fee, itemsTotal + fee);
}

double itemsTotal(List<Item> items) {
    double total = 0;
    for (Item i : items) {
        total += i.subtotal();
    }
    return total;
}

boolean freeDelivery(double itemsTotal, Delivery delivery) {
    return delivery == Delivery.STANDARD && itemsTotal >= FREE_DELIVERY_FROM;
}

void main() {
    List<Item> cart = List.of(new Item("Pad thai", 11.50, 2), new Item("Spring rolls", 4.20, 1));
    IO.println(receipt(cart, Delivery.STANDARD));
    IO.println(receipt(cart, Delivery.EXPRESS));
    IO.println(receipt(List.of(new Item("Spring rolls", 4.20, 2)), Delivery.STANDARD));
}
