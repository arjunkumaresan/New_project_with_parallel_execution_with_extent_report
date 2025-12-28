Feature: Login functionality

  Scenario: Validate the login functionality with valid credentials
    Given User is on login page
    When User enter the valid username "arjunbe.kumaresan@gmail.com" and password "Mine@9506"
    Then User should be in logged in successfully

  Scenario: Validate the login functionality with invalid credentials
    Given User is on login page
    When User enter the invalid "arjun@gmail.com" username and password "Mine@12345"
    Then User should not be logged in successfully

