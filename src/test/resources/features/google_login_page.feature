Feature: Google Login Page Tests
  As a user
  I want to test Google login page functionality
  So that I can verify login features work correctly

  Background:
    Given I navigate to Google login page

  Scenario: Verify Google login page loads successfully
    Then I should see the email input field
    And I should see the Google logo on login page

  Scenario: Verify login page elements
    Then I should see the Create Account link
    And I should see the Forgot Email link

  Scenario: Enter valid email format
    When I enter email "testuser@example.com"
    And I click Next button on email page
    Then I should see password field or error message

  Scenario: Enter invalid email format
    When I enter email "invalid-email"
    And I click Next button on email page
    Then I should see an error message

  Scenario: Verify page URL contains accounts.google.com
    Then the current URL should contain "accounts.google.com"
