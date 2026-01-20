Feature: API Testing with REST Assured
  As a developer
  I want to test API endpoints
  So that I can verify GET, POST, and DELETE operations work correctly

  Background:
    Given the API base URL is set

  Scenario: GET request to retrieve all posts
    When I send a GET request to "/posts"
    Then the response status code should be 200
    And the response should contain a list of posts

  Scenario: GET request with authentication token
    Given I set the authentication token
    When I send a GET request to "/posts/1" with headers
    Then the response status code should be 200
    And the response should contain post data

  Scenario: POST request to create a new post
    Given I have a JSON request body with:
      | title  | New Test Post          |
      | body   | This is a test post    |
      | userId | 1                      |
    When I send a POST request to "/posts"
    Then the response status code should be 201
    And the response should contain the created post data

  Scenario: POST request with authentication and custom headers
    Given I set the authentication token
    And I set custom header "Content-Type" with value "application/json"
    And I have a JSON request body with:
      | title  | Authenticated Post     |
      | body   | This is an auth post   |
      | userId | 1                      |
    When I send a POST request to "/posts" with all headers
    Then the response status code should be 201

  Scenario: DELETE request to remove a post
    When I send a DELETE request to "/posts/1"
    Then the response status code should be 200

  Scenario: DELETE request with authentication token
    Given I set the authentication token
    When I send a DELETE request to "/posts/1" with headers
    Then the response status code should be 200

  Scenario: Verify response contains specific fields
    When I send a GET request to "/posts/1"
    Then the response status code should be 200
    And the response should contain field "id"
    And the response should contain field "title"
    And the response should contain field "body"
    And the response should contain field "userId"
