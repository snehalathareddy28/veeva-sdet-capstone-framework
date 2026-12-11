@REQ-101 @Regression
Feature: Enterprise Role-Based Access and Workflow Approval

  Background:
    Given the user launches the application portal

  @Smoke @Positive
  Scenario: Valid Admin login and dashboard verification
    When the user logs in with username "Admin" and password "admin123"
    Then the user should be navigated to the Dashboard page

  @Negative
  Scenario Outline: Invalid login attempts show proper error validation
    When the user logs in with username "<username>" and password "<password>"
    Then an authentication error message "<errorMessage>" should be displayed

    Examples:

      | username | password | errorMessage        |
      | Admin    | wrong123 | Invalid credentials |
      | fakeuser | admin123 | Invalid credentials |
