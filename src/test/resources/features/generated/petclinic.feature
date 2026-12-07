=Feature: Pet Retrieval by ID

  # NEW TEST CASE
  Scenario: Retrieve existing pet by ID returns 200 with pet details
    Given a pet exists with ID "TODO_petId"
    When I send a GET request to retrieve the pet by ID "TODO_petId"
    Then the response status code should be 200
    And the response should contain the pet details