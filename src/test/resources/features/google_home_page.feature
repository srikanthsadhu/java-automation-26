Feature: Google Home Page Tests
  As a user
  I want to test Google home page functionality
  So that I can verify basic features work correctly

  Background:
    Given I navigate to Google home page

  Scenario: Verify Google home page loads successfully
    Then I should see the Google logo
    And I should see the search box

  Scenario: Verify page title
    Then the page title should contain "Google"

  Scenario: Search for a term
    When I enter "Serenity BDD" in the search box
    And I click the search button
    Then I should be redirected to search results page

  Scenario: Verify search suggestions appear
    When I enter "Playwright" in the search box
    Then search suggestions should be displayed

  Scenario: Navigate to Sign In page
    When I click the Sign In button
    Then I should be redirected to the login page
