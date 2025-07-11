Feature: Identify Courses
  Scenario: find the courses
    Given website is opened
    When user enters "web development"
    And click search button
    Then Extract course details of top 2
    And Extract and display all the languages and levels
