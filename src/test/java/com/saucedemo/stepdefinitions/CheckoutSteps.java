
package com.saucedemo.stepdefinitions;

// Objective: Implement Cucumber step definitions for the complete SauceDemo shopping and checkout workflow.

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.saucedemo.driver.DriverFactory;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutOverviewPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckoutSteps {

	private LoginPage loginPage;
	private ProductsPage productsPage;
	private CartPage cartPage;
	private CheckoutPage checkoutPage;
	private CheckoutOverviewPage overviewPage;
	private CheckoutCompletePage completePage;

	// Launch SauceDemo application
	@Given("the user launches the SauceDemo application")
	public void launchSauceDemoApplication() {

		WebDriver driver = DriverFactory.getDriver();

		Assert.assertNotNull(driver, "WebDriver was not initialized");

		Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "SauceDemo application was not launched");

		loginPage = new LoginPage();
	}

	// Login with valid credentials
	@When("the user logs in with valid credentials")
	public void loginWithValidCredentials() {

		loginPage.login("standard_user", "secret_sauce");

		productsPage = new ProductsPage();

		Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page was not displayed after login");
	}

	// Add Sauce Labs Backpack to cart
	@When("the user adds Sauce Labs Backpack to the cart")
	public void addBackpackToCart() {

		productsPage.addBackpackToCart();

		Assert.assertTrue(productsPage.isCartBadgeDisplayed(), "Shopping cart badge was not displayed");
	}

	// Navigate to shopping cart
	@When("the user navigates to the shopping cart")
	public void navigateToShoppingCart() {

		productsPage.clickCartIcon();

		cartPage = new CartPage();

		Assert.assertTrue(cartPage.isCartPageDisplayed(), "Shopping cart page was not displayed");

		Assert.assertTrue(cartPage.isCartItemDisplayed(), "Backpack was not displayed in shopping cart");
	}

	// Proceed to checkout
	@When("the user proceeds to checkout")
	public void proceedToCheckout() {

		// Correct method name from Eclipse quick fix
		cartPage.clickCheckout();

		checkoutPage = new CheckoutPage();

		Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(), "Checkout information page was not displayed");
	}

	// Enter customer information
	@When("the user enters customer information")
	public void enterCustomerInformation() {

		checkoutPage.enterCustomerDetails("John", "Smith", "600001");
	}

	// Continue to checkout overview
	@When("the user continues to checkout overview")
	public void continueToCheckoutOverview() {

		WebDriver driver = DriverFactory.getDriver();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Click Continue
		checkoutPage.clickContinue();

		// Wait for overview navigation or validation error
		wait.until(d -> d.getCurrentUrl().contains("checkout-step-two.html")
				|| !d.findElements(By.cssSelector("[data-test='error']")).isEmpty());

		// Check validation errors
		List<WebElement> errors = driver.findElements(By.cssSelector("[data-test='error']"));

		if (!errors.isEmpty()) {

			Assert.fail("Checkout validation error: " + errors.get(0).getText());
		}

		// Initialize overview page
		overviewPage = new CheckoutOverviewPage();

		// Verify overview page
		Assert.assertTrue(overviewPage.isOverviewPageDisplayed(),
				"Checkout overview page was not displayed. " + "Current URL: " + driver.getCurrentUrl());
	}

	// Complete the order
	@When("the user completes the order")
	public void completeOrder() {

		Assert.assertNotNull(overviewPage, "Checkout overview page was not initialized");

		Assert.assertTrue(overviewPage.isProductDisplayed(), "Product was not displayed in checkout overview");

		// Finish order
		overviewPage.clickFinish();

		completePage = new CheckoutCompletePage();

		Assert.assertTrue(completePage.isCheckoutCompletePageDisplayed(), "Checkout completion page was not displayed");
	}

	// Verify order confirmation message
	@Then("the order confirmation message should be displayed")
	public void verifyOrderConfirmationMessage() {

		Assert.assertNotNull(completePage, "Checkout completion page was not initialized");

		// Verify complete header
		Assert.assertTrue(completePage.isOrderSuccessful(), "Thank you for your order message was not displayed");

		// Verify completion message
		Assert.assertEquals(completePage.getConfirmationMessage(),
				"Your order has been dispatched, and will arrive just as fast as the pony can get there!",
				"Order confirmation message does not match");
	}

	// Verify successful checkout
	@Then("the checkout should be completed successfully")
	public void verifyCheckoutSuccess() {

		Assert.assertTrue(completePage.isOrderSuccessful(), "Order completion was unsuccessful");
	}
}
