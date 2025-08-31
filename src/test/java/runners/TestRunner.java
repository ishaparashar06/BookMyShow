package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "features",
		glue = {"stepDefinitions", "hooks"},
		plugin = {"pretty", "html:reports/html-report.html","json:reports/json-report.json"},
		monochrome = true
		)
public class TestRunner extends AbstractTestNGCucumberTests{

}
