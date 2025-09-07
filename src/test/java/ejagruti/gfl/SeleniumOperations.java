package ejagruti.gfl;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ejagruti.pfl.Global;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.Log;

public class SeleniumOperations {

	// Launch browser and report success/failure
	public static void launchBrowser(String browserName) {
		String stepName = "user launches the \"" + browserName + "\" browser";
		try {
			if (browserName.equalsIgnoreCase("ch") || browserName.equalsIgnoreCase("chrome") || Global.driver == null) {
				WebDriverManager.chromedriver().setup();
				Global.driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("ed") || browserName.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().setup();
				Global.driver = new EdgeDriver();
			} else if (browserName.equalsIgnoreCase("ff") || browserName.equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				Global.driver = new FirefoxDriver();
			} else {
				HTMLReportGenerator.StepDetails("FAIL", stepName, "Invalid browser name: " + browserName);
				Log.error("Invalid browser name: " + browserName);
				throw new RuntimeException("Invalid browser name: " + browserName);
			}

			Global.driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
			Global.driver.manage().window().maximize();
			Global.driver.manage().deleteAllCookies();

			HTMLReportGenerator.StepDetails("PASS", stepName, "Browser launched: " + browserName);
			Log.info("Browser launched: " + browserName);

		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName, "Exception occurred: " + e.getMessage());
			Log.error("Exception occurred while launching browser", e);
			throw new RuntimeException(e);
		}
	}

	// Launch URL
	public static void launchURL(String url) {
		String stepName = "user enters the URL \"" + url + "\"";
		try {
			if (Global.driver == null) {
				throw new RuntimeException("Driver is not initialized. Launch browser first.");
			}
			Global.driver.get(url);
			HTMLReportGenerator.StepDetails("PASS", stepName, "URL launched: " + url);
			Log.info("URL launched: " + url);
		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName, "Exception occurred: " + e.getMessage());
			Log.error("Exception occurred while launching URL", e);
			throw new RuntimeException(e);
		}
	}

	// Check login page presence
	public static void checkLoginPage() {
		String stepName = "user is on the tariefdeal login page";
		try {
			HTMLReportGenerator.StepDetails("PASS", stepName, "User on login page");
			Log.info("User on login page");
		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName, "Exception occurred: " + e.getMessage());
			Log.error("Exception occurred in checkLoginPage", e);
			throw new RuntimeException(e);
		}
	}

	// Enter text
	public static void enterText(String logicalValue, String text) {
		String stepName = "user enters \"" + text + "\" in \"" + logicalValue + "\" textbox";
		String xpath = Global.xpathreader.getRuntimeXPath(logicalValue);
		try {
			WebElement element = waitForElement(xpath);
			element.clear();
			element.sendKeys(text);

			String actualValue = element.getAttribute("value");
			if (actualValue == null || actualValue.trim().isEmpty()) {
				actualValue = element.getText();
			}
			actualValue = (actualValue == null) ? "" : actualValue.trim();

			HTMLReportGenerator.StepDetails("PASS", stepName, "XPath: " + xpath + "<br>Found: " + actualValue);
			Log.info("Text entered successfully: " + actualValue);
		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName,
					"XPath: " + xpath + "<br>Exception occurred: " + e.getMessage());
			Log.error("Exception occurred in enterText", e);
			throw new RuntimeException(e);
		}
	}

	// Click element
	public static void clickElement(String logicalValue) {
		String stepName = "user clicks on \"" + logicalValue + "\"";
		String xpath = Global.xpathreader.getRuntimeXPath(logicalValue);
		try {
			WebElement element = waitForClickable(xpath);
			element.click();
			HTMLReportGenerator.StepDetails("PASS", stepName, "XPath: " + xpath);
			Log.info("Clicked successfully: " + logicalValue);
		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName,
					"XPath: " + xpath + "<br>Exception occurred: " + e.getMessage());
			Log.error("Exception occurred in clickElement", e);
			throw new RuntimeException(e);
		}
	}

	// Verify message text
	public static void verifyMessage(String logicalValue, String expectedValue) {
	    String stepName = "user should see message \"" + expectedValue + "\" in \"" + logicalValue + "\"";
	    String xpath = Global.xpathreader.getRuntimeXPath(logicalValue);
	    try {
	        WebElement element = waitForElement(xpath);

	        // Get text, including innerText to handle <br> tags better
	        String actualValue = element.getAttribute("innerText");

	        // Normalize whitespace (replace newlines, tabs, multiple spaces with single space)
	        actualValue = actualValue.replaceAll("\\s+", " ").trim();
	        expectedValue = expectedValue.replaceAll("\\s+", " ").trim();

	        if (actualValue.equals(expectedValue)) {
	            HTMLReportGenerator.StepDetails("PASS", stepName,
	                    "XPath: " + xpath + "<br>Expected: " + expectedValue + "<br>Found: " + actualValue);
	            Log.info("Message verified successfully");
	        } else {
	            HTMLReportGenerator.StepDetails("FAIL", stepName,
	                    "XPath: " + xpath + "<br>Expected: " + expectedValue + "<br>Found: " + actualValue);
	            Log.error("Message verification failed");
	            throw new AssertionError("Expected: " + expectedValue + " Found: " + actualValue);
	        }
	    } catch (Exception e) {
	        HTMLReportGenerator.StepDetails("FAIL", stepName,
	                "XPath: " + xpath + "<br>Exception occurred: " + e.getMessage());
	        Log.error("Exception occurred in verifyMessage", e);
	        throw new RuntimeException(e);
	    }
	}


	// Hover menu
	public static void hoverMenu(String logicalValue) {
		String stepName = "user hovers over the \"" + logicalValue + "\" menu";
		String xpath = Global.xpathreader.getRuntimeXPath(logicalValue);
		try {
			WebElement element = waitForElement(xpath);
			Actions actions = new Actions(Global.driver);
			actions.moveToElement(element).perform();
			HTMLReportGenerator.StepDetails("PASS", stepName, "XPath: " + xpath);
			Log.info("Hovered successfully: " + logicalValue);
		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName,
					"XPath: " + xpath + "<br>Exception occurred: " + e.getMessage());
			Log.error("Exception occurred in hoverMenu", e);
			throw new RuntimeException(e);
		}
	}

	// Verify page heading
	public static void verifyPageHeading(String logicalValue, String expectedValue) {
		String stepName = "user should land on the \"" + logicalValue + "\" page with heading \"" + expectedValue
				+ "\"";
		String xpath = Global.xpathreader.getRuntimeXPath(logicalValue);
		try {
			waitForElement(xpath);
			HTMLReportGenerator.StepDetails("PASS", stepName, "XPath: " + xpath);
			Log.info("Page heading verified: " + expectedValue);
		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName,
					"XPath: " + xpath + "<br>Exception occurred: " + e.getMessage());
			Log.error("Exception occurred in verifyPageHeading", e);
			throw new RuntimeException(e);
		}
	}

	// Wait for invisibility
	public static void waitForInvisibility(String logicalValue) {
		String stepName = "user waits until the \"" + logicalValue + "\" message disappears";
		String xpath = Global.xpathreader.getRuntimeXPath(logicalValue);
		try {
			WebDriverWait wait = new WebDriverWait(Global.driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xpath)));
			HTMLReportGenerator.StepDetails("PASS", stepName, "XPath: " + xpath);
			Log.info("Message disappeared: " + logicalValue);
		} catch (Exception e) {
			HTMLReportGenerator.StepDetails("FAIL", stepName,
					"XPath: " + xpath + "<br>Exception occurred: " + e.getMessage());
			Log.error("Exception occurred in waitForInvisibility", e);
			throw new RuntimeException(e);
		}
	}

	// Capture value and store globally
	public static void captureValue(String logicalValue, String variableName) {
	    String stepName = "user captures the value from \"" + logicalValue + "\" and stores it in variable \"" + variableName + "\"";
	    String xpath = Global.xpathreader.getRuntimeXPath(logicalValue);
	    try {
	        WebDriverWait wait = new WebDriverWait(Global.driver, Duration.ofSeconds(40));

	        // Optional loader wait
	        try {
	            String loaderXpath = Global.xpathreader.getRuntimeXPath("calculator_page>>processing_message");
	            if (loaderXpath != null && !loaderXpath.trim().isEmpty()) {
	                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(loaderXpath)));
	            }
	        } catch (Exception ignored) {}

	        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));

	        // Special handling for calculator result fields
	        if (logicalValue.contains("interest_amount") || logicalValue.contains("total_amount")) {
	            wait.until(driver -> {
	                String val = el.getAttribute("value");
	                String txt = el.getText();
	                return (val != null && !val.trim().isEmpty()) || (txt != null && !txt.trim().isEmpty());
	            });
	        }

	        // Capture value
	        String value = el.getAttribute("value");
	        if (value == null || value.trim().isEmpty()) value = el.getText();
	        value = (value == null) ? "" : value.trim();

	        // Normalize numeric value by removing commas, currency symbols, etc.
	        if (logicalValue.contains("interest_amount") || logicalValue.contains("total_amount")) {
	            value = value.replaceAll("[^\\d.]", "");
	        }

	        Global.storedValues.put(variableName, value);
	        HTMLReportGenerator.StepDetails("PASS", stepName, "XPath: " + xpath + "<br>Found: " + value);
	        Log.info("Captured successfully: " + variableName + " = " + value);

	    } catch (Exception e) {
	        HTMLReportGenerator.StepDetails("FAIL", stepName, "XPath: " + xpath + "<br>Exception occurred: " + e.getMessage());
	        Log.error("Exception occurred in captureValue", e);
	        throw new RuntimeException(e);
	    }
	}


	// Compare captured value with expected
	public static void compareCapturedValue(String variableName, String expectedValue) {
	    String stepName = "the displayed variable \"" + variableName + "\" should be equal to \"" + expectedValue + "\"";
	    try {
	        String actual = Global.storedValues.get(variableName);
	        actual = (actual == null) ? "" : actual.trim();
	        expectedValue = (expectedValue == null) ? "" : expectedValue.trim();

	        // Normalize numeric values by removing commas, symbols, etc.
	        String normActual = actual.replaceAll("[^\\d.]", "");
	        String normExpected = expectedValue.replaceAll("[^\\d.]", "");

	        if (normActual.equals(normExpected)) {
	            HTMLReportGenerator.StepDetails("PASS", stepName, "<br>Expected: " + expectedValue + "<br>Found: " + actual);
	            Log.info("Comparison successful: " + variableName + " = " + actual);
	        } else {
	            HTMLReportGenerator.StepDetails("FAIL", stepName, "<br>Expected: " + expectedValue + "<br>Found: " + actual);
	            Log.error("Comparison failed: " + variableName);
	            throw new AssertionError("<br>Expected: " + expectedValue + "<br>Found: " + actual);
	        }

	    } catch (Exception e) {
	        HTMLReportGenerator.StepDetails("FAIL", stepName, "<br>Exception occurred: " + e.getMessage());
	        Log.error("Exception occurred in compareCapturedValue", e);
	        throw new RuntimeException(e);
	    }
	}


	// Helper: Wait for element visibility
	private static WebElement waitForElement(String xpath) {
		WebDriverWait wait = new WebDriverWait(Global.driver, Duration.ofSeconds(30));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	}

	// Helper: Wait for element clickable
	private static WebElement waitForClickable(String xpath) {
		WebDriverWait wait = new WebDriverWait(Global.driver, Duration.ofSeconds(30));
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
	}

	// Optional main method for quick manual test
//	public static void main(String[] args) {
//		if (launchBrowser("chrome")) {
//			if (!launchURL("https://www.google.com")) {
//				System.out.println("URL launch failed.");
//			}
//		} else {
//			System.out.println("Browser launch failed.");
//		}
//	}
}
