@SkipHooks
@Exclude
Feature: Login to the application

  Scenario Outline: Login with user
    Given User is on application page "<url>"
    When add the connection string under settings- "<rcid>" and "<station>"
    Then login using "<username>" and "<password>"
    And check the output of login success/failure 
    Examples: 
      | url                           | username | password | rcid    | station |
      | http://fr1.rancelab.com/456    | adm      | adm      | WZK-TRH | Bo1  |
      
