@prod
Feature: Login Feature
  In order to perform successful login
  As a User
  I have to enter correct username and password

  Scenario: Login to the Facebook Website as a Valid user
    Given user navigates to facebook website
    When user validates the homepage title
    Then user enters "valid" username
    And user enters "valid" password
    And user clicks on the sign in button

  Scenario: Login to the Facebook Website as an Invalid user
    Given user navigates to facebook website
    When user validates the homepage title
    Then user enters "invalid" username
    And user enters "invalid" password
    And user clicks on the sign in button