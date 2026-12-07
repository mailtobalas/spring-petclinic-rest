=Feature: Retrieve Pet by ID

  # NEW TEST CASE
  Scenario: Retrieve existing pet by ID returns 200 with pet details
    Given a pet exists with ID "<petId>"
    When I send a GET request to retrieve the pet by ID "<petId>"
    Then the response status code should be 200
    And the response should contain the pet details