public class LoggingGateway implements PaymentGateway {
    private final PaymentGateway inner;

    public LoggingGateway(PaymentGateway inner) {
        this.inner = inner;
    }

    public void charge(double amount) {
        System.out.println("[log] charging %.2f".formatted(amount));
        inner.charge(amount);
    }
}
