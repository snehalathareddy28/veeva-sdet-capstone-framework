package com.veeva.ui.steps;

import com.veeva.core.config.ConfigurationManager;
import com.veeva.core.driver.DriverFactory;
import com.veeva.ui.pages.DashboardPage;
import com.veeva.ui.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class WorkflowSteps {
    private final int timeout = Integer.parseInt(ConfigurationManager.getInstance().get("timeout"));
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("the user launches the application portal")
    public void launchPortal() {
        DriverFactory.getDriver().get(ConfigurationManager.getInstance().get("baseUrl"));
        loginPage = new LoginPage(timeout);
    }

    @When("the user logs in with username {string} and password {string}")
    public void loginWithCredentials(String user, String pass) {
        loginPage.login(user, pass);
    }

    @Then("the user should be navigated to the Dashboard page")
    public void verifyDashboard() {
        dashboardPage = new DashboardPage(timeout);
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(dashboardPage.getHeaderTitle(), "Dashboard", "Header title mismatch");
        softAssert.assertTrue(dashboardPage.isUserMenuDisplayed(), "User profile dropdown not visible");
        softAssert.assertAll();
    }

    @Then("an authentication error message {string} should be displayed")
    public void verifyErrorMessage(String expectedError) {
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Error message mismatch");
    }
}
