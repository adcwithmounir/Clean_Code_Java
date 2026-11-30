public class CheckoutService {
    private CardGateway gateway;
    private SmsSender sms;

    public void checkout(String phone, double amount) {
        getGateway().charge(amount);
        getSms().send(phone, "Payment of %.2f received".formatted(amount));
    }

    private CardGateway getGateway() {
        if (gateway == null) gateway = new CardGateway();
        return gateway;
    }

    private SmsSender getSms() {
        if (sms == null) sms = new SmsSender();
        return sms;
    }

    public static void main(String[] args) {
        new CheckoutService().checkout("+33 6 12 34 56 78", 33.50);
    }
}
