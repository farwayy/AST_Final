// Custom command: logs in via the UI instead of repeating the steps in every test.
// Usage: cy.login('standard_user', 'secret_sauce')
Cypress.Commands.add("login", (username, password) => {
  cy.visit("/");
  cy.get("#user-name").type(username);
  cy.get("#password").type(password);
  cy.get("#login-button").click();
});
