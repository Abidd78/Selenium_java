Feature: Login functionality
  Scenario Outline: Successful Login
    Given user is on login page
    When user enters the valid "<username>" and "<password>"
    And click on login button
    Then user shouldlogin to the application
    Examples:
      | username      | password |
      | abc@gmail.com | abc@123  |
      | xyz@gmail.com | xyz@123  |