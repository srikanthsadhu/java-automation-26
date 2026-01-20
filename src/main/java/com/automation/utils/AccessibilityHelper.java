package com.automation.utils;

import com.deque.html.axecore.playwright.AxeBuilder;
import com.deque.html.axecore.results.AxeResults;
import com.deque.html.axecore.results.Rule;
import com.microsoft.playwright.Page;
import net.thucydides.core.annotations.Step;

import java.util.List;
import java.util.stream.Collectors;

public class AccessibilityHelper {
    private Page page;
    private AxeResults axeResults;

    public AccessibilityHelper(Page page) {
        this.page = page;
    }

    @Step("Run accessibility scan on the page")
    public AxeResults scanPage() {
        try {
            AxeBuilder axeBuilder = new AxeBuilder(page);
            axeResults = axeBuilder.analyze();
            return axeResults;
        } catch (Exception e) {
            throw new RuntimeException("Failed to run accessibility scan: " + e.getMessage(), e);
        }
    }

    @Step("Run accessibility scan on element: {0}")
    public AxeResults scanElement(String selector) {
        try {
            AxeBuilder axeBuilder = new AxeBuilder(page);
            axeBuilder.include(selector);
            axeResults = axeBuilder.analyze();
            return axeResults;
        } catch (Exception e) {
            throw new RuntimeException("Failed to run accessibility scan on element: " + e.getMessage(), e);
        }
    }

    @Step("Run accessibility scan with WCAG 2.1 Level A standard")
    public AxeResults scanWithWCAG21A() {
        try {
            AxeBuilder axeBuilder = new AxeBuilder(page);
            axeBuilder.withTags(java.util.Arrays.asList("wcag2a", "wcag21a"));
            axeResults = axeBuilder.analyze();
            return axeResults;
        } catch (Exception e) {
            throw new RuntimeException("Failed to run WCAG 2.1 A scan: " + e.getMessage(), e);
        }
    }

    @Step("Run accessibility scan with WCAG 2.1 Level AA standard")
    public AxeResults scanWithWCAG21AA() {
        try {
            AxeBuilder axeBuilder = new AxeBuilder(page);
            axeBuilder.withTags(java.util.Arrays.asList("wcag2a", "wcag2aa", "wcag21a", "wcag21aa"));
            axeResults = axeBuilder.analyze();
            return axeResults;
        } catch (Exception e) {
            throw new RuntimeException("Failed to run WCAG 2.1 AA scan: " + e.getMessage(), e);
        }
    }

    @Step("Get critical violations")
    public List<Rule> getCriticalViolations() {
        if (axeResults == null) {
            throw new IllegalStateException("No scan results available. Run a scan first.");
        }
        return axeResults.getViolations().stream()
                .filter(violation -> "critical".equals(violation.getImpact()))
                .collect(Collectors.toList());
    }

    @Step("Get serious violations")
    public List<Rule> getSeriousViolations() {
        if (axeResults == null) {
            throw new IllegalStateException("No scan results available. Run a scan first.");
        }
        return axeResults.getViolations().stream()
                .filter(violation -> "serious".equals(violation.getImpact()))
                .collect(Collectors.toList());
    }

    @Step("Get all violations")
    public List<Rule> getAllViolations() {
        if (axeResults == null) {
            throw new IllegalStateException("No scan results available. Run a scan first.");
        }
        return axeResults.getViolations();
    }

    @Step("Get violation count")
    public int getViolationCount() {
        if (axeResults == null) {
            return 0;
        }
        return axeResults.getViolations().size();
    }

    @Step("Get pass count")
    public int getPassCount() {
        if (axeResults == null) {
            return 0;
        }
        return axeResults.getPasses().size();
    }

    @Step("Get accessibility report summary")
    public String getReportSummary() {
        if (axeResults == null) {
            return "No scan results available";
        }

        StringBuilder summary = new StringBuilder();
        summary.append("Accessibility Scan Results:\n");
        summary.append("URL: ").append(axeResults.getUrl()).append("\n");
        summary.append("Violations: ").append(axeResults.getViolations().size()).append("\n");
        summary.append("Passes: ").append(axeResults.getPasses().size()).append("\n");
        summary.append("Incomplete: ").append(axeResults.getIncomplete().size()).append("\n");
        summary.append("Inapplicable: ").append(axeResults.getInapplicable().size()).append("\n");

        if (!axeResults.getViolations().isEmpty()) {
            summary.append("\nViolations by Impact:\n");
            long critical = axeResults.getViolations().stream()
                    .filter(v -> "critical".equals(v.getImpact())).count();
            long serious = axeResults.getViolations().stream()
                    .filter(v -> "serious".equals(v.getImpact())).count();
            long moderate = axeResults.getViolations().stream()
                    .filter(v -> "moderate".equals(v.getImpact())).count();
            long minor = axeResults.getViolations().stream()
                    .filter(v -> "minor".equals(v.getImpact())).count();

            summary.append("  Critical: ").append(critical).append("\n");
            summary.append("  Serious: ").append(serious).append("\n");
            summary.append("  Moderate: ").append(moderate).append("\n");
            summary.append("  Minor: ").append(minor).append("\n");
        }

        return summary.toString();
    }

    @Step("Print violation details")
    public void printViolationDetails() {
        if (axeResults == null || axeResults.getViolations().isEmpty()) {
            System.out.println("No violations found");
            return;
        }

        System.out.println("\n=== Accessibility Violations ===");
        for (Rule violation : axeResults.getViolations()) {
            System.out.println("\nViolation: " + violation.getId());
            System.out.println("Impact: " + violation.getImpact());
            System.out.println("Description: " + violation.getDescription());
            System.out.println("Help: " + violation.getHelp());
            System.out.println("Help URL: " + violation.getHelpUrl());
            System.out.println("Nodes affected: " + violation.getNodes().size());
        }
    }

    public AxeResults getResults() {
        return axeResults;
    }
}
