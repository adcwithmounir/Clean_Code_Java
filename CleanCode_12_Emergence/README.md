# Clean Code in Java #12: Emergence

Video: https://youtu.be/RHbt2FcDXbI

Kent Beck's four rules of simple design, applied to CleanPlate's delivery fee: runs all the tests, no duplication,
expresses intent, minimal classes and methods.

- `before/DeliveryFee.java`: `standardFee` and `expressFee` are the same method written twice, line for line, with
  magic numbers everywhere (2.50, 0.80, 30.00, 1.99…). The only real difference is `+ 3.00` for express.
- `DeliveryFeeTest.java` (same in both folders): five JUnit 5 tests, run before touching anything (rule 1).
- `after/DeliveryFee.java`: every number has a name (`BASE_FEE`, `PRICE_PER_KM`, `EXPRESS_SURCHARGE`,
  `HALF_PRICE_FROM`, `MINIMUM_FEE`); `distanceFee` and `finalFee` are written once and shared by both prices;
  `expressFee` only says what's different. The public methods don't change, so the tests stay as they are and still
  pass. No fee interface, no class per speed, no factory (rule 4).

JUnit 5 console launcher (`junit-platform-console-standalone-1.11.4.jar`, from Maven Central) in `lib/` at the root:

```bash
cd before
javac -cp ../../lib/junit-platform-console-standalone-1.11.4.jar -d out *.java
java -jar ../../lib/junit-platform-console-standalone-1.11.4.jar execute -cp out -c DeliveryFeeTest   # 5 tests successful

cd ../after
javac -cp ../../lib/junit-platform-console-standalone-1.11.4.jar -d out *.java
java -jar ../../lib/junit-platform-console-standalone-1.11.4.jar execute -cp out -c DeliveryFeeTest   # 5 tests successful
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 12.
All explanations, examples and code are original.
