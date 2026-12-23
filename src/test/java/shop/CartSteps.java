package shop;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    // ---------- Hooks (Task 2D) ----------

    @Before
    public void freshCart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void cleanUp() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void attachOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.attach(
                    "Cart state at failure: " + (world.cart == null ? "null" : world.cart.getItems()),
                    "text/plain", "cart-state");
        }
    }

    // ---------- Custom parameter type (Task 2C) ----------
    // Lets a step accept "$12.50" and get back a plain double: 12.50
    @ParameterType("\\$\\d+(?:\\.\\d{1,2})?")
    public Double money(String raw) {
        return Double.parseDouble(raw.substring(1));
    }

    // ---------- Given ----------

    @Given("an empty cart")
    public void anEmptyCart() {
        world.cart = new Cart();
    }

    @Given("the customer adds {int} {string} to the cart")
    public void customerAddsItem(int qty, String item) {
        world.cart.addItem(item, qty);
    }

    @Given("the customer adds these items:")
    public void customerAddsTheseItems(DataTable table) {
        addItemsFromTable(table);
    }

    // ---------- When ----------
    // Note: Cucumber matches steps by text, not by the Given/When/Then keyword,
    // so "the customer adds ... " used after Given above also covers When/And usage.

    @When("the customer removes {string} from the cart")
    public void customerRemovesItem(String item) {
        world.cart.removeItem(item);
    }

    @When("the customer applies code {string}")
    public void customerAppliesCode(String code) {
        world.cart.applyCode(code);
    }

    @When("the customer tries to add {int} {string} to the cart")
    public void customerTriesToAddItem(int qty, String item) {
        try {
            world.cart.addItem(item, qty);
        } catch (RuntimeException e) {
            world.caughtException = e;
        }
    }

    @When("the customer tries to apply code {string}")
    public void customerTriesToApplyCode(String code) {
        try {
            world.cart.applyCode(code);
        } catch (RuntimeException e) {
            world.caughtException = e;
        }
    }

    // Demonstrates the custom {money} parameter type in a step (Task 2C)
    @When("the customer pays with a note worth {money}")
    public void customerPaysWithNote(Double amount) {
        // Example usage of the custom type; not required by any scenario above,
        // but available for extra tests, e.g. change-due calculations.
        assertTrue(amount > 0);
    }

    // ---------- Then ----------

    @Then("the cart should contain {int} {string}")
    public void cartShouldContain(int qty, String item) {
        assertEquals(qty, world.cart.getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void cartShouldNotContain(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the subtotal should be ${double}")
    public void subtotalShouldBe(double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("the shipping should be ${double}")
    public void shippingShouldBe(double expected) {
        assertEquals(expected, world.cart.getShipping(), 0.001);
    }

    @Then("the total should be ${double}")
    public void totalShouldBe(double expected) {
        assertEquals(expected, world.cart.getTotal(), 0.001);
    }

    @Then("an error {string} should be raised")
    public void anErrorShouldBeRaised(String message) {
        assertNotNull(world.caughtException, "Expected an exception but none was thrown");
        assertEquals(message, world.caughtException.getMessage());
    }

    // ---------- helpers ----------

    private void addItemsFromTable(DataTable table) {
        List<Map<String, String>> rows = table.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            world.cart.addItem(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }
}
