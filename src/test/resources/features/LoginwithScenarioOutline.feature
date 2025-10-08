Feature: Login Scenarios with Scenario Outline

  @Outline
  Scenario Outline:Login Scenarios
    Given user navigate to "https://claruswaysda.github.io/signIn.html"
    When user enter "<username>" as username
    And user enter "<password>" as password
    And user clicks on sign in button
    Then user verifies "<error message>" is displayed
    And user closes browser


    Examples:
      | username     | password       | error message|
      |              |                | Please fill out this field.|
      |  Adam        |                | Please fill out this field.|
      |              | 1234567        | Please fill out this field.|
      | wrongUser    | validPass123   | Incorrect username or password|
      | validUser    | wrongPass123   | Incorrect username or password|
      | wrongUser    | wrongPass123   | Incorrect username or password|
      | user@name!   | pass123        | Incorrect username or password|
      | validUser    |                | Please fill out this field.|
