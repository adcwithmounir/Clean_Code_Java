# Clean Code in Java #13: Concurrency

Video: https://youtu.be/0jFs1IlkM1A

Four CleanPlate couriers race for the same 100,000 orders. Two calls on a shared object are not one: between
`isFree` and `assign`, another courier can get the same yes.

- `before/OrderBoard.java`: a `ConcurrentHashMap` from order id to courier, with `isFree`, `assign` and `courierOf`.
  Each method on its own is thread safe, and the board knows nothing about threads.
- `before/RaceCheck.java` (Java 25 compact source file): the threading code, kept apart. Each courier is a `Callable`
  that accepts every free order; a fixed thread pool runs the four couriers with `invokeAll`; the program prints the
  orders accepted twice. More than zero, and a different number on each run.
- Client-based locking (shown in the video): `synchronized (board)` around `isFree` + `assign` in `RaceCheck` gives 0,
  but every client must remember the lock.
- `after/OrderBoard.java`: server-based locking. `isFree` and `assign` become one method, `accept`, built on
  `putIfAbsent`: the courier is stored only if the order has none, in one atomic step (`null` = this courier got it).
- `after/RaceCheck.java`: the courier just calls `board.accept(orderId, name)`. 0 orders accepted twice, every run.

Java 25 (the source launcher compiles `OrderBoard.java` from the same folder):

```bash
cd before && java RaceCheck.java   # Orders accepted twice: 11 (a different number each run)
cd ../after && java RaceCheck.java # Orders accepted twice: 0
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 13
and Appendix A. All explanations, examples and code are original.
