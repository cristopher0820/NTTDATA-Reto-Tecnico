Feature: PetStore API automation tests

Background:
    * url 'https://petstore.swagger.io/v2'

Scenario: Add a new pet to the store
    Given path 'pet'
    And request
    """
    {
      "id": 1001,
      "name": "Rocky",
      "status": "available"
    }
    """
    When method post
    Then status 200
    And match response.name == 'Rocky'
    And match response.status == 'available'

Scenario: Get pet by ID
    Given path 'pet', 1001
    When method get
    Then status 200
    And match response.id == 1001
    And match response.name == 'Rocky'

Scenario: Update pet name and status to sold
    Given path 'pet'
    And request
    """
    {
      "id": 1001,
      "name": "RockyUpdated",
      "status": "sold"
    }
    """
    When method put
    Then status 200
    And match response.name == 'RockyUpdated'
    And match response.status == 'sold'

Scenario: Find pet by status sold
    Given path 'pet/findByStatus'
    And param status = 'sold'
    When method get
    Then status 200
    And match response[*].status contains 'sold'
