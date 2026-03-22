@API @VideoGame @feature_priority:Medium
Feature: Video Game API Tests
  As a user of the Video Game API
  I want to perform CRUD operations on video games
  so that I can manage my video game collection effectively.

  Background:
    Given the user is authenticated with a valid token

  @VideoGame_01 @Negative @scenario_priority:High
  Scenario: Authentication should fail with invalid credentials
    When the user sends a POST authentication request with invalid credentials
    Then response status is 400
    And the response schema should match "errorResponse"
    And response body contains error message "Bad Request"

  @VideoGame_02 @Positive @scenario_priority:High
  Scenario: Get video games should list all video games
    When the user sends a GET request to retrieve video games
    Then response status is 200
    And the response schema should match "videoGameListResponse"
    And response body contains a list of video games

  @VideoGame_03 @Positive @scenario_priority:High
  Scenario: Get video game by valid id should return correct video game
    When the user sends a GET request to retrieve video game with id "1"
    Then response status is 200
    And the response schema should match "videoGameResponse"
    And response body contains video game details for id "1"

  @VideoGame_04 @Negative @scenario_priority:Medium
  Scenario: Get video game by invalid id should return not found
    When the user sends a GET request to retrieve video game with id "999"
    Then response status is 404
    And the response schema should match "errorResponse"
    And response body contains error message "Not Found"

  @VideoGame_05 @Positive @scenario_priority:High
  Scenario: Create a new video game with valid data should succeed
    When the user sends a POST request to create a video game with valid data
    Then response status is 200
    And the response schema should match "videoGameResponse"

  @VideoGame_06 @Negative @scenario_priority:Medium
  Scenario: Create a new video game with missing required fields should fail
    When the user sends a POST request to create a video game with missing required fields
    Then response status is 400
    And the response schema should match "errorResponse"
    And response body contains error message "Bad Request"

  @VideoGame_07 @Negative @scenario_priority:Medium
  Scenario: Create a video game from unauthorized user should fail
    Given the user sets an invalid token
    When the user sends a POST request to create a video game with valid data
    Then response status is 403
    And the response schema should match "errorResponse"
    And response body contains error message "Forbidden"

  @VideoGame_08 @Positive @scenario_priority:High
  Scenario: Update an existing video game with valid data should succeed
    When the user sends a PUT request to update video game with id "1" with valid data
    Then response status is 200
    And the response schema should match "videoGameResponse"

  @VideoGame_09 @Negative @scenario_priority:Medium
  Scenario: Update a video game with invalid id should return not found
    When the user sends a PUT request to update video game with id "999" with valid data
    Then response status is 404
    And the response schema should match "errorResponse"
    And response body contains error message "Not Found"

  @VideoGame_10 @Negative @scenario_priority:Medium
    Scenario: Update a video game with missing required fields should fail
    When the user sends a PUT request to update video game with id "1" with missing required fields
    Then response status is 400
    And the response schema should match "errorResponse"
    And response body contains error message "Bad Request"

  @VideoGame_11 @Negative @scenario_priority:Medium
  Scenario: Update a video game from unauthorized user should fail
    Given the user sets an invalid token
    When the user sends a PUT request to update video game with id "1" with valid data
    Then response status is 403
    And the response schema should match "errorResponse"
    And response body contains error message "Forbidden"

  @VideoGame_12 @Positive @scenario_priority:High
  Scenario: Delete an existing video game should succeed
    When the user sends a DELETE request to delete video game with id "1"
    Then response status is 200

  @VideoGame_13 @Negative @scenario_priority:Medium
  Scenario: Delete a video game from unauthorized user should fail
    Given the user sets an invalid token
    When the user sends a DELETE request to delete video game with id "1"
    Then response status is 403
    And the response schema should match "errorResponse"
    And response body contains error message "Forbidden"
