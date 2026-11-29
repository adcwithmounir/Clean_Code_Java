void main() {
    Order order = new Order();
    order.setCustomer(new Customer("Lina", new Address("12 Rue Verte", "Lyon")));
    order.getItems().add(new CartItem("Margherita", 9.50, 2));
    order.getItems().add(new CartItem("Tiramisu", 4.00, 1));
    IO.println("Total: " + OrderDesk.total(order));
    IO.println("Deliver to " + order.getCustomer().name() + " at " + order.getCustomer().address().street() + ", " + order.getCustomer().address().city());
}

record Address(String street, String city) {}
record CartItem(String name, double price, int quantity) {}
record Customer(String name, Address address) {}

class Order {
    private Customer customer;
    private List<CartItem> items = new ArrayList<>();
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public double deliveryFee() {
        return customer.address().city().equals("Lyon") ? 2.5 : 4.0;
    }
}

class OrderDesk {
    static double total(Order order) {
        double sum = 0;
        for (CartItem item : order.getItems()) sum += item.price() * item.quantity();
        return sum + order.deliveryFee();
    }
}
