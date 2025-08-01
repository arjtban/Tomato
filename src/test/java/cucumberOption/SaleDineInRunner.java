package cucumberOption;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/resources/Features/SaleDineIn.feature",
		glue="stepDefinitions",
		monochrome=true,
		dryRun=false,
		plugin= {"pretty","html:target/dine_in_test.html","json:target/dine_in_test.json"},
		tags="@regression"				
		)

public class SaleDineInRunner extends AbstractTestNGCucumberTests {
	
}
