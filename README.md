# QA Brains Website Automation Testing Using Selenium

## Project Overview

This project focuses on automating the functional testing of the [QA
Brains Practice Website](https://practice.qabrains.com/) using Selenium
WebDriver with Java.

The project covers four key workflows:

-   Login
-   User Registration
-   Forgot Password
-   Form Submission

The framework follows the **Page Object Model (POM)** design pattern to
keep locators and page actions separate from test execution code.

## Project Objectives

-   Automate important website workflows.
-   Validate form fields, user interactions, and application messages.
-   Use reusable page classes and test classes.
-   Practice Selenium WebDriver automation with Java and TestNG.
-   Organize and maintain the project using Maven.

## Test Scenarios Covered

### 1. Login

-   Navigate to the Login page.
-   Enter valid and invalid credentials.
-   Submit the login form.
-   Verify the appropriate result or validation message.

### 2. Registration

-   Navigate to the Registration page.
-   Enter user information.
-   Select values from dropdowns.
-   Complete required fields.
-   Submit the registration form.
-   Verify the registration result.

### 3. Forgot Password

-   Navigate to the Forgot Password page.
-   Enter the registered email address.
-   Submit the request.
-   Verify the confirmation or validation message.

### 4. Form Submission

-   Navigate to the relevant form.
-   Enter data into input fields.
-   Select dropdown options and interact with other form elements.
-   Submit the form.
-   Verify the submission result.

## Technologies and Tools

  Technology / Tool    Purpose
  -------------------- -----------------------------------
  Java 21              Programming language
  Selenium WebDriver   Browser automation
  TestNG               Test execution and assertions
  Maven                Dependency and project management
  Eclipse IDE          Development environment
  Chrome               Browser under test
  PageFactory          Web element initialization
  Git and GitHub       Version control

## Framework Design

This project uses the **Page Object Model (POM)** design pattern.

-   **Base class:** Browser setup, shared WebDriver configuration, and
    teardown.
-   **Page classes:** Locators and reusable page actions.
-   **Test classes:** Test scenarios and execution.
-   **Test data:** Input data used by test cases.

### Suggested Project Structure

``` text
QABrains-Automation-Testing/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── base/
│   │       │   └── Base.java
│   │       └── pages/
│   │           ├── LoginPage.java
│   │           ├── RegistrationPage.java
│   │           ├── ForgotPassword.java
│   │           └── FormSubmissionPage.java
│   └── test/
│       ├── java/
│       │   └── Test/
│       │       ├── LoginTest.java
│       │       ├── RegistrationTest.java
│       │       ├── ForgotPasswordTest.java
│       │       └── FormSubmissionTest.java
│       └── resources/
│           └── testdata/
├── pom.xml
└── README.md
```

> Adjust the package names and file names above to match the actual
> repository structure.

## Selenium Concepts Practiced

-   WebDriver initialization and browser navigation
-   `@FindBy` and PageFactory
-   XPath and other element locators
-   Explicit and implicit waits
-   `ExpectedConditions`
-   `JavaScriptExecutor`
-   Scrolling elements into view
-   Dropdown handling with the `Select` class
-   `click()` and `sendKeys()`
-   Form submission
-   TestNG assertions
-   Browser setup and teardown

## How to Run the Project

1.  Clone or download the repository.
2.  Open Eclipse IDE.
3.  Select **File → Import → Existing Maven Projects**.
4.  Browse to the project folder and select `pom.xml`.
5.  Right-click the project and select **Maven → Update Project**.
6.  Open a test class under `src/test/java`.
7.  Right-click the class and select **Run As → TestNG Test**.

### Clone Command

Replace the placeholder with the actual repository URL:

``` bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

## Test Coverage Summary

  Module            Validation focus
  ----------------- ----------------------------------------------------
  Login             Credential and login-result validation
  Registration      Required fields and registration-result validation
  Forgot Password   Email input and recovery-request validation
  Form Submission   Input handling and submission-result validation

Test outcomes depend on the website's current behavior and the test data
used.

## Learning Outcomes

-   Writing Selenium automation scripts with Java
-   Applying the Page Object Model
-   Locating and interacting with web elements
-   Handling waits and dynamic page behavior
-   Automating common web application workflows
-   Validating outcomes with TestNG
-   Managing a Maven-based automation project

## Future Improvements

-   Add data-driven testing.
-   Integrate Extent Reports.
-   Add cross-browser execution.
-   Integrate Jenkins for continuous integration.
-   Expand test coverage with additional scenarios.

## Author

**Tasmin Tahsin**\
Aspiring SQA Engineer \| Manual Testing \| API Testing \| Performance
Testing \| Automation Testing

-   **LinkedIn:** https://www.linkedin.com/in/tasmin-tahsin-164441215/
-   **GitHub:** https://github.com/TasminJannatTahsin

------------------------------------------------------------------------

**Project Type:** Web Application Automation Testing\
**Framework:** Selenium WebDriver + Java + TestNG + Maven\
**Design Pattern:** Page Object Model (POM)

If you find this project useful, feel free to explore the repository and
share your feedback.
