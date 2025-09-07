Feature: Search for a Patient
  As a user
  I want to search for a patient
  So that I can view their details

  Background:
    Given I am logged in and on Find Patient page

  @smoke
  Scenario: Search for existing patient
    When I search for existing patient "John"
    Then I should see patient records in results

  @smoke
  Scenario: Search for non-existent patient
    When I search for non-existent patient "NoSuchPatientXYZ"
    Then I should see no results message

