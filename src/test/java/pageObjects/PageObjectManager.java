package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	public PageObjectSaleOrder pso;
	public WebDriver driver;
	
	public	PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}
	
	public PageObjectSaleOrder getPageObject_SO() {
		pso=new PageObjectSaleOrder(driver);
		return pso;
	}
}