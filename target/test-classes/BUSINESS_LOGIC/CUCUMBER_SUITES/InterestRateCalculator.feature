#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)  
#""
## (Comments)
#Sample Feature Definition Template@smoke
@smoke
@CompoundInterestRateCalculator
Feature: Compound Interest Rate Calculator functionality
  As an eJagruti user, I want to perform the interest rate calculation

  Background:
    Given user launches the "Chrome" browser
    And user enters the URL "http://127.0.0.1:5000/ejagruti/tariefdeal/ui/login"

  @calculator01
  Scenario: Verify Compound Interest Rate Calculator with static inputs
    Given user is on the tariefdeal login page
    When user enters "ejagruti" in "login_page>>username" textbox
    And user enters "Admin@123" in "login_page>>password" textbox
    And user clicks on "login_page>>login_btn"
    Then user should see message "Welcome to eJagruti!!!" in "login_page>>welcome_message"
    And user hovers over the "calculator_page>>task_menu" menu
    And user clicks on "calculator_page>>calculator_link" 
    Then user should land on the "calculator_page>>calculator_heading" page with heading "COMPOUND INTEREST CALCUALTOR" 
    And user enters "100" in "calculator_page>>loan_amount" textbox
    And user enters "12" in "calculator_page>>interest_rate" textbox
    And user enters "1" in "calculator_page>>loan_period" textbox
    And user clicks on "calculator_page>>calculate_btn"
    #And user waits until the "calculator_page>>processing_message" message disappears
    And user captures the value from "calculator_page>>interest_amount" and stores it in variable "interestAmount"
    And user captures the value from "calculator_page>>total_amount" and stores it in variable "totalAmount"
    And the displayed variable "interestAmount" should be equal to "120"
    And the displayed variable "totalAmount" should be equal to "112"

