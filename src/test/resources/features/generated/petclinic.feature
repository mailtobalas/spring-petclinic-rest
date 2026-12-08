=# Existing content preserved above

  @pet-management
  Scenario: Retrieve all pets for a specific owner including detailed pet field validation
    Given an existing owner with ID 1
    When I send a GET request to "/api/owners/1/pets"
    Then the response status code should be 200
    And the response should contain only pets belonging to owner ID 1
    And each pet should have a valid ID, name, birth date, and pet type