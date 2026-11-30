public class OrderNotifier {
    private final NotificationSender sender;

    public OrderNotifier(NotificationSender sender) {
        this.sender = sender;
    }

    public void onTheWay(String phone, String restaurant) {
        sender.send(phone, "order from " + restaurant + " on its way");
    }
}
