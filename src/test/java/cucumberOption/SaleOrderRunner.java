package cucumberOption;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/resources/Features/SaleOrder.feature",
		glue="stepDefinitions",
		monochrome=true,
		dryRun=false,
		plugin= {"pretty","html:target/sale_order_test.html","json:target/sale_order_test.json"}
		)

public class SaleOrderRunner extends AbstractTestNGCucumberTests{
	
}

