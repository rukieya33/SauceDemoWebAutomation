@needsLogin
Feature:
  As a user
  i want to add a product
  so that i can view it in the cart for checkout

  @HappyPath
  Scenario:
    Given i am on the Product Page
    When i click add to cart
    Then the cart should display a number greater than or equal to an increment of 1
