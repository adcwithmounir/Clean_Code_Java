# Clean Code in Java #10: Classes

Video: https://youtu.be/L8f1Y3x7Qmk

- `before/OrderManager.java`: one class that takes care of an order from the cart to the customer. Its name is a weasel
  word (`Manager`), it can't be described without "and" (it computes the total, *and* prints the receipt, *and* texts
  the customer: three reasons to change), its five fields are filled by setters, and its cohesion is low:
  `distanceKm` is used only by `total()`, `customerPhone` only by `notifyCustomer()`, `receiptWidth` only by `receipt()`.
- `after/`: one class per responsibility, each with one reason to change.
  - `OrderPricing`: the pricing rules, in the standard layout (constant, fields, constructor, the public `total()`,
    then its private helpers `subtotal()` and `deliveryFee()`); every method uses the items.
  - `ReceiptPrinter`: the receipt's layout, with its width as a private constant.
  - `NotificationSender` (interface) and `OrderNotifier`: the notifier depends on the interface, not on SMS, and
    receives its sender in its constructor.
  - `PlaceOrder`: a Java 25 compact `main` that wires the pieces, the SMS sender being a lambda.
- `CartItem.java` (a record) is the same in both folders. Both programs print exactly the same output.

Java 25 runs a multi-file program from source, no build tool:

```bash
cd before
java OrderManager.java   # ... Total: 33.50 / SMS to +33 6 12 34 56 78: order from Bella Napoli on its way

cd ../after
java PlaceOrder.java     # the same output
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 10.
All explanations, examples and code are original.
