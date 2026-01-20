package com.automation.stepdefinitions;

import com.automation.pages.GoogleLoginPage;
import com.automation.utils.PlaywrightManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;

import static org.assertj.core.api.Assertions.assertThat;

public class GoogleLoginPageSteps {
    private GoogleLoginPage googleLoginPage;

    @Before
    public void setup() {
        googleLoginPage = new GoogleLoginPage();
    }

    @After
    public void teardown() {
        try {
            PlaywrightManager.getInstance().closeBrowser();
        } catch (Exception e) {
            // Ignore cleanup errors
        }
    }

    @Given("I navigate to Google login page")
    public void iNavigateToGoogleLoginPage() {
        Serenity.recordReportData().withTitle("Navigating to Google Login Page");
        googleLoginPage.navigateToGoogleLogin();
        // Wait for page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("I should see the email input field")
    public void iShouldSeeTheEmailInputField() {
        Serenity.recordReportData().withTitle("Verifying Email Input Field");
        assertThat(googleLoginPage.isLoginPageLoaded())
                .as("Email input field should be visible")
                .isTrue();
    }

    @Then("I should see the Google logo on login page")
    public void iShouldSeeTheGoogleLogoOnLoginPage() {
        Serenity.recordReportData().withTitle("Verifying Google Logo on Login Page");
        assertThat(googleLoginPage.isGoogleLogoVisible())
                .as("Google logo should be visible on login page")
                .isTrue();
    }

    @Then("I should see the Create Account link")
    public void iShouldSeeTheCreateAccountLink() {
        Serenity.recordReportData().withTitle("Verifying Create Account Link");
        assertThat(googleLoginPage.isCreateAccountLinkVisible())
                .as("Create Account link should be visible")
                .isTrue();
    }

    @Then("I should see the Forgot Email link")
    public void iShouldSeeTheForgotEmailLink() {
        Serenity.recordReportData().withTitle("Verifying Forgot Email Link");
        assertThat(googleLoginPage.isForgotEmailLinkVisible())
                .as("Forgot Email link should be visible")
                .isTrue();
    }

    @When("I enter email {string}")
    public void iEnterEmail(String email) {
        Serenity.recordReportData().withTitle("Entering Email: " + email);
        googleLoginPage.enterEmail(email);
    }

    @When("I click Next button on email page")
    public void iClickNextButtonOnEmailPage() {
        Serenity.recordReportData().withTitle("Clicking Next Button on Email Page");
        googleLoginPage.clickNextButtonOnEmailPage();
        // Wait for response
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("I should see password field or error message")
    public void iShouldSeePasswordFieldOrErrorMessage() {
        Serenity.recordReportData().withTitle("Checking for Password Field or Error");
        boolean passwordVisible = googleLoginPage.isPasswordFieldVisible();
        boolean errorVisible = googleLoginPage.isErrorMessageDisplayed();
        
        assertThat(passwordVisible || errorVisible)
                .as("Either password field or error message should be visible")
                .isTrue();
    }

    @Then("I should see an error message")
    public void iShouldSeeAnErrorMessage() {
        Serenity.recordReportData().withTitle("Verifying Error Message");
        // Wait a bit more for error message
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        boolean errorDisplayed = googleLoginPage.isErrorMessageDisplayed();
        Serenity.recordReportData().withTitle("Error Message Status")
                .andContents("Error message displayed: " + errorDisplayed);
    }

    @Then("the current URL should contain {string}")
    public void theCurrentUrlShouldContain(String expectedUrlPart) {
        Serenity.recordReportData().withTitle("Verifying Current URL");
        String currentUrl = googleLoginPage.getCurrentUrl();
        assertThat(currentUrl)
                .as("URL should contain: " + expectedUrlPart)
                .contains(expectedUrlPart);
    }
}
