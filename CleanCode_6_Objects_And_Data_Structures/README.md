# Clean Code in Java #6: Objects and Data Structures

Video: https://youtu.be/2Y4c-sNbur0

- `before/OrderDesk.java`: the order code of CleanPlate. `Order` has private fields, but a getter and a setter for
  each one; `getItems()` hands out its own list and `main` adds the dishes straight into it; there is no constructor,
  so an order starts without a customer; `deliveryFee()` is real behavior in a class that exposes all its data (a
  hybrid); the total is computed outside, in `OrderDesk`; and `main` walks `order.getCustomer().address().street()`
  (a train wreck).
- `after/Orders.java`: `Address`, `CartItem` and `Customer` stay records, plain data structures. `Order` becomes a real
  object: private final fields, no getter or setter, a constructor that takes the customer, `add`, `total`, a private
  `deliveryFee` and `deliveryNote`. `main` tells the order what it needs and never walks through it.

Java 25 compact source files, run them directly:

```bash
cd before && java OrderDesk.java    # Total: 25.5 / Deliver to Lina at 12 Rue Verte, Lyon
cd ../after && java Orders.java     # same output
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 6.
All explanations, examples and code are original.
