void main() {
    Address address = new Address("12 Rue Verte", "Lyon");
    Order order = new Order(new Customer("Lina", address));
    order.add(new CartItem("Margherita", 9.50, 2));
    order.add(new CartItem("Tiramisu", 4.00, 1));
    IO.println("Total: " + order.total());
    IO.println(order.deliveryNote());
}

record Address(String street, String city) {}
record CartItem(String name, double price, int quantity) {}
record Customer(String name, Address address) {}

class Order {
    private final Customer customer;
    private final List<CartItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void add(CartItem item) {
        items.add(item);
    }

    double total() {
        double food = items.stream().mapToDouble(item -> item.price() * item.quantity()).sum();
        return food + deliveryFee();
    }

    private double deliveryFee() {
        return customer.address().city().equals("Lyon") ? 2.5 : 4.0;
    }

    String deliveryNote() {
        Address to = customer.address();
        return "Deliver to " + customer.name() + " at " + to.street() + ", " + to.city();
    }
}
