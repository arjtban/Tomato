package stepDefinitions;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import test_resource.PropertyTest;
import utility.TestContextSetup;

public class LoginSteps {

	TestContextSetup dependency01;
	
	public LoginSteps(TestContextSetup dependency01) {
		this.dependency01 = dependency01;
		if(dependency01.driver==null) {
			System.out.println("Launching fresh WebDriver for LoginSteps scenario...");
			dependency01.driver = dependency01.testbase.webDriverManager();
		}
	}

	@Given("User is on application page {string}")
	public void user_is_on_landing_page(String url) {
		dependency01.driver.get(url);
	}

	@When("add the connection string under settings- {string} and {string}")
	public void in_setting_page_add_the_connection_properties(String rcid, String station) throws IOException {
		System.out.println("Setting connections for logging in scenario...");
		dependency01.driver.manage().window().maximize();
		dependency01.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dependency01.driver.findElement(By.xpath(PropertyTest.getORvalue("setting_icon_xpath"))).click();
		dependency01.driver.findElement(By.xpath(PropertyTest.getORvalue("sub_setting"))).click();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		dependency01.driver.findElement(By.id(PropertyTest.getORvalue("service_address_id"))).clear();
		dependency01.driver.findElement(By.id(PropertyTest.getORvalue("service_address_id"))).sendKeys(rcid);
		dependency01.driver.findElement(By.xpath("//*[@id=\'divSettingPopup\']/label[2]")).click();

		// Station selection from the Station drop down box
		WebElement selectElement = dependency01.driver
				.findElement(By.cssSelector(PropertyTest.getORvalue("station_selection_dropdown_class")));
		// System.out.println(selectElement.getText());

		selectElement.click();
		Actions actions = new Actions(dependency01.driver);
		actions.sendKeys(selectElement, Keys.chord(Keys.UP, Keys.UP, Keys.ENTER)).build().perform();
		dependency01.driver.findElement(By.id(PropertyTest.getORvalue("Setting_submit_id"))).click();

	}

	@Then("login using {string} and {string}")
	public void login_with(String username, String password) throws IOException {

		WebElement username1 = dependency01.driver
				.findElement(By.cssSelector(PropertyTest.getORvalue("username_cssselector_id")));
		username1.clear();
		username1.sendKeys(username);
		WebElement password1 = dependency01.driver
				.findElement(By.cssSelector(PropertyTest.getORvalue("user_password_cssselector_id")));
		password1.clear();
		password1.sendKeys(password);
		dependency01.driver.findElement(By.cssSelector(PropertyTest.getORvalue("login_btn_cssselector_id"))).click();
	}

	@Then("check the output of login success\\/failure")
	public void check_the_result_login_success_failure() {
		boolean isElementAvailable = false;

		try {

			dependency01.driver.findElement(By.xpath(PropertyTest.getORvalue("login_success_indicator_xpath")));
			isElementAvailable = true; 
		} catch (NoSuchElementException e) {

			isElementAvailable = false;
		} catch (Exception e) {

			System.err.println("An error occurred while checking the login result: " + e.getMessage());
		}

		if (isElementAvailable) {
			System.out.println("Login was successful: Success indicator element is available.");
		} else {
			System.err.println("Login failed: Success indicator element is not available.");
		}
	}

}
