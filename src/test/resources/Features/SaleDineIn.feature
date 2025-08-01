@SkipHooks
@Exclude
Feature: Sale Transactions - Table Booking

Background: User login
  Given Dine-in user is on landing page "http://fr.rancelab.com/456"
  When Dine-in adds the connection "0V7-JP2" and "Bo1"
  Then Dine-in logs in with "adm" and "adm"
    
  @normal_test  
  Scenario: Save a table without a customer
    Given user is on the main page
    When in point of sale
    Then open a table
    And add items
    And do tender
    And leave the table from tender page
    
 @regression
  Scenario: Save a table with a customer
    Given user is on the main page
    When in point of sale
    Then open a table
    Then select a customer
    Then take items and do tender
    Then leave the table from tender page

  Scenario: Add items to a running table
    Given user is on the main page
    When in point of sale
    Then open a saved table
    Then add items
    And save the table from cart

  Scenario: Finish a saved table
    Given user is on the main page
    When in point of sale
    Then open a saved table
    And do tender
    And finish the bill
