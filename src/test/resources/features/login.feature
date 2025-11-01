Feature: Login
  @PositiveLogin
  Scenario: Successful Login
    Given User is on HomPage
    When User click on login icon
    #Then User verifies login form is displayed
  And User enter valid data
    And User clicks on Anmelden button
    And User clicks on User icon
    Then User verifies his name

    @NegativeLogin

    Scenario Outline: Login with invalid email and valid password
      Given User is on HomPage
      When User click on login icon
      And User enter invalid email and valid password
      |email|password|
      |<email>|<password>|
      And User clicks on Anmelden button
      Then User verifies error message
      Examples:
        |email|password|
        |Tes2@g.com|?q7v2W!XrwdWYvQ|
        |длдолд@gmail.com|?q7v2W!XrwdWYvQ|
        |tes2@@gmail.com|?q7v2W!XrwdWYvQ|
        |tes2@gmail.|?q7v2W!XrwdWYvQ|





