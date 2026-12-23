describe("Assertion practice (Task 2)", () => {
  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  it("asserts an element is visible", () => {
    cy.get(".shopping_cart_link").should("be.visible");
  });

  it("asserts an element's exact text", () => {
    cy.get(".title").should("have.text", "Products");
  });

  it("asserts an element's attribute", () => {
    cy.get(".inventory_item_name")
      .first()
      .should("have.attr", "data-test", "inventory-item-name");
  });

  it("Negative assertion: the cart badge does not exist when the cart is empty", () => {
    cy.get(".shopping_cart_badge").should("not.exist");
  });

  it("Alias practice: save the first product as an alias and reuse it", () => {
    cy.get(".inventory_item").first().as("firstProduct");

    cy.get("@firstProduct").find(".inventory_item_name").should("be.visible");
    cy.get("@firstProduct").find(".btn_inventory").click();
    cy.get("@firstProduct").find(".btn_inventory").should("have.text", "Remove");
  });
});
