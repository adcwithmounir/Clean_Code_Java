# Clean Code in Java #14: Successive Refinement

Video: https://youtu.be/m9LgPQyIkLA

CleanPlate's tip calculator, refined one tiny step at a time, with the tests green after every step.

- `before/Tips.java`: `tip(choice, total)` is one `if / else if` chain on the kind of tip: a choice ending with `%` is
  a percentage, `round` rounds the total up to the next euro, anything else is a fixed amount. Every new kind adds a branch.
- `before/TipsTest.java` (JUnit 5): one test per kind, the safety net. 3 tests successful.
- The steps shown in the video, each followed by a test run:
  1. `interface Tip` (`double on(double total)`) and `record PercentTip` added at the end of the file: nothing uses them, nothing can break.
  2. The percentage branch uses `new PercentTip(percent).on(total)`.
  3. `record FixedTip` and `record RoundUpTip`, used by the two other branches.
  4. `tip` becomes `round(parse(choice).on(total))`; `parse` only recognises the kind. The type case is replaced by polymorphism.
  5. A new kind, test first: `noTipMeansZero` fails (`NumberFormatException`: "none" was read as a fixed amount), then
     `record NoTip` and one check in `parse`.
- `after/`: the result. 4 tests successful.

Java 25 and the JUnit console launcher (`junit-platform-console-standalone-1.11.4.jar` from Maven Central, in `lib/`):

```bash
cd before
javac -cp ../../lib/junit-platform-console-standalone-1.11.4.jar -d out *.java
java -jar ../../lib/junit-platform-console-standalone-1.11.4.jar execute -cp out -c TipsTest   # 3 tests successful

cd ../after
javac -cp ../../lib/junit-platform-console-standalone-1.11.4.jar -d out *.java
java -jar ../../lib/junit-platform-console-standalone-1.11.4.jar execute -cp out -c TipsTest   # 4 tests successful
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapters 14,
15 and 16. All explanations, examples and code are original.
