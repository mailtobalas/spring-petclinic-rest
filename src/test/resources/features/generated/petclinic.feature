Feature: Pet Management

  # Existing scenarios preserved above

  Scenario: Retrieve all pets for a specific owner
    Given an existing owner with ID 1
    When I send a GET request to "/api/owners/1/pets"
    Then the response status code should be 200
    And the response should contain pets belonging only to owner with ID 1
    And each pet should have a valid ID, name, birth date, and pet type