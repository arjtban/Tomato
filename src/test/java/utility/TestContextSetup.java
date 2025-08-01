package utility;

import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;

public class TestContextSetup {
	public WebDriver driver;
	public PageObjectManager pageObjectManager;
	public TestBase testbase;

	public TestContextSetup() {
		testbase=new TestBase();
		pageObjectManager = new PageObjectManager(testbase.webDriverManager());
	}
}
