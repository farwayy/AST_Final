describe("Login", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("Login Test 1: valid username and password lands on the products page", () => {
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });

  it("Login Test 2: incorrect password shows an error message", () => {
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("wrong_password");
    cy.get("#login-button").click();

    cy.get("[data-test='error']")
      .should("be.visible")
      .and("contain.text", "do not match any user");
  });

  it("Login Test 3: empty fields show a validation message", () => {
    cy.get("#login-button").click();

    cy.get("[data-test='error']")
      .should("be.visible")
      .and("contain.text", "Username is required");
  });
});
