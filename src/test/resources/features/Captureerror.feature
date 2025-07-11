Feature: Get Screenshot of Error
  Scenario Outline:Fill the form with atleast one invalid details
    Given Website is opened
    When User scrolls to bottom of the page
    And clicks for Enterprise
    Then User scroll until the form is visible
    And Enter details from Excel row <RowNumber>
    And capture the screenshot
    Examples:
      | RowNumber |
      | 1         |

