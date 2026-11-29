# Clean Code in Java #9: Unit Tests

Video: https://youtu.be/X_mqIcSzZQM

- `before/PricingServiceTest.java`: the tests of CleanPlate's `PricingService` (delivery fee and promo codes). One test,
  `test1()`, checks five rules in a row (the fee, free delivery from thirty euros, the welcome code, the five-euro code,
  an unknown code) with cryptic names (`ps`, `f`, `t`), `assertTrue` around comparisons, and a try / `fail()` / empty
  catch. It passes, but its name tells us nothing, a failure only says "expected true but was false", and if the first
  check fails the others never run.
- `after/PricingTest.java`: one concept per test, each named after its rule (`feeIsBasePlusFiftyCentsPerKm`,
  `deliveryIsFreeFromThirtyEuros`, `welcomeCodeTakesTenPercentOff`, `fiveOffNeverGoesBelowZero`,
  `unknownCodeIsRefused`), `assertEquals` so a failure shows the real value, `assertThrows` with a lambda instead of
  try/catch, and a helper, `totalWithCode`, the start of a small testing language. `PricingService.java` is the same in
  both folders.

JUnit 5 through the standalone launcher, no build tool: download `junit-platform-console-standalone-1.11.4.jar` from
Maven Central into `lib/` at the root of the repository, then:

```bash
cd before
javac -cp ../../lib/junit-platform-console-standalone-1.11.4.jar -d out *.java
java -jar ../../lib/junit-platform-console-standalone-1.11.4.jar execute -cp out -c PricingServiceTest   # 1 tests successful

cd ../after
javac -cp ../../lib/junit-platform-console-standalone-1.11.4.jar -d out *.java
java -jar ../../lib/junit-platform-console-standalone-1.11.4.jar execute -cp out -c PricingTest          # 5 tests successful
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 9.
All explanations, examples and code are original.
