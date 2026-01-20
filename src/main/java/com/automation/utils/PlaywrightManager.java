package com.automation.utils;

import com.microsoft.playwright.*;

public class PlaywrightManager {
    private static PlaywrightManager instance;
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    private PlaywrightManager() {
        initializePlaywright();
    }

    public static PlaywrightManager getInstance() {
        if (instance == null) {
            synchronized (PlaywrightManager.class) {
                if (instance == null) {
                    instance = new PlaywrightManager();
                }
            }
        }
        return instance;
    }

    private void initializePlaywright() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(100));
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1920, 1080));
        page = context.newPage();
        page.setDefaultTimeout(ConfigReader.getDefaultTimeout());
    }

    public Page getPage() {
        if (page == null || page.isClosed()) {
            initializePlaywright();
        }
        return page;
    }

    public BrowserContext getContext() {
        return context;
    }

    public void navigateTo(String url) {
        getPage().navigate(url);
    }

    public void closeBrowser() {
        if (page != null && !page.isClosed()) {
            page.close();
        }
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
        instance = null;
    }

    public void closeContext() {
        if (page != null && !page.isClosed()) {
            page.close();
        }
        if (context != null) {
            context.close();
        }
        // Reinitialize context and page
        if (browser != null && browser.isConnected()) {
            context = browser.newContext(new Browser.NewContextOptions()
                    .setViewportSize(1920, 1080));
            page = context.newPage();
            page.setDefaultTimeout(ConfigReader.getDefaultTimeout());
        }
    }
}
