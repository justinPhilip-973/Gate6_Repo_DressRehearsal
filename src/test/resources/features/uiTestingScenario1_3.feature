Feature: Catalog checkout
  As a shopper
  I want to find products, add them to cart, and complete order
  The retail purchase journey is covered in shared Gherkin Language

  Background:
    Given the catalog is open


    @first @firstScenario @smoke
    Scenario: Search a product
      When I search for "lamp"
      Then I see relevant "lamp" products displayed

    @thirdScenario @second @smoke @e2e
    Scenario: Buy a single product end to end
      Given "alice" is logged in
      When I search for "lamp"
      And she adds 1 x "lamp" to her cart
      And she checks out with a valid address
      Then the order confirmation shows status "PLACED"