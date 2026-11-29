public class PricingService {

    static final double BASE_FEE = 2.0;
    static final double PER_KM = 0.5;
    static final double FREE_FROM = 30.0;

    public double deliveryFee(double subtotal, double km) {
        if (subtotal >= FREE_FROM) return 0.0;
        return BASE_FEE + PER_KM * km;
    }

    public double applyPromo(double subtotal, String code) {
        return switch (code) {
            case "WELCOME10" -> subtotal * 0.9;
            case "FIVEOFF" -> Math.max(0, subtotal - 5);
            default -> throw new IllegalArgumentException("Unknown code: " + code);
        };
    }
}
