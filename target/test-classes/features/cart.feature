Feature: Shopping cart
  As a customer
  I want to add items, apply discount codes and get a total
  So that I can check out correctly

  Background:
    Given an empty cart

  @smoke
  Scenario: Add a single item
    When the customer adds 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"
    And the subtotal should be $2.00

  @smoke
  Scenario: Add the same item twice increases its quantity
    When the customer adds 1 "Pen" to the cart
    And the customer adds 2 "Pen" to the cart
    Then the cart should contain 3 "Pen"

  @regression
  Scenario: Remove an item from the cart
    Given the customer adds 1 "Notebook" to the cart
    When the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @smoke
  Scenario: Empty cart total is zero
    Then the total should be $0.00

  @regression
  Scenario: Subtotal of mixed items
    When the customer adds these items:
      | item       | quantity |
      | Pen        | 2        |
      | Notebook   | 1        |
      | Backpack   | 1        |
    Then the subtotal should be $49.00

  @regression
  Scenario Outline: Shipping is charged or free depending on subtotal
    Given the customer adds 1 "Backpack" to the cart
    When the customer adds <extra_qty> "<extra_item>" to the cart
    Then the shipping should be $<shipping>

  Examples:
    | extra_item  | extra_qty | shipping |
    | Pen         | 1         | 5.00     |
    | Headphones  | 1         | 0.00     |

  # --- Task 2A: discount codes and the $50 shipping boundary ---
  @regression
  Scenario Outline: Discount codes and shipping boundary
    Given the customer adds these items:
      | item       | quantity |
      | Headphones | <qty>    |
    When the customer applies code "<code>"
    Then the total should be $<total>

  Examples:
    | qty | code    | total  |
    | 1   | SAVE10  | 54.00  |
    | 2   | SAVE20  | 96.00  |
    | 1   | SAVE20  | 60.00  |
    | 2   | SAVE10  | 108.00 |

  @negative
  Scenario: Quantity below one is rejected
    When the customer tries to add 0 "Pen" to the cart
    Then an error "Quantity must be at least 1" should be raised

  @negative
  Scenario: Adding an eleventh unit is rejected
    Given the customer adds 10 "Pen" to the cart
    When the customer tries to add 1 "Pen" to the cart
    Then an error "Cannot have more than 10 of Pen" should be raised

  @negative
  Scenario: Removed item does not reappear in the cart
    Given the customer adds 1 "Notebook" to the cart
    When the customer removes "Notebook" from the cart
    But the customer adds 1 "Pen" to the cart
    Then the cart should not contain "Notebook"
    And the cart should contain 1 "Pen"

  @negative
  Scenario: Invalid discount code is rejected
    When the customer tries to apply code "FREESTUFF"
    Then an error "Invalid code" should be raised
