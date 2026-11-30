public class CheckoutService {
    private final PaymentGateway gateway;
    private final NotificationSender notifier;

    public CheckoutService(PaymentGateway gateway, NotificationSender notifier) {
        this.gateway = gateway;
        this.notifier = notifier;
    }

    public void checkout(String phone, double amount) {
        gateway.charge(amount);
        notifier.send(phone, "Payment of %.2f received".formatted(amount));
    }
}
