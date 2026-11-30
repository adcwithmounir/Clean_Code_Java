void main() {
    List<CartItem> items = List.of(new CartItem("Pizza", 12.0, 2), new CartItem("Tiramisu", 5.5, 1));
    OrderPricing pricing = new OrderPricing(items, 4);
    IO.println(new ReceiptPrinter().print("Bella Napoli", items, pricing.total()));

    NotificationSender sms = (to, message) -> IO.println("SMS to " + to + ": " + message);
    new OrderNotifier(sms).onTheWay("+33 6 12 34 56 78", "Bella Napoli");
}
