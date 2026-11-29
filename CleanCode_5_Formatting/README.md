# Clean Code in Java #5: Formatting

Video: https://youtu.be/ggIlxVEgS9w

- `before/KitchenQuote.java`: a `Restaurant` of CleanPlate that works but is a mess to read: no blank line, `main`
  at the bottom, fields aligned in columns and scattered through the class, helpers above their caller, a line that
  runs off the screen, collapsed scopes, variables declared far from their use, no spaces, `main` not indented.
- `after/RestaurantQuotes.java`: the same code, formatted: `main` first, constant and fields at the top of the class,
  each caller above the functions it calls, blank lines between ideas, expanded and indented scopes, short lines,
  spaces around assignments and operators. Only the layout changed.

Java 25 compact source files, run them directly:

```bash
cd before && java KitchenQuote.java          # Pizza Roma: 23.00 euros, ready in 17 min / Pizza Roma: closed at 23h
cd ../after && java RestaurantQuotes.java    # same output
```

Inspired by *Clean Code: A Handbook of Agile Software Craftsmanship* — Robert C. Martin (Prentice Hall), chapter 5.
All explanations, examples and code are original.
