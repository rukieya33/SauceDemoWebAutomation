@needsLogin
Feature:
  As a user
  i want to click on the product title
  So that i can view more details about the product

  @HappyPath
  Scenario:
    Given i am on the All Products Page
    When i click on a title for the product id
    Then i should be redirected to the Product details page for the product with the given id 4

  @SadPath
  Scenario Outline:
    Given i am on the All Products Page
    When i click on a title for the incorrect or not known product id
    Then a not found message with the status code should be displayed for id "<id>"
    Examples:
      |id|
      |p|
      |-1|
      |1sc|