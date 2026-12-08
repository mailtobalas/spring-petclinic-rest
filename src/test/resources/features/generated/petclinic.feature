=Feature: Pet Management

  # Existing scenarios preserved above (not shown here for brevity)

  @pet @owner
  Scenario: Retrieve all pets belonging to a specific owner
    Given an existing owner with ID 1
    When I send a GET request to "/api/owners/1/pets"
    Then the response status code should be 200
    And the response should contain pets registered to owner with ID 1
    And each pet should have a valid ID, name, birth date, and pet type
    And no pets belonging to other owners should be included