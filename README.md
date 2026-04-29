OrangeHRM Selenium Automation Framework
=====================================

Quick start
-----------

Prerequisites:
- Java JDK 11 or later installed and JAVA_HOME set
- Apache Maven installed and on PATH (or run from IDE)
- Chrome browser installed (or change browser in `config.properties`)

Run tests from command line (Windows cmd):

```bat
cd C:\Users\manum\eclipse-workspace\Firstprogram\OrangeAutomation\OrangeHrm
mvn -Dtest=com.orangehrm.tests.LoginTests test
```

Or run full suite:

```bat
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

If you see `'mvn' is not recognized` install Maven: https://maven.apache.org/install.html or run tests from your IDE (Eclipse/IntelliJ) which will download dependencies.

What I implemented
- Maven pom.xml with Selenium, TestNG, WebDriverManager, ExtentReports, Log4j2, Apache POI
- Thread-safe WebDriver (`DriverFactory`) using WebDriverManager
- `ConfigReader` to read `src/main/resources/config.properties`
- `BaseTest`, `LoginPage` POM, `LoginTests` as a sample test
- Wait and Screenshot utilities
- ExtentReports manager and TestNG listener that attaches screenshots on failure

Next steps I can implement for you
- Phase 2: Excel util, RetryAnalyzer, enhanced listeners
- Phase 3: Page objects for Admin, PIM, Leave, Recruitment
- Phase 4: Add 25+ tests and 10+ simulated bugs in a separate TestNG group

To continue, tell me which phase or module you want next.
