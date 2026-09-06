# Selenium Java Automation Framework

A Selenium WebDriver automation framework developed using Java, TestNG, Maven, and the Page Object Model.

The framework automates test scenarios on the [Automation Exercise](https://automationexercise.com/) website.

## Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Maven
* Apache POI
* Extent Reports
* WebDriverManager

## Framework Features

* Page Object Model
* Configuration properties reader
* Excel-based test data
* TestNG DataProvider
* Explicit waits
* Screenshot capture for passed and failed tests
* Extent HTML reporting
* Retry mechanism for failed tests
* TestNG listeners
* Maven Surefire integration
* Test execution using `testng.xml`

## Automated Test Scenarios

* Verify the home-page title
* Verify the login page
* Invalid login using multiple Excel data rows
* Valid login
* Logout
* Registration using an existing email
* Product search
* Add a product to the cart

Currently, the complete suite runs **9 test executions**.

## Project Structure

```text
src/main/java
├── pages
│   ├── HomePage.java
│   ├── LoginPage.java
│   ├── RegistrationPage.java
│   ├── ProductsPage.java
│   └── CartPage.java
└── utilities
    ├── ConfigReader.java
    ├── ExcelReader.java
    ├── ExtentReportManager.java
    ├── ScreenshotUtils.java
    └── WaitUtils.java

src/test/java
├── base
│   └── BaseClass.java
├── dataproviders
│   └── TestDataProvider.java
├── Listeners
│   └── TestListener.java
├── retry
│   └── RetryAnalyzer.java
└── testcases
    ├── HomePageTest.java
    ├── LoginTest.java
    ├── RegistrationTest.java
    └── ProductTest.java

src/test/resources
├── config.properties
└── testdata
    └── LoginData-Sample.xlsx
```

## Test Data Setup

The real `LoginData.xlsx` file is excluded from GitHub because it contains test-account credentials.

To run the tests:

1. Copy `LoginData-Sample.xlsx`.
2. Rename the copied file to `LoginData.xlsx`.
3. Replace the placeholder values with dedicated test-account credentials.
4. Keep the Excel sheet names unchanged.

Do not use personal or production credentials.

## How to Run the Tests

### From the command line

```bash
mvn clean test
```

### From Eclipse

1. Right-click the project.
2. Select **Run As → Maven build**.
3. Enter the following in **Goals**:

```text
clean test
```

4. Click **Run**.

## Test Reports

After execution:

* Extent Report is generated inside the `reports` folder.
* Screenshots are generated inside the `screenshots` folder.
* TestNG results are generated inside the `test-output` folder.

These generated folders are excluded from GitHub.

## Test Suite

The TestNG suite configuration is available in:

```text
testng.xml
```

## Result

The current regression suite executes successfully with:

```text
Tests run: 9
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```
