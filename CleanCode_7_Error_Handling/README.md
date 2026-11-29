# Clean Code in Java #7: Error Handling

Video: https://youtu.be/EpI8INuRXYI

- `before/OrderCodes.java`: how CleanPlate places an order. `placeOrder` nests three `if`s (restaurant open, dish on
  the menu, balance high enough) and returns an error code: `0`, `-1`, `-2` or `-3`. Nothing says what the codes mean,
  and `main` must check the `int` right after the call. `promoCodes` returns `null` when a customer has no code, so
  `main` must check for `null` too. The program prints `Error -2`.
- `after/Checkout.java`: `main` starts with a `try` block and catches one unchecked exception, `OrderRefused`, whose
  message says what failed. `placeOrder` reads like the normal flow: `requireOpen`, `requireOnMenu`, `charge`, each one
  throwing `OrderRefused` with its reason. `promoCodes` returns an empty list (`List.of()`), never `null`.

Java 25 compact source files, run them directly:

```bash
cd before && java OrderCodes.java   # Error -2
cd ../after && java Checkout.java   # Refused: Tiramisu is sold out at Bella Napoli / Promo codes: 0
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 7.
All explanations, examples and code are original.
