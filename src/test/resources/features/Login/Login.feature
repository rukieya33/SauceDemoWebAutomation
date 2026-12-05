Feature: User Login
  As a User
  I want to login
  So that i can access the SauceDemo Site under my account

  @HappyPath
  Scenario Outline:
    Given i am on the Login Page
    When i enter my email address "<email_address>" and my password "<password>"
    And i click the sign in button
    Then i should be redirected to the SauceDemo homepage
    Examples:
      |email_address||password|
      |standard_user||secret_sauce|
      |problem_user||secret_sauce|

  @SadPath
  Scenario Outline:
    Given i am on the Login Page
    When i enter my email address "<email_address>" and my password "<password>"
    And i click the sign in button
    Then i should not be redirected to the SauceDemo homepage
    And i should see an error message saying "Epic sadface: Username and password do not match any user in this service"

    Examples:
      |email_address||password|
      |standard_user_ruk||secret_sauce_ruk|
      |problem_user_x||secret_sauce_X|