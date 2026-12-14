Feature: Insurance Application Login

  Background:
    Given user is on the insurance login page

  @smoke
  Scenario: TC-01 Login with valid credentials
    When user enters username "tomsmith"
    And user enters password "SuperSecretPassword!"
    And user clicks the Login button
    Then user should see the Dashboard

  @regression
  Scenario: TC-02 Login with invalid credentials
    When user enters username "invalidUser"
    And user enters password "WrongPassword"
    And user clicks the Login button
    Then user should see an invalid login error message

  @regression
  Scenario Outline: TC-03 Login with different credentials
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks the Login button
    Then login result should display "<expectedMessage>"

    Examples:
      | username | password             | expectedMessage               |
      | tomsmith | SuperSecretPassword! | You logged into a secure area |
      | user1    | pass1                | Your username is invalid!     |
      | tomsmith | wrongpass            | Your password is invalid!     |

  @regression
  Scenario: TC-04 Enter user details
    When user enters the following details
      | Field    | Value                |
      | Username | tomsmith             |
      | Password | SuperSecretPassword! |
    And user clicks the Login button
    Then user should see the Dashboard