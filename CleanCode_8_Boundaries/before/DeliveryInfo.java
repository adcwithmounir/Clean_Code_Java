void main() {
    GeoKit geo = new GeoKit();
    Map<String, Object> route = geo.route("Bella Napoli", "12 Green Street");
    IO.println("Fee: " + deliveryFee(route));
    IO.println("ETA: " + etaMinutes(route) + " min");
}

double deliveryFee(Map<String, Object> route) {
    int meters = (Integer) route.get("dist_m");
    return 2.0 + 0.5 * meters / 1000;
}

long etaMinutes(Map<String, Object> route) {
    int seconds = (Integer) route.get("time_s");
    return Math.round(seconds / 60.0);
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
