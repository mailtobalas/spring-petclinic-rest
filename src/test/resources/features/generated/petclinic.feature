Feature: Pet Management

  # Existing scenarios preserved above this point

  Scenario: Verify updating an existing pet's details
    Given a pet with a valid ID exists in the system
    When I retrieve the pet using its ID
    And I update the pet name to "Tommy"
    And I update the pet weight to 12.5
    And I submit the update request to the pet API
    Then the response status code should be 200
    And the response should reflect the updated pet name "Tommy"
    And the response should reflect the updated pet weight 12.5