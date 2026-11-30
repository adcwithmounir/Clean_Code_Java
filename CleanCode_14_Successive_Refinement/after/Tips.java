public class Tips {

    public double tip(String choice, double total) {
        return round(parse(choice).on(total));
    }

    static Tip parse(String choice) {
        if (choice.endsWith("%")) {
            return new PercentTip(Double.parseDouble(choice.replace("%", "")));
        }
        if (choice.equals("round")) {
            return new RoundUpTip();
        }
        if (choice.equals("none")) {
            return new NoTip();
        }
        return new FixedTip(Double.parseDouble(choice));
    }

    private double round(double amount) {
        return Math.round(amount * 100) / 100.0;
    }
}

interface Tip {
    double on(double total);
}

record PercentTip(double percent) implements Tip {
    public double on(double total) {
        return total * percent / 100;
    }
}

record FixedTip(double amount) implements Tip {
    public double on(double total) {
        return amount;
    }
}

record RoundUpTip() implements Tip {
    public double on(double total) {
        return Math.ceil(total) - total;
    }
}

record NoTip() implements Tip {
    public double on(double total) {
        return 0;
    }
}
