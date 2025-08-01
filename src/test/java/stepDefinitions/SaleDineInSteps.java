package stepDefinitions;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import test_resource.PropertyTest;
import utility.TestContextSetup;

public class SaleDineInSteps {

	TestContextSetup dependency02;

	public SaleDineInSteps(TestContextSetup dependency02) {
		this.dependency02 = dependency02;
		if(dependency02.driver==null) {
			System.out.println("Launching fresh WebDriver for Dine-In scenario...");
			dependency02.driver=dependency02.testbase.webDriverManager();
		}
		dependency02.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dependency02.driver.manage().window().maximize();
	}

	@Given("Dine-in user is on landing page {string}")
	public void dinein_user_on_landing_page(String url) throws IOException {

		dependency02.driver.get(url);
	
	}

	@When("Dine-in adds the connection {string} and {string}")
	public void dinein_adds_connection(String rcid, String station) throws IOException {
		System.out.println("connections  for Dine-In scenario...");

		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("setting_icon_xpath"))).click();
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("sub_setting"))).click();
//		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("setting_icon_xpath"))).click();
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("service_address_id"))).clear();
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("service_address_id"))).sendKeys(rcid);
		WebElement selectElement = dependency02.driver
				.findElement(By.cssSelector(PropertyTest.getORvalue("station_selection_dropdown_class")));
		selectElement.click();
		Actions actions = new Actions(dependency02.driver);
		actions.sendKeys(selectElement, Keys.chord(Keys.UP, Keys.UP, Keys.ENTER)).build().perform();
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("Setting_submit_id"))).click();
	}

	@Then("Dine-in logs in with {string} and {string}")
	public void dinein_login_with(String username, String password) throws IOException {
		System.out.println("Logging in for Dine-In scenario...");
		WebElement username1 = dependency02.driver
				.findElement(By.cssSelector(PropertyTest.getORvalue("username_cssselector_id")));
		username1.clear();
		username1.sendKeys(username);
		WebElement password1 = dependency02.driver
				.findElement(By.cssSelector(PropertyTest.getORvalue("user_password_cssselector_id")));
		password1.clear();
		password1.sendKeys(password);
		dependency02.driver.findElement(By.cssSelector(PropertyTest.getORvalue("login_btn_cssselector_id"))).click();
	}

	@Given("user is on the main page")
	public void user_is_on_the_main_page() throws IOException {
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("sale_icon_xpath"))).click();
	}

	@When("in point of sale")
	public void in_point_of_sale() throws IOException {
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("point_of_sale_xpath_text"))).click();
	}

	@Then("open a table")
	public void open_a_table() throws IOException {
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_Select_table6"))).click();
	}

	@Then("add items")
	public void add_items() throws IOException {
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_select_subgroup_aperitifs"))).click();
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_select_item_pernod"))).click();
	}

	@Then("do tender")
	public void do_tender() throws IOException {
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("id_select_more_btn"))).click();
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_select_tender_btn"))).click();
	}

	@Then("leave the table from tender page")
	public void leave_the_table_from_tender_page() throws IOException {
		
		WebDriverWait wait1=new WebDriverWait(dependency02.driver,Duration.ofSeconds(15));
		wait1.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("\td")));		
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("Id_select_leave_btn_at_tender_page"))).click();
		dependency02.driver.close();
	}

	@Then("select a customer")
	public void select_a_customer() throws IOException {
		
		WebDriverWait wait2=new WebDriverWait(dependency02.driver,Duration.ofSeconds(20));
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("id_isPromptToSelectCustomerOnStart"))).getAttribute("id");
		wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(PropertyTest.getORvalue("xpath_select_more_in_cart"))));

		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_select_more_in_cart"))).click();
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_select_customer_btn"))).click();
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("id_select_customer_name_field")))
				.sendKeys("Ana Trujillo");
		
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("id_select_ok_btn_search_customer"))).click();
//		dependency02.driver
//				.findElement(By.xpath(PropertyTest.getORvalue("Xpath_select_customer_from_list_ana_trujillo"))).click();

		try {
		    WebDriverWait wait = new WebDriverWait(dependency02.driver, Duration.ofSeconds(5));
		    WebElement customerElement = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath(PropertyTest.getORvalue("Xpath_select_customer_from_list_ana_trujillo"))
		    ));

		    if (customerElement.isDisplayed()) {
		        customerElement.click();
		        System.out.println("Customer selected successfully.");
		    }
		} catch (Exception e) {
		    System.out.println("Customer selection element not found. Skipping selection.");
		   
		}
	}

	@Then("take items and do tender")
	public void take_items_and_do_tender() throws IOException {
		add_items();
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("id_select_more_btn"))).click();
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_select_tender_btn"))).click();
	}

	@Then("open a saved table")
	public void open_a_saved_table() throws IOException {
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_Select_table6"))).click();

	}

	@Then("save the table from cart")
	public void save() throws IOException {
		dependency02.driver.findElement(By.id(PropertyTest.getORvalue("Id_select_save_btn_at_item_selection_page")))
				.click();
		dependency02.driver.close();

	}

	@Then("finish the bill")
	public void finish_the_bill() throws IOException {
		dependency02.driver.findElement(By.xpath(PropertyTest.getORvalue("xpath_select_finish_btn_at_tender_page")))
				.click();
		dependency02.driver.close();
	}

}
