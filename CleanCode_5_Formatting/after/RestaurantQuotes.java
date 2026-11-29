void main() {
    Restaurant roma = new Restaurant("Pizza Roma", 11, 23);
    roma.add(new MenuItem("Margherita", 9.50, 12));
    roma.add(new MenuItem("Tiramisu", 4.00, 5));

    IO.println(roma.quote(List.of("Margherita", "Margherita", "Tiramisu"), 20));
    IO.println(roma.quote(List.of("Tiramisu"), 23));
}

class Restaurant {
    private static final int PACKING_MINUTES = 5;

    private String name;
    private int opensAt;
    private int closesAt;
    private List<MenuItem> menu = new ArrayList<>();

    Restaurant(String name, int opensAt, int closesAt) {
        this.name = name;
        this.opensAt = opensAt;
        this.closesAt = closesAt;
    }

    void add(MenuItem item) {
        menu.add(item);
    }

    String quote(List<String> dishes, int hour) {
        if (!isOpenAt(hour)) {
            return name + ": closed at " + hour + "h";
        }
        double total = 0;
        int minutes = 0;
        for (String dish : dishes) {
            MenuItem item = find(dish);
            total += item.price();
            minutes = Math.max(minutes, item.prepMinutes());
        }
        return "%s: %.2f euros, ready in %d min".formatted(name, total, minutes + PACKING_MINUTES);
    }

    private boolean isOpenAt(int hour) {
        return hour >= opensAt && hour < closesAt;
    }

    private MenuItem find(String dish) {
        for (MenuItem item : menu) {
            if (item.name().equals(dish)) {
                return item;
            }
        }
        throw new IllegalArgumentException(dish);
    }
}

record MenuItem(String name, double price, int prepMinutes) {}
