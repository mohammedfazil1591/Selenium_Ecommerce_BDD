
Feature: Amazon product search and validation

  @search
  Scenario Outline: Search a product, filter by brand, and validate product details
    Given I am on the Amazon home page
    When I search for "<query>"
    And I filter results by brand "<brand>"
    And I open the first product in the results
    Then the product title should contain the listing name

    Examples:
      | query  | brand |
      | laptop | HP    |
