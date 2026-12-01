// Receipt.java v3: Sam changed the fees on 12/03 (ticket CP-418)

record Item(String name, double price, int qty) {}

double m_total;

String receipt(List<Item> items, boolean express) {
    m_total = 0;
    for (Item i : items) {
        m_total += i.price() * i.qty();
    }
    // m_total = m_total * 0.95;
    double fee = 2.99;
    if (express) {
        fee = 5.99;
    }
    if (!(m_total < 25) && !express) {
        fee = 0;
    }
    return "Items: %.2f | Delivery: %.2f | Total: %.2f".formatted(m_total, fee, m_total + fee);
}

double oldFee(double total) {
    return total * 0.05;
}

void main() {
    List<Item> cart = List.of(new Item("Pad thai", 11.50, 2), new Item("Spring rolls", 4.20, 1));
    IO.println(receipt(cart, false));
    IO.println(receipt(cart, true));
    IO.println(receipt(List.of(new Item("Spring rolls", 4.20, 2)), false));
}
