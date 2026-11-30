public class SmsSender implements NotificationSender {
    public void send(String to, String message) {
        System.out.println("SMS to " + to + ": " + message);
    }
}
