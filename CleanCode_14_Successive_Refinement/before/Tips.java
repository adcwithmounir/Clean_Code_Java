public class Tips {

    public double tip(String choice, double total) {
        if (choice.endsWith("%")) {
            double percent = Double.parseDouble(choice.replace("%", ""));
            return round(total * percent / 100);
        } else if (choice.equals("round")) {
            return round(Math.ceil(total) - total);
        } else {
            return round(Double.parseDouble(choice));
        }
    }

    private double round(double amount) {
        return Math.round(amount * 100) / 100.0;
    }
}
