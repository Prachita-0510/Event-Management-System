Feature: To validate the Train Booking API endpoints with the given requests

  Scenario: To validate the POST Add Booking request
    Given Enter the base URI and POST Add Booking request
    When Validate the POST response
    Then Log the POST results

  Scenario: To validate the GET Booking By ID request
    Given Enter the base URI and GET Booking By ID request
    When Validate the GET by ID response
    Then Log the GET by ID results

  Scenario: To validate the GET Booking By Class request
    Given Enter the base URI and GET Booking By Class request
    When Validate the GET by Class response
    Then Log the GET by Class results

  Scenario: To validate the GET Booking List request
    Given Enter the base URI and GET Booking List request
    When Validate the GET List response
    Then Log the GET List results

  Scenario: To validate the DELETE Booking By ID request
    Given Enter the base URI and DELETE Booking By ID request
    When Validate the DELETE response
    Then Log the DELETE results
