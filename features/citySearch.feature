Feature: City Search Module

@validCity
  Scenario Outline: Search for a valid city
    Given user opens BookMyShow website and clicks on city search
    When user enters a valid city "<cityname>"
    Then search result should contain "<cityname>"

    Examples:
      | cityname |
      | Pune     |
      | Mumbai   |

@invalidCity
  Scenario Outline: Search for an invalid city and validate error message
    Given user opens BookMyShow website and clicks on city search
    When user enters invalid city "<invalidCityname>"
    Then error message should be visible

    Examples:
      | invalidCityname |
      | gefiekwwd       |
      | atlantis        |

@cityIcon
  Scenario: Selecting city by choosing city icon
    Given user opens BookMyShow website and clicks on city search
    When user selects a city by icon
    Then city selection should be reflected on home page

@viewAllCities
  Scenario: View all cities from dropdown
    Given user opens BookMyShow website and clicks on city search
    When user clicks on view all cities
    Then non popular cities should be available in the list