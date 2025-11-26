Feature: OrangeHRM Login Functionality
  As a user
  I want to login to OrangeHRM
  So that I can access the dashboard
  
 @regression @smoke @sanity
  Scenario Outline: Successful login with valid credentials
    When the user enters username as "<username>" and password as "<password>"
    And clicks the login button
    Then the user should see the dashboard
    
Examples:
	|username|password|
#	|admin|admin|
#	|admin@123|admin@123|
#	|admin|admin@123|
#	|admin@123|admin|
	|Admin|admin123|    