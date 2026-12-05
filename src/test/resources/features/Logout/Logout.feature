@needsLogin
Feature: Logout User
  As a User
  I want to logout
  so that i and any one else cannot access the site via my account

  @HappyPath
  Scenario:
    Given i am loggedin
    When i click the logout button
    Then i should be redirected to the login page
