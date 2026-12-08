=Feature: Pet Management

  # Existing scenarios preserved above (not shown here for brevity)

  Scenario: Verify updating an existing pet's details
    Given a pet with a valid ID exists in the system
    When I update the pet's details with name "Tommy" and weight 12.5
    Then the response status code should be 200