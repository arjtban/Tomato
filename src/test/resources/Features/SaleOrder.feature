Feature: Sale order transaction

  Background: Login
    Given user on landing page "http://fr1.rancelab.com/491"
    When add the connection values "0V7-JP2" and "Bo1"
    Then login with username "adm" and password "adm"

  Scenario: place an order with single item
    Given user on sale order page
    When add a single item to cart
    Then go to next page
    Then add a customer
    And place order