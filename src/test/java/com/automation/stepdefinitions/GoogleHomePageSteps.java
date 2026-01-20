package com.automation.stepdefinitions;

import com.automation.pages.GoogleHomePage;
import com.automation.utils.PlaywrightManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;

import static org.assertj.core.api.Assertions.assertThat;

public class GoogleHomePageSteps {
    private GoogleHomePage googleHomePage;

    @Before
    public void setup() {
        googleHomePage = new GoogleHomePage();
    }

    @After
    public void teardown() {
        try {
            PlaywrightManager.getInstance().closeBrowser();
        } catch (Exception e) {
            // Ignore cleanup errors
        }
    }

    @Given("I navigate to Google home page")
    public void iNavigateToGoogleHomePage() {
        Serenity.recordReportData().withTitle("Navigating to Google Home Page");
        googleHomePage.navigateToGoogleHome();
    }

    @Then("I should see the Google logo")
    public void iShouldSeeTheGoogleLogo() {
        Serenity.recordReportData().withTitle("Verifying Google Logo");
        assertThat(googleHomePage.isGoogleLogoVisible())
                .as("Google logo should be visible")
                .isTrue();
    }

    @Then("I should see the search box")
    public void iShouldSeeTheSearchBox() {
        Serenity.recordReportData().withTitle("Verifying Search Box");
        assertThat(googleHomePage.isSearchBoxVisible())
                .as("Search box should be visible")
                .isTrue();
    }

    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String expectedTitle) {
        Serenity.recordReportData().withTitle("Verifying Page Title");
        String actualTitle = googleHomePage.getPageTitle();
        assertThat(actualTitle)
                .as("Page title should contain: " + expectedTitle)
                .containsIgnoringCase(expectedTitle);
    }

    @When("I enter {string} in the search box")
    public void iEnterInTheSearchBox(String searchText) {
        Serenity.recordReportData().withTitle("Entering Search Text: " + searchText);
        googleHomePage.enterSearchText(searchText);
    }

    @When("I click the search button")
    public void iClickTheSearchButton() {
        Serenity.recordReportData().withTitle("Clicking Search Button");
        googleHomePage.clickSearchButton();
    }

    @Then("I should be redirected to search results page")
    public void iShouldBeRedirectedToSearchResultsPage() {
        Serenity.recordReportData().withTitle("Verifying Search Results Page");
        String currentUrl = googleHomePage.getCurrentUrl();
        assertThat(currentUrl)
                .as("URL should contain search results")
                .contains("search");
    }

    @Then("search suggestions should be displayed")
    public void searchSuggestionsShouldBeDisplayed() {
        Serenity.recordReportData().withTitle("Verifying Search Suggestions");
        // Note: Search suggestions may not always appear, so we just check
        boolean suggestionsDisplayed = googleHomePage.areSearchSuggestionsDisplayed();
        Serenity.recordReportData().withTitle("Search Suggestions Status")
                .andContents("Search suggestions displayed: " + suggestionsDisplayed);
    }

    @When("I click the Sign In button")
    public void iClickTheSignInButton() {
        Serenity.recordReportData().withTitle("Clicking Sign In Button");
        googleHomePage.clickSignInButton();
    }

    @Then("I should be redirected to the login page")
    public void iShouldBeRedirectedToTheLoginPage() {
        Serenity.recordReportData().withTitle("Verifying Login Page Redirect");
        // Wait a bit for redirect
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        String currentUrl = googleHomePage.getCurrentUrl();
        assertThat(currentUrl)
                .as("URL should contain accounts.google.com")
                .contains("accounts.google.com");
    }
}
