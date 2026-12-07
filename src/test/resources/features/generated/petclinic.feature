=Feature: Pet management API

  # Existing scenarios preserved above (not shown here)

  Scenario: Retrieve an existing Pet by ID
    Given a pet with ID 10 exists
    When I retrieve the pet by ID 10
    Then the response status code should be 200
    And the response should contain the pet ID 10
    And the response should contain a pet name
    And the response should contain a pet status