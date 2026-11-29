# Clean Code in Java #8: Boundaries

Video: https://youtu.be/6JkuNykX09E

- `before/DeliveryInfo.java`: how CleanPlate prices a delivery. It calls `GeoKit`, a third-party maps library (at the
  bottom of the file, not our code), whose `route` method returns a raw `Map<String, Object>` with a distance in meters
  under `"dist_m"` and a time in seconds under `"time_s"`. That `Map` is passed to `deliveryFee` and `etaMinutes`, which
  both know its keys, cast its values and convert its units. If GeoKit changes a key or a unit, every one of them breaks.
- `after/Delivery.java`: a clean boundary. Our code depends on `DistanceService`, the interface we wish we had, which
  returns our own `Route` record (kilometers, minutes). `GeoKitDistances` is the only class that knows GeoKit: it calls
  the library, reads the raw `Map` and translates it into a `Route` (an adapter). `deliveryFee` takes a `Route` and only
  does the math, and a one-line lambda fakes `DistanceService` to check the fee on its own.

Java 25 compact source files, run them directly:

```bash
cd before && java DeliveryInfo.java   # Fee: 4.0 / ETA: 14 min
cd ../after && java Delivery.java     # Fee: 4.0 / ETA: 14 min / Test fee: 2.5
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 8.
All explanations, examples and code are original.
