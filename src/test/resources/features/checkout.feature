@Regression @Checkout
Feature: SauceDemo Shopping and Checkout

  As a registered SauceDemo user
  I want to purchase a product
  So that I can verify the complete checkout workflow

  Background:
    Given the user launches the SauceDemo application

  @Smoke @Positive
  Scenario: Successfully complete product checkout

    When the user logs in with valid credentials
    And the user adds Sauce Labs Backpack to the cart
    And the user navigates to the shopping cart
    And the user proceeds to checkout
    And the user enters customer information
    And the user continues to checkout overview
    And the user completes the order

    Then the order confirmation message should be displayed
    And the checkout should be completed successfully
