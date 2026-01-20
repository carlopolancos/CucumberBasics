@bvt
Feature: Login Feature - Production
  In order to perform successful login
  As a User
  I have to enter correct username and password

  Scenario Outline: Login to the Facebook Website as a user on Production
    Given user navigates to facebook website
    When user validates the homepage title
    Then user enters "<username>" username
    And user enters "<password>" password
    And user validates captcha image
    And user clicks on the sign in button
    Examples:
    | username | password |
    | valid    | valid    |
    | invalid  | invalid  |
    | valid    | invalid  |
    | invalid  | valid    |
