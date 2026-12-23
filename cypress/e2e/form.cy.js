describe("Checkout form", () => {
  it("Form Test 1: completing checkout shows the order confirmation", () => {
    cy.login("standard_user", "secret_sauce");

    // Add an item and go to checkout
    cy.get(".inventory_item .btn_inventory").first().click();
    cy.get(".shopping_cart_link").click();
    cy.get("[data-test='checkout']").click();

    // Fill and submit the checkout information form
    cy.get("#first-name").type("Ali");
    cy.get("#last-name").type("Khan");
    cy.get("#postal-code").type("54000");
    cy.get("[data-test='continue']").click();

    cy.url().should("include", "/checkout-step-two.html");
    cy.get("[data-test='finish']").click();

    // Result: confirmation page
    cy.url().should("include", "/checkout-complete.html");
    cy.get(".complete-header").should("have.text", "Thank you for your order!");
  });
});
