package ejagruti.pfl;

import io.cucumber.java.en.*;
import ejagruti.gfl.SeleniumOperations;

public class background {

	@Given("user launches the {string} browser")
    public void launchbrowser(final String browsername) {
        SeleniumOperations.launchBrowser(browsername);
    }

    @And("user enters the URL {string}")
    public void launchURL(final String url) {
        SeleniumOperations.launchURL(url);
    }

    @Given("user is on the tariefdeal login page")
    public void loginpagecheck() {
        SeleniumOperations.checkLoginPage();
    }

    @When("user enters {string} in {string} textbox")
    public void enterText(final String text, final String logicalValue) {
        SeleniumOperations.enterText(logicalValue, text);
    }

    @And("user clicks on {string}")
    public void clickElement(final String logicalValue) {
        SeleniumOperations.clickElement(logicalValue);
    }

    @Then("user should see message {string} in {string}")
    public void verifyMessage(final String expectedValue, final String logicalValue) {
        SeleniumOperations.verifyMessage(logicalValue, expectedValue);
    }

    @And("user hovers over the {string} menu")
    public void hoverTaskMenu(final String task) {
        SeleniumOperations.hoverMenu(task);
    }

    @Then("user should land on the {string} page with heading {string}")
    public void verifyPageHeading(final String logicalValue, final String expectedValue) {
        SeleniumOperations.verifyPageHeading(logicalValue, expectedValue);
    }

    @And("user waits until the {string} message disappears")
    public void waitForInvisibility(final String logicalValue) {
        SeleniumOperations.waitForInvisibility(logicalValue);
    }

    @And("user captures the value from {string} and stores it in variable {string}")
    public void captureAmount(final String logicalKey, final String variableName) {
        SeleniumOperations.captureValue(logicalKey, variableName);
    }

    @And("the displayed variable {string} should be equal to {string}")
    public void compareCapturedValue(final String variableName, final String expectedValue) {
        SeleniumOperations.compareCapturedValue(variableName, expectedValue);
    }
}