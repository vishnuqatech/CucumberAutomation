Feature: browser dry run

  Scenario: Verify chrome browser
    Given I launched chrome browser
    And I navigate to "demoqa" application
#    When I quit opened chrome browser
    And I enter my name in toolsqa field
    And I enter my lastanme in field
    And I enter my email id in section
    And I select gender name is male
    And I enter the mobile number in the field
    And I enter the date of birth in the section
#    And I enter the subject of the field

