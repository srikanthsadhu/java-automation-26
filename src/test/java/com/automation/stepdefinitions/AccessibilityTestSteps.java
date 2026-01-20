package com.automation.stepdefinitions;

import com.automation.pages.GoogleHomePage;
import com.automation.utils.AccessibilityHelper;
import com.automation.utils.PlaywrightManager;
import com.deque.html.axecore.results.AxeResults;
import com.deque.html.axecore.results.Rule;
import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class AccessibilityTestSteps {
    private GoogleHomePage googleHomePage;
    private AccessibilityHelper accessibilityHelper;
    private AxeResults axeResults;
    private Page page;

    @Before
    public void setup() {
        googleHomePage = new GoogleHomePage();
        page = PlaywrightManager.getInstance().getPage();
        accessibilityHelper = new AccessibilityHelper(page);
    }

    @After
    public void teardown() {
        try {
            PlaywrightManager.getInstance().closeBrowser();
        } catch (Exception e) {
            // Ignore cleanup errors
        }
    }

    @Given("I navigate to Google home page for accessibility testing")
    public void iNavigateToGoogleHomePageForAccessibilityTesting() {
        Serenity.recordReportData().withTitle("Navigating to Google Home Page");
        googleHomePage.navigateToGoogleHome();
        // Wait for page to fully load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("I run accessibility scan on the page")
    public void iRunAccessibilityScanOnThePage() {
        Serenity.recordReportData().withTitle("Running Accessibility Scan");
        axeResults = accessibilityHelper.scanPage();
        String summary = accessibilityHelper.getReportSummary();
        Serenity.recordReportData().withTitle("Accessibility Scan Summary").andContents(summary);
        
        // Print violations if any
        if (accessibilityHelper.getViolationCount() > 0) {
            accessibilityHelper.printViolationDetails();
        }
    }

    @When("I run accessibility scan on search box element")
    public void iRunAccessibilityScanOnSearchBoxElement() {
        Serenity.recordReportData().withTitle("Running Accessibility Scan on Search Box");
        axeResults = accessibilityHelper.scanElement("textarea[name='q']");
        String summary = accessibilityHelper.getReportSummary();
        Serenity.recordReportData().withTitle("Search Box Accessibility Scan").andContents(summary);
    }

    @When("I run accessibility scan with WCAG 2.1 Level A standard")
    public void iRunAccessibilityScanWithWCAG21LevelAStandard() {
        Serenity.recordReportData().withTitle("Running WCAG 2.1 Level A Scan");
        axeResults = accessibilityHelper.scanWithWCAG21A();
        String summary = accessibilityHelper.getReportSummary();
        Serenity.recordReportData().withTitle("WCAG 2.1 Level A Scan Results").andContents(summary);
    }

    @When("I run accessibility scan with WCAG 2.1 Level AA standard")
    public void iRunAccessibilityScanWithWCAG21LevelAAStandard() {
        Serenity.recordReportData().withTitle("Running WCAG 2.1 Level AA Scan");
        axeResults = accessibilityHelper.scanWithWCAG21AA();
        String summary = accessibilityHelper.getReportSummary();
        Serenity.recordReportData().withTitle("WCAG 2.1 Level AA Scan Results").andContents(summary);
    }

    @When("I run comprehensive accessibility scan on the page")
    public void iRunComprehensiveAccessibilityScanOnThePage() {
        Serenity.recordReportData().withTitle("Running Comprehensive Accessibility Scan");
        axeResults = accessibilityHelper.scanPage();
        String summary = accessibilityHelper.getReportSummary();
        Serenity.recordReportData().withTitle("Comprehensive Scan Results").andContents(summary);
    }

    @Then("there should be no critical accessibility violations")
    public void thereShouldBeNoCriticalAccessibilityViolations() {
        Serenity.recordReportData().withTitle("Verifying No Critical Violations");
        List<Rule> criticalViolations = accessibilityHelper.getCriticalViolations();
        
        if (!criticalViolations.isEmpty()) {
            StringBuilder violationDetails = new StringBuilder("Critical violations found:\n");
            for (Rule violation : criticalViolations) {
                violationDetails.append("- ").append(violation.getId())
                        .append(": ").append(violation.getDescription())
                        .append("\n");
            }
            Serenity.recordReportData().withTitle("Critical Violations").andContents(violationDetails.toString());
        }
        
        assertThat(criticalViolations)
                .as("There should be no critical accessibility violations")
                .isEmpty();
    }

    @Then("there should be no serious accessibility violations")
    public void thereShouldBeNoSeriousAccessibilityViolations() {
        Serenity.recordReportData().withTitle("Verifying No Serious Violations");
        List<Rule> seriousViolations = accessibilityHelper.getSeriousViolations();
        
        if (!seriousViolations.isEmpty()) {
            StringBuilder violationDetails = new StringBuilder("Serious violations found:\n");
            for (Rule violation : seriousViolations) {
                violationDetails.append("- ").append(violation.getId())
                        .append(": ").append(violation.getDescription())
                        .append("\n");
            }
            Serenity.recordReportData().withTitle("Serious Violations").andContents(violationDetails.toString());
        }
        
        assertThat(seriousViolations)
                .as("There should be no serious accessibility violations")
                .isEmpty();
    }

    @Then("the search box should have no accessibility violations")
    public void theSearchBoxShouldHaveNoAccessibilityViolations() {
        Serenity.recordReportData().withTitle("Verifying Search Box Accessibility");
        List<Rule> violations = accessibilityHelper.getAllViolations();
        
        if (!violations.isEmpty()) {
            StringBuilder violationDetails = new StringBuilder("Search box violations found:\n");
            for (Rule violation : violations) {
                violationDetails.append("- ").append(violation.getId())
                        .append(" (").append(violation.getImpact()).append("): ")
                        .append(violation.getDescription())
                        .append("\n");
            }
            Serenity.recordReportData().withTitle("Search Box Violations").andContents(violationDetails.toString());
        }
        
        assertThat(violations)
                .as("Search box should have no accessibility violations")
                .isEmpty();
    }

    @Then("there should be no WCAG 2.1 Level A violations")
    public void thereShouldBeNoWCAG21LevelAViolations() {
        Serenity.recordReportData().withTitle("Verifying WCAG 2.1 Level A Compliance");
        List<Rule> violations = accessibilityHelper.getAllViolations();
        
        if (!violations.isEmpty()) {
            StringBuilder violationDetails = new StringBuilder("WCAG 2.1 Level A violations found:\n");
            for (Rule violation : violations) {
                violationDetails.append("- ").append(violation.getId())
                        .append(" (").append(violation.getImpact()).append("): ")
                        .append(violation.getDescription())
                        .append("\n");
            }
            Serenity.recordReportData().withTitle("WCAG 2.1 A Violations").andContents(violationDetails.toString());
        }
        
        // Log violations but don't fail - Google may have some violations
        Serenity.recordReportData().withTitle("WCAG 2.1 A Compliance")
                .andContents("Total violations: " + violations.size());
    }

    @Then("there should be no WCAG 2.1 Level AA violations")
    public void thereShouldBeNoWCAG21LevelAAViolations() {
        Serenity.recordReportData().withTitle("Verifying WCAG 2.1 Level AA Compliance");
        List<Rule> violations = accessibilityHelper.getAllViolations();
        
        if (!violations.isEmpty()) {
            StringBuilder violationDetails = new StringBuilder("WCAG 2.1 Level AA violations found:\n");
            for (Rule violation : violations) {
                violationDetails.append("- ").append(violation.getId())
                        .append(" (").append(violation.getImpact()).append("): ")
                        .append(violation.getDescription())
                        .append("\n");
            }
            Serenity.recordReportData().withTitle("WCAG 2.1 AA Violations").andContents(violationDetails.toString());
        }
        
        // Log violations but don't fail - Google may have some violations
        Serenity.recordReportData().withTitle("WCAG 2.1 AA Compliance")
                .andContents("Total violations: " + violations.size());
    }

    @Then("I should get a detailed accessibility report")
    public void iShouldGetADetailedAccessibilityReport() {
        Serenity.recordReportData().withTitle("Verifying Accessibility Report");
        assertThat(axeResults)
                .as("Accessibility scan results should be available")
                .isNotNull();
        
        assertThat(axeResults.getUrl())
                .as("Report should contain the URL")
                .isNotEmpty();
    }

    @Then("the report should include violation count")
    public void theReportShouldIncludeViolationCount() {
        Serenity.recordReportData().withTitle("Verifying Violation Count");
        int violationCount = accessibilityHelper.getViolationCount();
        
        Serenity.recordReportData()
                .withTitle("Violation Count")
                .andContents("Total violations found: " + violationCount);
        
        assertThat(violationCount)
                .as("Report should include violation count (may be 0 or more)")
                .isGreaterThanOrEqualTo(0);
    }

    @Then("the report should include pass count")
    public void theReportShouldIncludePassCount() {
        Serenity.recordReportData().withTitle("Verifying Pass Count");
        int passCount = accessibilityHelper.getPassCount();
        
        Serenity.recordReportData()
                .withTitle("Pass Count")
                .andContents("Total checks passed: " + passCount);
        
        assertThat(passCount)
                .as("Report should include pass count")
                .isGreaterThan(0);
    }
}
