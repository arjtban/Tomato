package cucumberOption;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/Features/Login.feature", 
		glue = "stepDefinitions", 
		monochrome = true, 
		dryRun = false,
		plugin= {"pretty","html:target/login_test_log.html","json:target/login_test.json"}
		)
public class LoginRunner extends AbstractTestNGCucumberTests {
	

}
