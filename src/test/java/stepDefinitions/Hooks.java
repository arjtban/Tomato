package stepDefinitions;

import io.cucumber.java.After;
import utility.TestContextSetup;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import utility.TestContextSetup;


public class Hooks {
	
	TestContextSetup testcontextsetup;
	public Hooks(TestContextSetup testcontextsetup) {
		this.testcontextsetup=testcontextsetup;
	}


	@After
	public void AfterScenario() {
		if(testcontextsetup!=null && testcontextsetup.testbase!=null) {
			 System.out.println("Quitting the browser...");
			 testcontextsetup.testbase.quitDriver();
		}
		else {
			System.out.println("Not quiting browser");
		}
	}

}
