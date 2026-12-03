@needsLogin
@needsAddProductToCart
Feature: Checkout Cart
  As a User
  I want to checkout items in the cart
  so that i can pay for items and receive the item receipt

  @HappyPath
  Scenario:
    Given i click on the cart that does not have zero
    When i click the checkout button
    And i enter my personal details with first_name "Alexis", last_name "Rosaleen" and postcode "WV7 0TN"
    And then click the continue button
    Then i should be presented with a checkout overview
    And when i click the finish button
    Then i should see the message "Thank you for your order! Your order has been dispatched, and will arrive just as fast as the pony can get there!"
