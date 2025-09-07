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
#Sample Feature Definition Template
@smoke
@Login
Feature: Login
  All scenarios which are specific to login functionality

  Background:
    Given user launches the "Chrome" browser
    And user enters the URL "http://127.0.0.1:5000/ejagruti/tariefdeal/ui/login"

  @login01
  Scenario: Verify login functionality with valid credentials
    Given user is on the tariefdeal login page
    When user enters "ejagruti" in "login_page>>username" textbox 
    #And user captures the value from "login_page>>username" and stores it in variable "username"
    And user enters "Admin@123" in "login_page>>password" textbox    
    #And user captures the value from "login_page>>password" and stores it in variable "password" 
    And user clicks on "login_page>>login_btn"
    #And the displayed variable "username" should be equal to "ejagruti"
    #And the displayed variable "password" should be equal to "Admin@123"
    Then user should see message "Welcome to eJagruti!!!" in "login_page>>welcome_message"

  @login02
  Scenario: Verify login functionality with invalid credentials
    Given user is on the tariefdeal login page
    When user enters "admin" in "login_page>>username" textbox
    #And user captures the value from "login_page>>username" and stores it in variable "username"
    And user enters "admin" in "login_page>>password" textbox
    #And user captures the value from "login_page>>password" and stores it in variable "password"
    And user clicks on "login_page>>login_btn"
    #And the displayed variable "username" should be equal to "admin"
    #And the displayed variable "password" should be equal to "admin"
    Then user should see message "Invalid Username or password. Please try again!!!" in "login_page>>invalid_message"
    
  @login03
  Scenario: Verify login functionality with empty credentials
    Given user is on the tariefdeal login page
    And user clicks on "login_page>>login_btn"
    #And user captures the value from "login_page>>username" and stores it in variable "username"
    #And user captures the value from "login_page>>password" and stores it in variable "password"
    #And the displayed variable "username" should be equal to ""
    #And the displayed variable "password" should be equal to ""
    Then user should see message "Please enter valid username or password!!!" in "login_page>>empty_message"
  	
  	