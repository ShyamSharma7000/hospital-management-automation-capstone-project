Feature: User Login
  As a user
  I want to login to OpenMRS
  So that I can access the dashboard

  @smoke
  Scenario: Successful login with valid credentials
    Given I am on the OpenMRS login page
    When I login with valid credentials and location
    Then I should land on the dashboard

  @smoke
  Scenario Outline: Unsuccessful login with invalid credentials
    Given I am on the OpenMRS login page
    When I login with username "<username>" and password "<password>" and select any location
    Then I should see an error message containing "Invalid"

    Examples:
      | username | password  |
      | baduser  | badpass   |
