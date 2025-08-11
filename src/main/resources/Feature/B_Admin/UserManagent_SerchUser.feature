Feature: Search Functionality on admin user management

  Background:
    Given I launched browser
    And I navigate to orange hrm login page
    When I login into OrangHrm application


  Scenario: Login OrangeHRm page and search for admin and user management
    Then I verify the Admin Button in OrangeHRM  page
    And I quit opened browser


    Scenario: Login OrangeHRm page Functionality with user management
      And I click link on Admin section
      Then I verify the User Management button in   page
      And I quit opened browser

      Scenario: functionality of the system user
        And I click link on Admin section
        And  I enter the username of system field
        And I quit opened browser

#        Scenario: functionality with User Role field
#          And I click on  select element on OrangeHRM home page
#          And I click on admin field
#          And I quit opened browser

     Scenario:  functionality with Employee Information modules
        And I click on PIM Section
        And I  click on enter Username In PIM Employee Information section and fill it
        And I enter a Employee Id Number In field
#       And I click on Employee Status
#       And I click on select field On page
        And I click on include field
        And I click On Employee Field In Include section
        And I quit opened browser








