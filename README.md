# Shopping Cart — Cucumber/BDD (Part A)

Java 17, Maven, Cucumber 7, JUnit 5 (via `cucumber-junit-platform-engine`), state shared
with `cucumber-picocontainer`.

## Project layout

```
src/main/java/shop/Cart.java              business logic (no I/O, no framework)
src/test/java/shop/World.java             shared state (cart + last exception)
src/test/java/shop/CartSteps.java         step definitions (Given/When/Then)
src/test/java/shop/RunCucumberTest.java   JUnit 5 Suite runner
src/test/resources/features/cart.feature  Gherkin specs
src/test/resources/junit-platform.properties
```

## Setup

```bash
mvn -version      # confirm Java 17+ and Maven are installed
mvn test          # runs the whole suite (excludes @negative by default, see below)
```

The very first `mvn test` run (before any step definitions exist) is meant to print
Cucumber's "undefined step" snippets — screenshot that output for Task 1C, then
implement the steps as shown in `CartSteps.java`.

## Running tag subsets (Task 2E)

```bash
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="not @negative"
mvn test -Dcucumber.filter.tags="@negative"
```

`junit-platform.properties` sets `not @negative` as the default, so a plain
`mvn test` already excludes the negative-path scenarios; pass `-Dcucumber.filter.tags`
explicitly to override that default.

## Reports (Task 2F)

Every run writes:
- `target/cucumber-report.html` — human-readable report (commit this file to the repo)
- `target/cucumber-report.json` — machine-readable report

## Design notes

- **Discount codes**: `SAVE10` always gives 10% off. `SAVE20` gives 20% off only when
  the subtotal is already ≥ $100; below that it is accepted (not an error) but applies
  0% off, since the code itself is valid — only its condition isn't met. Any other code
  throws `IllegalArgumentException("Invalid code")`.
- **Shipping**: flat $5, waived once the *discounted* subtotal reaches $50.
- **Max quantity**: enforced per item at 10; exceeding it throws
  `"Cannot have more than 10 of <Item>"`.
- Business logic lives entirely in `Cart.java`; step definitions only call it and
  assert — no business rules in the step classes (Task 1D requirement).

## Still to do yourself

- Run `mvn test`, confirm all scenarios pass, and take the two screenshots required
  for submission (all scenarios passing; one tag run).
- Push this to a single GitHub repository together with Part B and Part C material.
