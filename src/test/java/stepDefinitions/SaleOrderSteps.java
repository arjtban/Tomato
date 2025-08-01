package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PageObjectManager;
import pageObjects.PageObjectSaleOrder;
import utility.TestContextSetup;

public class SaleOrderSteps {
	

	TestContextSetup testcontextsetup;
	PageObjectSaleOrder so;
	PageObjectManager pom1;
	LoginSteps lg;
	
	public SaleOrderSteps(TestContextSetup testcontextsetup) {
		this.testcontextsetup = testcontextsetup;

		// Use the same PageObjectManager already created in TestContextSetup
		pom1 = testcontextsetup.pageObjectManager;

		// Get the page object for Sale Order
		so = pom1.getPageObject_SO();

		// Use existing login step (dependency injection)
		lg = new LoginSteps(testcontextsetup);
	
	}
	
	@Given("user on landing page {string}")
	public void user_on_landing_page(String url) {	
		so.getUrl(url);
	}

	@When("add the connection values {string} and {string}")
	public void add_the_connection_values_and(String string1, String string2) throws IOException {
		lg.in_setting_page_add_the_connection_properties(string1, string2);
		
	}

	@Then("login with username {string} and password {string}")
	public void login_with_username_and_password(String string, String string2) throws IOException {
	    lg.login_with(string, string2);
	}

	@Given("user on sale order page")
	public void user_on_sale_order_page() {
		so.click_sale_icon();
		so.click_sale_order_icon();
	}

	@When("add a single item to cart")
	public void add_a_single_item_to_cart() {
		so.click_add_item_buttons();
	}

	@Then("go to next page")
	public void go_to_next_page() {
		so.click_next();
	}

	@Then("add a customer")
	public void add_a_customer() {
		so.add_customer();
	}

	@Then("place order")
	public void place_order() {
		so.place_order();
	}
}