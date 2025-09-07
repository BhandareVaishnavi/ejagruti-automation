package ejagruti.pfl;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/BUSINESS_LOGIC/CUCUMBER_SUITES", // path to your .feature files
		glue = { "ejagruti.pfl", "ejagruti.gfl" }, // package containing step definitions
		tags = "@smoke",
		plugin = { "pretty", "html:target/cucumber-reports.html",
				"json:target/cucumber.json" }, monochrome = true)

public class TestRunner {

}

//Login
//CompoundInterestRateCalculator
//BusinessPlanCalculator