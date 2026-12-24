Feature: End-to-End E-Commerce Shopping and API Validation

  Background:
    Given the user launches the e-commerce application

  @Smoke @UI
  Scenario: Complete E2E Order Placement from Login to Payment Confirmation
    When the user logs in with valid credentials from config
    And the user searches and adds "Blue Top" to the cart
    Then the product "Blue Top" with price "Rs. 500" should be visible in the cart
    When the user proceeds to checkout and completes card payment
    Then the order confirmation message "ORDER PLACED!" should be displayed

  @Regression @API
  Scenario Outline: Verify product search via RestAssured API
    When the user searches for "<productName>" using the Products API
    Then the API response should return matching product "<expectedProduct>"

    Examples:

      | productName | expectedProduct                      |
      | phone       | Apple AirPods Max Silver             |
      | laptop      | Apple MacBook Pro 14 Inch Space Grey |

  @Smoke @UI
  Scenario: Complete E2E Order Placement from Login to Payment Confirmation
    When the user logs in with valid credentials from config
    And the user searches and adds "Blue Top" to the cart
    Then the product "Blue Top" with price "Rs. 500" should be visible in the cart
    When the user proceeds to checkout and completes card payment
    Then the order confirmation message "ORDER PLACED!" should be displayed
    And the order status in the backend SQL database is verified
#Feature: End-to-End E-Commerce Shopping and API Validation
#
#  Background:
#    Given the user launches the e-commerce application
#
#  @Smoke @UI
#  Scenario: Search a product and verify it in the shopping cart
#    When the user searches and adds "Blue Top" to the cart
#    Then the product "Blue Top" should be visible in the cart
#
#  @Regression @API
#  Scenario Outline: Verify product search via RestAssured API
#    When the user searches for "<productName>" using the Products API
#    Then the API response should return matching product "<expectedProduct>"
#
#
#
#    Examples:
#
#      | productName | expectedProduct                      |
#      | phone       | Apple AirPods Max Silver             |
#      | laptop      | Apple MacBook Pro 14 Inch Space Grey |
#
