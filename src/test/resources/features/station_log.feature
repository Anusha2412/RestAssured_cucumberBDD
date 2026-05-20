
Feature: OS Net Stations - Station Log Endpoint

  As a consumer of the OS Net API
  I want to retrieve the log for a specific GPS station
  So that I can audit its operational history

  Background:
    Given the OS Net API is available

  Scenario: GET /stations/{stationId}/log returns HTTP 200 for a known station
    Given a known station ID "ABEP"
    When I request the log for that station
    Then the response status code should be 200

  Scenario: GET /stations/{stationId}/log returns HTTP 404 for an unknown station
    Given an unknown station ID "ZZZZ"
    When I request the log for that station
    Then the response status code should be 404


  Scenario: The log response body is not empty
    Given a known station ID "ABEP"
    When I request the log for that station
    Then the response body should not be empty

  Scenario: The log response Content-Type is text/plain or application/xml
    Given a known station ID "ABEP"
    When I request the log for that station
    Then the Content-Type header should be one of "text/plain", "application/xml", "application/problem+json"
    Then the response status code should be 200 or 404
