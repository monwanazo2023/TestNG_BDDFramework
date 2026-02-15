Feature: Compare weather forecasts
  As a weather analyst
  I want to compare high temperatures between AccuWeather and WeatherSA
  So that I can verify consistency across providers

  Scenario Outline: Compare high temperatures for a city
    Given I open AccuWeather
    And I search AccuWeather for "<city>"
    When I retrieve the high temperature from AccuWeather
    And I open WeatherSA
    And I search WeatherSA for "<city>"
    And I retrieve the high temperature from WeatherSA
    Then the high temperatures should match

    Examples:
      | city      |
      | Pretoria  |
#      | Cape Town |
#      | Durban    |

