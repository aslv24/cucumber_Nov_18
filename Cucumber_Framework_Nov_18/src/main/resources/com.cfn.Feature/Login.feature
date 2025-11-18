Feature: OrangeHRM Login Functionality
  As a user
  I want to login to OrangeHRM
  So that I can access the dashboard
  
  Scenario: Successful login with valid credentials
    Given the user is on the OrangeHRM login page
    When the user enters username and password 
    And clicks the login button
    Then the user should see the dashboard