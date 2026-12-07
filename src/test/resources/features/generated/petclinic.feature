=Feature: Pet Retrieval by ID

  Scenario: Retrieve existing pet by ID returns 200 with pet details
    Given a pet exists with ID 12345
    When I retrieve the pet by ID 12345
    Then the response status code should be 200
    And the response should contain the pet details for ID 12345