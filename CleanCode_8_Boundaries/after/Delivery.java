void main() {
    DistanceService distances = new GeoKitDistances(new GeoKit());
    Route route = distances.route("Bella Napoli", "12 Green Street");
    IO.println("Fee: " + deliveryFee(route));
    IO.println("ETA: " + route.minutes() + " min");
    DistanceService fake = (from, to) -> new Route(1.0, 5);
    IO.println("Test fee: " + deliveryFee(fake.route("A", "B")));
}

record Route(double km, long minutes) {}

interface DistanceService {
    Route route(String from, String to);
}

class GeoKitDistances implements DistanceService {
    private final GeoKit geo;

    GeoKitDistances(GeoKit geo) {
        this.geo = geo;
    }

    public Route route(String from, String to) {
        Map<String, Object> raw = geo.route(from, to);
        double km = (Integer) raw.get("dist_m") / 1000.0;
        long minutes = Math.round((Integer) raw.get("time_s") / 60.0);
        return new Route(km, minutes);
    }
}

double deliveryFee(Route route) {
    return 2.0 + 0.5 * route.km();
}

// third-party library: not our code
class GeoKit {
    Map<String, Object> route(String from, String to) {
        Map<String, Object> result = new HashMap<>();
        result.put("dist_m", 4000);
        result.put("time_s", 840);
        return result;
    }
}
