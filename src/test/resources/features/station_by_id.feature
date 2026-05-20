
Feature: OS Net Stations - Single Station Endpoint

  As a consumer of the OS Net API
  I want to retrieve details for a specific GPS station
  So that I can use its precise coordinates for positioning

  Background:
    Given the OS Net API is available


  Scenario: GET /stations/{stationId} returns HTTP 200 for a known station
    Given a known station ID "ABEP"
    When I request details for that station
    Then the response status code should be 200

  Scenario: GET /stations/{stationId} returns HTTP 404 for an unknown station
    Given an unknown station ID "ZZZZ"
    When I request details for that station
    Then the response status code should be 404


  Scenario: The returned station ID matches the requested ID
    Given a known station ID "ABEP"
    When I request details for that station
    Then the response stationId should equal "ABEP"

  Scenario: The returned station has a non-blank stationName
    Given a known station ID "ABEP"
    When I request details for that station
    Then the response should contain a non-blank "stationName"

  Scenario: Single station response contains all required coordinate fields
    Given a known station ID "ABEP"
    When I request details for that station
    Then the station response should contain the coordinate fields:
      | field    |
      | ETRS89_X |
      | ETRS89_Y |
      | ETRS89_Z |
      | ETRS89_H |
      | OSGB36_E |
      | OSGB36_N |
      | ortho_h  |
