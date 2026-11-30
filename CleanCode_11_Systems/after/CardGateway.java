public class CardGateway implements PaymentGateway {
    public void charge(double amount) {
        System.out.println("Card charged: %.2f".formatted(amount));
    }
}
