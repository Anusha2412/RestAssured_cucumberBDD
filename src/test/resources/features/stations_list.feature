
Feature: OS Net Stations - List Endpoint

  As a consumer of the OS Net API
  I want to retrieve a list of GPS stations
  So that I can use their coordinates and metadata for positioning services

  Background:
    Given the OS Net API is available

@smoke
  Scenario: GET /stations returns HTTP 200
    When I request the list of all stations
    Then the response status code should be 200
    Then the response body should be a non-empty JSON array
    Then every station in the list should have a non-blank "stationId"

@regression
 # Scenario: GET /stations returns a non-empty JSON array
   # When I request the list of all stations
    #Then the response body should be a non-empty JSON array

  #Scenario: Each station in the list contains the mandatory identifier field
   # When I request the list of all stations
   #Then every station in the list should have a non-blank "stationId"


  Scenario: Each station contains required coordinate fields
    When I request the list of all stations
    Then every station should contain the mandatory coordinate fields:
      | field    |
      | ETRS89_X |
      | ETRS89_Y |
      | ETRS89_Z |
      | ETRS89_H |
      | OSGB36_E |
      | OSGB36_N |
