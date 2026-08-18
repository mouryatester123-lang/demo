Feature: DemoQA Alerts
  As a user
  I want to interact with DemoQA alerts
  So that I can verify alert behaviors

  Scenario: Perform all alert actions on DemoQA Alerts page
    Given I open the DemoQA homepage
    When I go to the Alerts section
    And I accept the simple alert
    And I accept the timed alert
    And I accept the confirm alert
    And I dismiss the confirm alert
    And I enter "Playwright" into the prompt alert
    Then I should see the prompt result containing "Playwright"
