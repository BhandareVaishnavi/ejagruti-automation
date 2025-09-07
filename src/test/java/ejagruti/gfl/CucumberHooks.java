package ejagruti.gfl;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import java.net.UnknownHostException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.support.ui.WebDriverWait;
import ejagruti.pfl.Global;
import ejagruti.gfl.HTMLReportGenerator;

public class CucumberHooks {
    static int total = 0, passed = 0, failed = 0;

    @BeforeAll
    public static void beforeAllTests() {
        System.out.println("-------- TEST SUITE STARTED --------");
        try {
            PropertiesReader.storeAllPropertiesData();

            // Get base report path from config (without adding timestamp)
            String reportPath = (String) Global.dictProperties.get("report.path");

            String userName = System.getProperty("user.name");
            HTMLReportGenerator.TestSuiteStart(reportPath, userName);
        } catch (UnknownHostException e) {
            System.err.println("Error initializing report: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        String testName = scenario.getName();
        System.out.println("-------- TEST CASE STARTED: " + testName);
        System.out.println("Tags: " + scenario.getSourceTagNames());
        HTMLReportGenerator.TestCaseStart(testName, "Executing: " + testName);
    }

    private static String lastErrorMessage = null;

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            // This is where we can't directly get the error in Cucumber 6+
            // Instead, attach a custom text or capture from hooks
            lastErrorMessage = "Step failed - check logs for stacktrace.";
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        total++; // Count every executed scenario

        if (scenario.isFailed()) {
//        	passed++;        	
        	failed++;
            String errorMessage = lastErrorMessage != null ? lastErrorMessage : "No error captured";
            System.out.println("Scenario Failed: " + scenario.getName());
            System.out.println("Error: " + errorMessage);
        } else  {
//            failed++;
//            String errorMessage = lastErrorMessage != null ? lastErrorMessage : "No error captured";
//            System.out.println("Scenario Failed: " + scenario.getName());
//            System.out.println("Error: " + errorMessage);
        	passed++;	
        }
        HTMLReportGenerator.TestEnd();
        lastErrorMessage = null; // reset for next scenario
    }
    
    @AfterAll
    public static void afterAllTests() {
        System.out.println("-------- TEST SUITE ENDED --------");
        System.out.println("-------- SUMMARY --------");
        System.out.println("Total Scenarios: " + total);
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        
        HTMLReportGenerator.TestSuiteEnd();
    }
}
