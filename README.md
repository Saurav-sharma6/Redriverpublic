## Project Overview

The project includes UI automation, positive and negative test scenarios, and test execution reports with screenshot evidence.

## Technology Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- Rest Assured
- Extent Reports
- IntelliJ IDEA
- Git & GitHub

## Project Scope

### UI Automation

**Application:** [DemoBlaze](https://www.demoblaze.com/)

The UI tests focus on validating different user journeys on DemoBlaze, including purchasing a product, creating an account and logging in, and handling login attempts with invalid credentials.

### Automated Scenarios

#### 1. Complete Purchase Flow

This test follows the process of a customer purchasing a product from the website.

- Open the DemoBlaze homepage.
- Select Samsung Galaxy S6.
- Verify the product details.
- Add the product to the cart.
- Accept the confirmation alert.
- Navigate to the cart.
- Verify that the selected product is present.
- Open the checkout form.
- Enter customer and payment details.
- Submit the order.
- Verify the purchase confirmation message.

#### 2. User Registration and Login

This test verifies that a new user can create an account and successfully log in using the registered credentials.

- Open the DemoBlaze homepage.
- Open the Sign Up form.
- Enter a unique username and password.
- Submit the registration form.
- Verify the registration confirmation message.
- Open the Login form.
- Enter the newly registered credentials.
- Submit the login form.
- Verify that the welcome message is displayed for the logged-in user.

#### 3. Negative Login Test

This test checks how the application handles a login attempt using credentials for a user who has not registered.

- Open the DemoBlaze homepage.
- Open the Login form.
- Enter an unregistered username and password.
- Submit the login form.
- Verify that an error message is displayed.
- Confirm that the user is not logged in.


## Project Structure


Redriver/
├── .mvn/
├── reports/
│   ├── screenshots/
│   └── index.html
├── src/
│   ├── main/
│   └── test/
│       └── java/
│           ├── reporting/
│           │   └── ExtentManager.java
│           └── ui/
│               ├── AddToCartTest.java
│               ├── RegistrationLoginTest.java
│               ├── NegativeLoginTest.java
│               └── DemoBlazeTest.java
├── .gitignore
├── pom.xml
└── README.md


## Framework and Reporting

- **Selenium WebDriver:** Used to interact with the web application and automate user actions.
- **TestNG:** Used to organize, execute, and validate automated test cases.
- **Maven:** Used to manage project dependencies and build configuration.
- **Rest Assured:** Will be used for API automation.
- **Extent Reports:** Used to generate HTML test execution reports.
- **Screenshots:** Captured during test execution to provide visual evidence of test results.

## Test Reports

Extent Reports is used to generate a report that makes it easier to review the test execution results.

The report includes:

- Test names and execution status.
- Test logs.
- Screenshots.
- Failure details, when applicable.

## Prerequisites

To run the project, the following tools are required:

- Java JDK 21
- IntelliJ IDEA
- Maven
- Google Chrome
- Git

## Running the Tests

### Run from IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Navigate to the required test class.
3. Right-click the test class or test method.
4. Select Run.


### Scenario 1: Complete Purchase Flow

**Test Intent:**  
Verify that a user can select a product, add it to the cart, 
complete the checkout process, and receive a purchase confirmation.

**Preconditions:**
- DemoBlaze website is accessible.
- Product is available on the website.

**Expected Result:**
- Product is successfully added to the cart.
- Cart displays the selected product.
- Checkout form accepts customer details.
- Purchase confirmation is displayed after submitting the order.

### Scenario 2: User Registration and Login

**Test Intent:**  
Verify that a new user can register an account and log in 
successfully using the newly created credentials.

**Preconditions:**
- DemoBlaze website is accessible.
- A unique username is generated for registration.

**Expected Result:**
- Registration is successful.
- User can log in with the registered credentials.
- Welcome message displays the logged-in username.

### Scenario 3: Login with Invalid Credentials

**Test Intent:**  
Verify that the application prevents login when a user 
attempts to log in with unregistered credentials.

**Preconditions:**
- DemoBlaze website is accessible.
- Test credentials are not registered.

**Expected Result:**
- Login attempt is rejected.
- Appropriate error message is displayed.
- User remains logged out.
