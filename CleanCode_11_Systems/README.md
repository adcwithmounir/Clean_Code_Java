# Clean Code in Java #11: Systems

Video: https://youtu.be/pt55M9-FXQQ

- `before/CheckoutService.java`: the checkout builds its own tools while it uses them. `getGateway()` and `getSms()`
  are lazy initializations (if the field is still `null`, create a `CardGateway` / an `SmsSender`, then return it):
  the class is welded to those concrete classes, a test can't slip in a fake gateway, each getter does two jobs, and
  even `main` lives inside the class. `CardGateway` and `SmsSender` are plain concrete classes.
- `after/`: construction is separated from use.
  - `PaymentGateway` and `NotificationSender` (interfaces): what the checkout needs, not who provides it;
    `CardGateway` and `SmsSender` implement them.
  - `CheckoutService`: two final fields typed with the interfaces, received through its constructor (dependency
    injection). No getters, no null checks, no `main`: it only uses its tools.
  - `CleanPlateApp`: a Java 25 compact `main`, the only place that knows the concrete classes and builds the system.
  - `LoggingGateway`: a decorator (it implements `PaymentGateway` and wraps another one) that logs every payment.
    It is wired in `main` with one line; `CheckoutService` doesn't change at all.

Java 25 runs a multi-file program from source, no build tool:

```bash
cd before
java CheckoutService.java   # Card charged: 33.50 / SMS to +33 6 12 34 56 78: Payment of 33.50 received

cd ../after
java CleanPlateApp.java     # [log] charging 33.50, then the same two lines
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 11.
All explanations, examples and code are original.
