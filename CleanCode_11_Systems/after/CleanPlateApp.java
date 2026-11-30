void main() {
    PaymentGateway gateway = new LoggingGateway(new CardGateway());
    NotificationSender sms = new SmsSender();
    CheckoutService checkout = new CheckoutService(gateway, sms);

    checkout.checkout("+33 6 12 34 56 78", 33.50);
}
