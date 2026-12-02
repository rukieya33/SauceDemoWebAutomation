@needsLogin
Feature:
  As a user
  i want to click on the product title
  So that i can view more details about the product

  @HappyPath
  Scenario Outline:
    Given i am on the All Products Page
    When i click on a title for the product id "<id>"
    Then i should be redirected to the Product details page for the product with the given id "<id>"
    Examples:
       |id|
       |4 |
