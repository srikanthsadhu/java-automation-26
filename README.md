# java-automation-26
Serenity BDD Cucumber Java Automation Project with Playwright

## Project Overview
This project demonstrates BDD test automation using:
- **Serenity BDD** for reporting and test orchestration
- **Cucumber** for BDD feature files
- **Playwright** for UI automation
- **REST Assured** for API testing
- **Axe Core** for accessibility testing

## Project Structure
```
src/
├── main/java/com/automation/
│   ├── pages/              # Page Object classes
│   │   ├── GoogleHomePage.java
│   │   └── GoogleLoginPage.java
│   └── utils/              # Utility classes
│       ├── ConfigReader.java
│       ├── PlaywrightManager.java
│       ├── APIHelper.java
│       └── AccessibilityHelper.java
├── test/
│   ├── java/com/automation/
│   │   ├── runners/        # Test runner classes
│   │   │   ├── TestRunner.java
│   │   │   ├── GoogleHomePageRunner.java
│   │   │   ├── GoogleLoginPageRunner.java
│   │   │   ├── APITestRunner.java
│   │   │   └── AccessibilityTestRunner.java
│   │   └── stepdefinitions/ # Cucumber step definitions
│   │       ├── GoogleHomePageSteps.java
│   │       ├── GoogleLoginPageSteps.java
│   │       ├── APITestSteps.java
│   │       └── AccessibilityTestSteps.java
│   └── resources/
│       ├── features/       # Cucumber feature files
│       │   ├── google_home_page.feature
│       │   ├── google_login_page.feature
│       │   ├── api_tests.feature
│       │   └── google_home_accessibility.feature
│       ├── config/         # Configuration files
│       │   ├── application.properties
│       │   └── credentials.properties
│       └── serenity.conf   # Serenity configuration
```

## Features

### UI Testing
1. **Google Home Page Tests** (`google_home_page.feature`)
   - Verify page loads successfully
   - Test search functionality
   - Verify search suggestions
   - Navigate to Sign In page

2. **Google Login Page Tests** (`google_login_page.feature`)
   - Verify login page elements
   - Test email input validation
   - Verify error messages
   - Check page navigation

### API Testing
3. **API Tests** (`api_tests.feature`)
   - GET requests with and without authentication
   - POST requests with JSON body
   - DELETE requests
   - Custom headers and authentication tokens
   - Response validation

### Accessibility Testing
4. **Google Home Page Accessibility Tests** (`google_home_accessibility.feature`)
   - Verify no critical accessibility violations
   - Verify no serious accessibility violations
   - Test search box accessibility
   - Verify WCAG 2.1 Level A compliance
   - Verify WCAG 2.1 Level AA compliance
   - Generate comprehensive accessibility reports

## Prerequisites
- Java 11 or higher
- Maven 3.6+
- Internet connection (for running tests against Google and API endpoints)

## Installation

### 1. Install Playwright
Before running UI tests, install Playwright browsers:
```bash
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
```

### 2. Build the Project
```bash
mvn clean install -DskipTests
```

## Configuration

### Application Configuration
Edit `src/test/resources/config/application.properties`:
```properties
base.url=https://www.google.com
google.login.url=https://accounts.google.com
api.base.url=https://jsonplaceholder.typicode.com
```

### Credentials
Edit `src/test/resources/config/credentials.properties`:
```properties
google.test.username=testuser@example.com
google.test.password=testpassword123
api.auth.token=Bearer your_test_token_here
```

**Note:** Do not commit real credentials to version control!

## Running Tests

### Run All Tests
```bash
mvn clean verify
```

### Run Specific Test Suite
```bash
# Run Google Home Page tests only
mvn clean verify -Dtest=GoogleHomePageRunner

# Run Google Login Page tests only
mvn clean verify -Dtest=GoogleLoginPageRunner

# Run API tests only
mvn clean verify -Dtest=APITestRunner

# Run Accessibility tests only
mvn clean verify -Dtest=AccessibilityTestRunner
```

### Run with Headless Browser
Edit `src/test/resources/serenity.conf` and set:
```
playwright.headless = true
```

## Viewing Reports

After running tests, Serenity generates detailed HTML reports:

1. Navigate to: `target/site/serenity/index.html`
2. Open in a web browser to view:
   - Test results summary
   - Step-by-step execution details
   - Screenshots (for failures)
   - Test statistics

## Key Features

### Page Object Pattern
- Encapsulates page elements and interactions
- Improves test maintenance and readability
- Located in `src/main/java/com/automation/pages/`

### Configuration Management
- Centralized configuration in properties files
- Separate files for application settings and credentials
- Easy environment switching

### API Testing with Authentication
- Support for Bearer tokens
- Custom headers
- JSON request bodies
- Response validation

### Accessibility Testing with Axe
- Automated WCAG 2.1 compliance testing
- Critical and serious violation detection
- Element-specific accessibility scanning
- Detailed violation reports with recommendations
- Support for Level A and AA standards

### Serenity BDD Integration
- Detailed test reports
- Step-by-step execution tracking
- Screenshots on failures
- Living documentation

## Troubleshooting

### Playwright Browser Issues
If you encounter browser issues:
```bash
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install --force"
```

### Port Conflicts
Ensure no other processes are using ports required by the tests.

### Timeout Issues
Adjust timeouts in `src/test/resources/config/application.properties`:
```properties
default.timeout=30000
page.load.timeout=60000
```

## Contributing
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License
This project is for demonstration purposes.
