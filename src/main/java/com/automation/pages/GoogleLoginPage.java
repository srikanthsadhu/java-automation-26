package com.automation.pages;

import com.automation.utils.ConfigReader;
import com.automation.utils.PlaywrightManager;
import com.microsoft.playwright.Page;
import net.thucydides.core.annotations.Step;

public class GoogleLoginPage {
    private PlaywrightManager playwrightManager;
    private Page page;

    // Locators
    private static final String EMAIL_INPUT = "input[type='email']";
    private static final String NEXT_BUTTON = "#identifierNext";
    private static final String PASSWORD_INPUT = "input[type='password']";
    private static final String PASSWORD_NEXT_BUTTON = "#passwordNext";
    private static final String GOOGLE_LOGO = "img[alt*='Google']";
    private static final String ERROR_MESSAGE = "[role='alert']";
    private static final String CREATE_ACCOUNT_LINK = "text=Create account";
    private static final String FORGOT_EMAIL_LINK = "text=Forgot email?";

    public GoogleLoginPage() {
        this.playwrightManager = PlaywrightManager.getInstance();
        this.page = playwrightManager.getPage();
    }

    @Step("Navigate to Google login page")
    public void navigateToGoogleLogin() {
        playwrightManager.navigateTo(ConfigReader.getGoogleLoginUrl());
    }

    @Step("Verify login page is loaded")
    public boolean isLoginPageLoaded() {
        try {
            page.waitForSelector(EMAIL_INPUT, new Page.WaitForSelectorOptions().setTimeout(10000));
            return page.isVisible(EMAIL_INPUT);
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Enter email: {0}")
    public void enterEmail(String email) {
        page.waitForSelector(EMAIL_INPUT);
        page.fill(EMAIL_INPUT, email);
    }

    @Step("Click Next button on email page")
    public void clickNextButtonOnEmailPage() {
        page.click(NEXT_BUTTON);
    }

    @Step("Verify password field is visible")
    public boolean isPasswordFieldVisible() {
        try {
            page.waitForSelector(PASSWORD_INPUT, new Page.WaitForSelectorOptions().setTimeout(5000));
            return page.isVisible(PASSWORD_INPUT);
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        page.waitForSelector(PASSWORD_INPUT);
        page.fill(PASSWORD_INPUT, password);
    }

    @Step("Click Next button on password page")
    public void clickNextButtonOnPasswordPage() {
        page.click(PASSWORD_NEXT_BUTTON);
    }

    @Step("Verify error message is displayed")
    public boolean isErrorMessageDisplayed() {
        try {
            page.waitForSelector(ERROR_MESSAGE, new Page.WaitForSelectorOptions().setTimeout(5000));
            return page.isVisible(ERROR_MESSAGE);
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Get error message text")
    public String getErrorMessageText() {
        if (isErrorMessageDisplayed()) {
            return page.textContent(ERROR_MESSAGE);
        }
        return "";
    }

    @Step("Verify Create Account link is visible")
    public boolean isCreateAccountLinkVisible() {
        return page.isVisible(CREATE_ACCOUNT_LINK);
    }

    @Step("Verify Forgot Email link is visible")
    public boolean isForgotEmailLinkVisible() {
        return page.isVisible(FORGOT_EMAIL_LINK);
    }

    @Step("Get page title")
    public String getPageTitle() {
        return page.title();
    }

    @Step("Get current URL")
    public String getCurrentUrl() {
        return page.url();
    }

    @Step("Verify Google logo is visible")
    public boolean isGoogleLogoVisible() {
        return page.isVisible(GOOGLE_LOGO);
    }
}
