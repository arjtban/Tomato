package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestBase {
	WebDriver driver;
	
	public WebDriver webDriverManager() {
		if(driver==null) {
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-web-security"); // Prevent browser from overriding URLs
			options.addArguments("--disable-features=IsolateOrigins,site-per-process");
			driver=new ChromeDriver(options);
			driver.manage().deleteAllCookies();
//			driver.get("http://fr.rancelab.com/474");
		}
		return driver;
	}
	public void quitDriver() {
		if(driver!=null) {
			driver.quit();
			driver=null;
		}
	}

}
