# Cypress E2E Tests — saucedemo.com (Part B)

## Setup

```bash
npm install
```

## Running the tests

```bash
npx cypress open     # interactive runner — pick a spec file in the browser
npx cypress run      # headless run of every spec, prints results to the terminal
npx cypress run --spec "cypress/e2e/login.cy.js"   # run just one file
```

Take your required terminal/browser screenshot from one of these runs
(`cypress run` prints a pass/fail summary directly in the terminal, which is the
easiest one to screenshot).

## File structure

```
cypress/e2e/login.cy.js            Task 1 — Login Test 1, 2, 3
cypress/e2e/navigation.cy.js       Task 1 — Navigation Test 1, 2
cypress/e2e/form.cy.js             Task 1 — Form Test 1 (checkout form)
cypress/e2e/assertions.cy.js       Task 2 — assertion types, negative assertion, alias
cypress/e2e/custom-command.cy.js   Task 2 — custom command + beforeEach
cypress/support/commands.js        the cy.login() custom command
cypress/support/e2e.js             loads commands.js for every spec
cypress.config.js                  sets baseUrl to https://www.saucedemo.com
```

Task 1 and Task 2 are kept in separate spec files, as asked.

## What Task 2 covers

- **Assertion practice** (`assertions.cy.js`): `should('be.visible')` on the cart
  icon, `should('have.text', ...)` on the page title, and `should('have.attr', ...)`
  on a product name element — three different elements, three different assertion
  styles.
- **Negative assertion**: confirms the cart-count badge does not exist while the
  cart is empty (`should('not.exist')`).
- **Alias practice**: the first product card is saved with `.as('firstProduct')`
  and then re-used twice later in the same test via `cy.get('@firstProduct')`.
- **Custom command**: `cy.login(username, password)` in `commands.js` fills the
  username/password fields and clicks submit, used throughout both spec files
  instead of repeating those three lines everywhere.
- **beforeEach hook**: `custom-command.cy.js` logs in once per test via
  `beforeEach`, so the login/visit step is not duplicated in every `it(...)` block.

## One thing I found difficult (fill in with your own words)

> Replace this paragraph with 4–6 sentences of your own, e.g. about timing/waiting
> for elements after navigation, or picking stable selectors (`data-test` attributes
> instead of CSS classes that might change), and how you resolved it.
