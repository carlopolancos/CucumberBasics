@datatable
Feature: Login Feature - Production
  In order to perform successful login
  As a User
  I have to enter correct username and password

#  DataTable as Lists
#  Scenario: Login to the Facebook Website as a user on Production
#    Given user navigates to facebook website
#    When user validates the homepage title
#    Then user enters "valid" username
#    And user enters "valid" password
#    And user validates captcha image
#    And user enters firstname and lastname
#    | Rahul | Arora |
#    | Cory  | Paul  |
#    And user clicks on the sign in button

#    DataTable as Maps
  Scenario: Login to the Facebook Website as a user on Production
    Given user navigates to facebook website
    When user validates the homepage title
    Then user enters "valid" username
    And user enters "valid" password
    And user validates captcha image
    And user enters firstname and lastname
      | Firstname | Lastname |
      | Rahul     | Arora    |
      | Cory      | Paul     |
    And user clicks on the sign in button
