## Project Overview

This project is developed as part of the QA Automation Challenge for Red River Mutual. It demonstrates UI automation and API testing using Java-based automation tools, along with test reporting and screenshot evidence.

The project focuses on automating real user workflows, validating application behavior, and documenting test execution results.

## Technology Stack

- Java 21
- Selenium WebDriver
- TestNG
- Maven
- Rest Assured
- Extent Reports
- IntelliJ IDEA
- Git & GitHub

## Project Scope

### UI Automation - DemoBlaze

Application: https://www.demoblaze.com/

UI automation is implemented using Selenium WebDriver and TestNG.

#### Automated Scenarios

1. **Homepage Smoke Test**
   - Open DemoBlaze.
   - Verify the homepage loads successfully.
   - Validate the page title.

2. **Complete Purchase Flow**
   - Open the DemoBlaze homepage.
   - Select Samsung Galaxy S6.
   - Verify product details.
   - Add the product to the cart.
   - Accept the confirmation alert.
   - Navigate to the shopping cart.
   - Verify the selected product is present in the cart.
   - Open the Place Order checkout form.
   - Enter customer and payment details.
   - Submit the purchase.
   - Verify the purchase confirmation message.

### API Automation - Contact List API

API: https://thinking-tester-contact-list.herokuapp.com/

API automation is planned using Rest Assured and TestNG.

Planned test coverage:

- User registration and authentication
- Create a contact
- Retrieve contacts
- Update a contact
- Delete a contact
- Validate API responses and status codes
- Validate response data

## Project Structure

```text
Redriver
├── src
│   ├── main
│   └── test
├── reports
│   ├── screenshots
│   └── index.html
├── pom.xml
└── README.md
```

## Framework Design

- **Selenium WebDriver:** Automates browser interactions.
- **TestNG:** Manages and executes automated tests.
- **Maven:** Manages project dependencies and build execution.
- **Rest Assured:** Supports API automation.
- **Extent Reports:** Generates visual test execution reports.
- **Screenshots:** Captures evidence during test execution.

## Test Reporting

Extent Reports is used to generate HTML reports for automated test execution.

Reports include:

- Test case names
- Test execution status
- Test steps and logs
- Screenshots
- Failure details

Report location:

```text
reports/index.html
```

## Prerequisites

Before running the project, ensure the following are installed:

- Java JDK 21
- IntelliJ IDEA
- Maven
- Google Chrome
- Git

## How to Run UI Tests

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Navigate to the test class.
3. Right-click the test method or class.
4. Select Run.

### Using Maven

Run the following command from the project root:

```bash
mvn test
```

## Test Evidence

Screenshots captured during execution are stored in:

```text
reports/screenshots/
```

The Extent Report can be opened in a browser using:

```text
reports/index.html
```

## Objective

The objective of this project is to demonstrate practical QA automation skills, including:

- UI automation
- Functional testing
- End-to-end testing
- API testing
- Test validation and assertions
- Test reporting
- Screenshot evidence
- Automation framework setup and organization

## Author

QA Automation Challenge - Red River Mutual
