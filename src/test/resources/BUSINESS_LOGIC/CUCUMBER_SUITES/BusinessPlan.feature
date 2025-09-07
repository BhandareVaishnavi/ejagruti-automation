#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more     Given,  When,  Then steps
#Scenario Outline: List of steps for data-driven as an Examples   And <placeholder>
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
@BusinessPlanCalculator
Feature: Business Revenue Plan functionality
  As a business user,
  I want to input monthly revenue And calculate Actual Quarter Revenue, MoM (%), And QoQ (%)
  So that I can analyze business performance across time periods

Background:
  Given user launches the "Chrome" browser
  And user enters the URL "http://127.0.0.1:5000/ejagruti/tariefdeal/ui/login"

	@business01
	Scenario: Verify Business Plan revenue calculation And analytics with displayed values
  Given user is on the tariefdeal login page
  When user enters "ejagruti" in "login_page>>username" textbox
  And user enters "Admin@123" in "login_page>>password" textbox
  And user clicks on "login_page>>login_btn"
  Then user should see message "Welcome to eJagruti!!!" in "login_page>>welcome_message"
  And user hovers over the "businessplan_page>>task_menu" menu
  And user clicks on "businessplan_page>>businessplan_link"
  #Then user should land on the "businessplan_page>>businessplan_heading" page with heading "Business Plan"

	# Monthly Revenue Input
  And user enters "20000" in "businessplan_page>>revenue_fields>>apr" textbox
  And user enters "21000" in "businessplan_page>>revenue_fields>>may" textbox
  And user enters "22000" in "businessplan_page>>revenue_fields>>jun" textbox
  And user enters "23000" in "businessplan_page>>revenue_fields>>jul" textbox
  And user enters "24000" in "businessplan_page>>revenue_fields>>aug" textbox
  And user enters "25000" in "businessplan_page>>revenue_fields>>sep" textbox
  And user enters "26000" in "businessplan_page>>revenue_fields>>oct" textbox
  And user enters "27000" in "businessplan_page>>revenue_fields>>nov" textbox
  And user enters "28000" in "businessplan_page>>revenue_fields>>dec" textbox
  And user enters "29000" in "businessplan_page>>revenue_fields>>jan" textbox
  And user enters "30000" in "businessplan_page>>revenue_fields>>feb" textbox
  And user enters "31000" in "businessplan_page>>revenue_fields>>mar" textbox

  And user clicks on "businessplan_page>>calculate_btn"
  
	# Quarterly Revenue Capture
  And user captures the value from "businessplan_page>>quarter_revenue>>q1" and stores it in variable "q1Revenue"
  And user captures the value from "businessplan_page>>quarter_revenue>>q2" and stores it in variable "q2Revenue"
  And user captures the value from "businessplan_page>>quarter_revenue>>q3" and stores it in variable "q3Revenue"
  And user captures the value from "businessplan_page>>quarter_revenue>>q4" and stores it in variable "q4Revenue"

	# Quarterly Revenue Assertions
  And the displayed variable "q1Revenue" should be equal to "63000"
  And the displayed variable "q2Revenue" should be equal to "72000"
  And the displayed variable "q3Revenue" should be equal to "81000"
  And the displayed variable "q4Revenue" should be equal to "90000"

	# QoQ Capture
  And user captures the value from "businessplan_page>>quarter_qoq>>q1" and stores it in variable "q1QoQ"
  And user captures the value from "businessplan_page>>quarter_qoq>>q2" and stores it in variable "q2QoQ"
  And user captures the value from "businessplan_page>>quarter_qoq>>q3" and stores it in variable "q3QoQ"
  And user captures the value from "businessplan_page>>quarter_qoq>>q4" and stores it in variable "q4QoQ"

	# QoQ Assertions
  And the displayed variable "q1QoQ" should be equal to "-37.000"
  And the displayed variable "q2QoQ" should be equal to "-85.600"
  And the displayed variable "q3QoQ" should be equal to "-88.429"
  And the displayed variable "q4QoQ" should be equal to "-2.5000"

	# MoM Capture
  And user captures the value from "businessplan_page>>month_mom>>apr" and stores it in variable "momApr"
  And user captures the value from "businessplan_page>>month_mom>>may" and stores it in variable "momMay"
  And user captures the value from "businessplan_page>>month_mom>>jun" and stores it in variable "momJun"
  And user captures the value from "businessplan_page>>month_mom>>jul" and stores it in variable "momJul"
  And user captures the value from "businessplan_page>>month_mom>>aug" and stores it in variable "momAug"
  And user captures the value from "businessplan_page>>month_mom>>sep" and stores it in variable "momSep"
  And user captures the value from "businessplan_page>>month_mom>>oct" and stores it in variable "momOct"
  And user captures the value from "businessplan_page>>month_mom>>nov" and stores it in variable "momNov"
  And user captures the value from "businessplan_page>>month_mom>>dec" and stores it in variable "momDec"
  And user captures the value from "businessplan_page>>month_mom>>jan" and stores it in variable "momJan"
  And user captures the value from "businessplan_page>>month_mom>>feb" and stores it in variable "momFeb"
  And user captures the value from "businessplan_page>>month_mom>>mar" and stores it in variable "momMar"
	
	# MoM Assertions
  And the displayed variable "momApr" should be equal to "100.00"
  And the displayed variable "momMay" should be equal to "-47.500"
  And the displayed variable "momJun" should be equal to "-56.000"
  And the displayed variable "momJul" should be equal to "-77.000"
  And the displayed variable "momAug" should be equal to "-84.000"
  And the displayed variable "momSep" should be equal to "-90.000"
  And the displayed variable "momOct" should be equal to "-91.333"
  And the displayed variable "momNov" should be equal to "-86.500"
  And the displayed variable "momDec" should be equal to "-86.000"
  And the displayed variable "momJan" should be equal to "-80.667"
  And the displayed variable "momFeb" should be equal to "-80.000"
  And the displayed variable "momMar" should be equal to "-69.000"
    