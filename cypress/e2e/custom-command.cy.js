describe("Custom command + beforeEach (Task 2)", () => {
  // beforeEach runs before every test in this file, so cy.login() (which itself
  // calls cy.visit()) does not need to be repeated inside each test body.
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("logs in via the custom command and lands on the products page", () => {
    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });

  it("stays logged in for a second test without repeating login steps", () => {
    cy.get(".inventory_item").should("have.length.greaterThan", 0);
  });
});
