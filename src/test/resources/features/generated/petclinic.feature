=Feature: Pet Management

  # Existing scenarios preserved below (not shown here for brevity)

  Scenario: Update Existing Pet Details
    Given a pet with a valid ID exists in the system
    When I retrieve the pet by its ID
    And I update the pet name to "Tommy"
    And I update the pet weight to 12.5
    And I submit the update request to "/api/pets/{petId}" using PUT
    Then the response status code should be 200
    And the response should reflect the updated pet name "Tommy"
    And the response should reflect the updated pet weight 12.5