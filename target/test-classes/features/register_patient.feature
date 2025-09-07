Feature: Register a New Patient
  As a receptionist
  I want to register a new patient
  So that their details are saved in the system

  Background:
    Given I am logged in on the home page

  @smoke
  Scenario: Register patient with mandatory details
    When I register a new patient with mandatory details
    Then the patient should be registered successfully

  @smoke
  Scenario: Validation when mandatory fields are missing
    When I try to register a patient without mandatory fields
    Then I should see validation errors for mandatory fields

