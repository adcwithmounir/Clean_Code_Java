# Clean Code in Java #15: Smells and Heuristics

Video: https://youtu.be/ejedit42QRs

A smell hunt in CleanPlate's receipt: ten smells, named and fixed one at a time, with the same three lines printed after
every fix.

- `before/Receipt.java` (compact source file): `receipt(items, express)` adds up the items in a field and picks the
  delivery fee. It works, and it smells:
  1. a comment holding history (version, author, date, ticket): version control keeps that;
  2. commented-out code;
  3. a dead function, `oldFee`, that nothing calls;
  4. a flag argument, `boolean express`: `receipt(cart, true)` says nothing;
  5. magic numbers: `2.99`, `5.99`, `25`;
  6. an encoded name, `m_total`;
  7. a field used as a scratch pad by one method (hidden state);
  8. a negative condition, `!(m_total < 25)`,
  9. inside a compound condition that has to be decoded;
  10. feature envy: `i.price() * i.qty()` reaches into each item.
- The fixes shown in the video, each followed by a run:
  - the history comment, the commented-out code and `oldFee` are deleted;
  - `enum Delivery { STANDARD(2.99), EXPRESS(5.99) }` carries the fees, `FREE_DELIVERY_FROM` names the threshold,
    `receipt` takes a `Delivery`;
  - `itemsTotal(items)` adds up the items in a local variable, the field goes away;
  - `freeDelivery(itemsTotal, delivery)` states the condition positively; the fee fits on one line;
  - `Item.subtotal()` holds the price times the quantity.
- `after/Receipt.java`: the result. `i` stays: a short name is fine in a three-line loop.

Java 25:

```bash
cd before && java Receipt.java
cd ../after && java Receipt.java
```

Both print:

```
Items: 27.20 | Delivery: 0.00 | Total: 27.20
Items: 27.20 | Delivery: 5.99 | Total: 33.19
Items: 8.40 | Delivery: 2.99 | Total: 11.39
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 17.
All explanations, examples and code are original.
