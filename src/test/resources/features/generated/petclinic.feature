Feature: Pet Clinic API - Pet Management

  # Existing scenarios preserved above (not shown here)

  @pet @owner @PET_TC_003
  Scenario: Retrieve all pets belonging to a specific owner
    Given an existing owner with ID 1
    When I send a GET request to "/api/owners/1/pets"
    Then the API response status code should be 200
    And the response should contain only pets registered to owner with ID 1
    And each pet in the response should have a valid ID, name, birth date, and pet type