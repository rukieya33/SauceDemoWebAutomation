@needsLogin
Feature: Filter Product List
  As A user
  i want to select a filter option for the list of products
  so that i can view a list of products based on the selected filter option

 @HappyPath
 Scenario:
   Given i am on the product page to filer the product list
   When i select a filter option "Name (A to Z)"
   Then the a list of products should be displayed in ascending order for this filter option

  @HappyPath
  Scenario:
    Given i am on the product page to filer the product list
    When i select a filter option "Name (Z to A)"
    Then the a list of products should be displayed in descending order for this filter option

  @HappyPath
  Scenario:
    Given i am on the product page to filer the product list
    When i select a filter option "Price (low to high)"
    Then the a list of products should be displayed in ascending order of price for this filter option

  @HappyPath
  Scenario:
    Given i am on the product page to filer the product list
    When i select a filter option "Price (high to low)"
    Then the a list of products should be displayed in descending order of price for this filter option
