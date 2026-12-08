=Feature: Pet Management

  # Existing scenarios preserved below

  # ... (existing scenarios remain unchanged)

  Scenario: Update Existing Pet Details
    Given a pet with a valid ID exists in the system
    When I update the pet's name to "Tommy"
    And I update the pet's weight to 12.5
    And I submit the update request for the pet
    Then the response status code should be 200