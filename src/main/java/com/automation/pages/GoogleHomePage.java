package com.automation.pages;

import com.automation.utils.ConfigReader;
import com.automation.utils.PlaywrightManager;
import com.microsoft.playwright.Page;
import net.thucydides.core.annotations.Step;

public class GoogleHomePage {
    private PlaywrightManager playwrightManager;
    private Page page;

    // Locators
    private static final String SEARCH_BOX = "textarea[name='q']";
    private static final String SEARCH_BUTTON = "input[name='btnK']";
    private static final String GOOGLE_LOGO = "img[alt='Google']";
    private static final String SIGN_IN_BUTTON = "text=Sign in";
    private static final String SEARCH_SUGGESTIONS = "ul[role='listbox']";

    public GoogleHomePage() {
        this.playwrightManager = PlaywrightManager.getInstance();
        this.page = playwrightManager.getPage();
    }

    @Step("Navigate to Google home page")
    public void navigateToGoogleHome() {
        playwrightManager.navigateTo(ConfigReader.getBaseUrl());
    }

    @Step("Verify Google logo is visible")
    public boolean isGoogleLogoVisible() {
        return page.isVisible(GOOGLE_LOGO);
    }

    @Step("Verify search box is visible")
    public boolean isSearchBoxVisible() {
        return page.isVisible(SEARCH_BOX);
    }

    @Step("Enter search text: {0}")
    public void enterSearchText(String searchText) {
        page.fill(SEARCH_BOX, searchText);
    }

    @Step("Click search button")
    public void clickSearchButton() {
        page.waitForSelector(SEARCH_BUTTON, new Page.WaitForSelectorOptions().setState(com.microsoft.playwright.options.WaitForSelectorState.VISIBLE));
        // Wait a bit for the search button to become clickable
        page.waitForTimeout(1000);
        page.locator(SEARCH_BUTTON).first().click();
    }

    @Step("Verify search suggestions are displayed")
    public boolean areSearchSuggestionsDisplayed() {
        try {
            return page.isVisible(SEARCH_SUGGESTIONS);
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Click Sign In button")
    public void clickSignInButton() {
        page.click(SIGN_IN_BUTTON);
    }

    @Step("Get page title")
    public String getPageTitle() {
        return page.title();
    }

    @Step("Get current URL")
    public String getCurrentUrl() {
        return page.url();
    }

    @Step("Verify page is loaded")
    public boolean isPageLoaded() {
        return page.isVisible(GOOGLE_LOGO) && page.isVisible(SEARCH_BOX);
    }
}
