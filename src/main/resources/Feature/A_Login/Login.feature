Feature:  login functionality

  Scenario: verify the login functionality with valid credential
    Given I launched browser
    Given I navigate to orange hrm login page
    When I enter username as "Admin" in username field
    And  I enter password as "admin123" in password field
    And  I click on login button field
    Then I verify title as "OrangeHRM" of orange hrm home page
    And I quit opened browser





