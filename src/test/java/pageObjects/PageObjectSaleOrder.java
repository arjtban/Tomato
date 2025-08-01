package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.TestContextSetup;

public class PageObjectSaleOrder {
	public WebDriver driver;
	TestContextSetup tsctx;
	
	public PageObjectSaleOrder(WebDriver driver) {
		this.driver=driver;
	}

	

	
	
	
	By sale_icon = By.xpath("//img[@src='img/menu-image/rl-sale-icon.png']");
	By sale_order_icon = By.xpath("//span[text()='Order']");
//	By add_item_buttons = By.xpath("//div[@class='inc button']");
	By add_item_buttons1= By.xpath("//div[contains(@class, 'inc') and contains(@class, 'button')]");
	By add_item_buttons=  By.xpath("//*[@id=\"food-cnt-holderNoneNone0003\"]/div[2]/div/div[2]");
	By add_mobile_in_sale_order=By.xpath("//input[@id='customerMobile']");
	By click_ok_in_cust_select_popup_in_sale_order=By.xpath("//*[@id='customersearch']/form/div[4]/a");
	By next_btn = By.xpath("//a[@class='placeOrder-btn ui-link']");
	By select_customer = By.xpath("//a[@href='#customersearch']");
	By selectCustomerById=By.id("customersearch");
	By place_order_btn = By.xpath("//a[@ng-click='PlaceOrderReview()']");

	By customerMobileInSaleOrder=By.id("customerMobile");
	By OkInCustomerSelectionPopUpInSaleOrder=By.xpath(".//a[text()='OK']");
	By selectFirstOptionInCustomerListInSaleOrder=By.xpath("//*[@id=\'customernamelist\']/div/p");
	
	public void getUrl(String str) {
		driver.get(str);
	}
	
	public void click_sale_icon() {
		driver.findElement(sale_icon).click();
	}

	public void click_sale_order_icon() {
		driver.findElement(sale_order_icon).click();
	}


	public void click_add_item_buttons() {

	    List<WebElement> buttons = driver.findElements(add_item_buttons);
	    for(WebElement button:buttons) {
	    	System.out.println("Button size: " + button.getSize());
	    	System.out.println("Button location: " + button.getLocation());
	    	System.out.println("Opacity: " + button.getCssValue("opacity"));
	    	System.out.println("Pointer-events: " + button.getCssValue("pointer-events"));
	    }
	    for (WebElement btn : buttons) {
	        if (btn.isDisplayed() && btn.isEnabled()) {
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
	            System.out.println("Clicked add button via JS");
	            break;
	        }
	    }
	}
	public void add_customer() {
		driver.findElement(select_customer).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(selectCustomerById));


		popup.findElement(customerMobileInSaleOrder).click();
		popup.findElement(customerMobileInSaleOrder).sendKeys("6290814393");

		popup.findElement(OkInCustomerSelectionPopUpInSaleOrder).click();
		popup.findElement(selectFirstOptionInCustomerListInSaleOrder).click();

	}
	public void click_next() {
		driver.findElement(next_btn).click();
	}


	public void place_order() {
		driver.findElement(place_order_btn).click();
	}

}
