# E-Commerce Website Testing Project

**Project Type:** E-Commerce Website Testing  
**Sprint:** Sprint-2  
**Technology:** Java, TestNG, Manual Testing  
**Build Tool:** Maven  
**IDE:** Eclipse

---

## 1. Project Overview

### Introduction

The E-Commerce Website Testing Project focuses on verifying the functionality of major modules of an e-commerce website. The project uses Java, TestNG, and Manual Testing to check whether different features work as expected.

It provides practical experience in software testing, test case design, test execution, and automation testing using TestNG.

### Problem Statement

An e-commerce website should provide a smooth and reliable shopping experience. Issues in login, registration, product selection, payment, or logout can affect users. Therefore, testing is required to identify functional defects and verify the expected behavior of the application.

### Objectives

- To test the major modules of an e-commerce website.
- To identify functional defects.
- To verify that website features work as expected.
- To understand manual and automation testing.
- To execute test methods using Java and TestNG.

### Project Scope

The project covers five major modules:

1. Login
2. Registration
3. Products
4. Payment
5. Logout

---

## 2. Functional and Non-Functional Requirements

### Functional Requirements

- Users should be able to log in using valid credentials.
- New users should be able to register.
- Users should be able to view and search products.
- Users should be able to add products to the cart.
- Users should be able to proceed through the payment module.
- Users should be able to log out.

### Non-Functional Requirements

- The application should be easy to use.
- Operations should respond properly.
- User information should be handled securely.
- The application should work reliably.
- Test execution should produce consistent results.

---

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| TestNG | Automated test execution |
| Manual Testing | Manual verification of functionality |
| Maven | Project and dependency management |
| Eclipse IDE | Development environment |

---

## 4. System Architecture

The project follows a Java-based testing structure.

### Testing Flow

1. Understand the e-commerce module requirements.
2. Create Java classes for module functionality.
3. Develop TestNG test classes.
4. Execute automated test methods.
5. Perform manual testing for the selected modules.
6. Compare actual results with expected results.
7. Record test execution status.

**Implementation Note:** The current implementation uses Java classes and methods to simulate e-commerce functionality and TestNG to verify expected results. Selenium browser automation is not included in this version.

---

## 5. Test Case Design

Test cases are designed to verify the functionality of each module.

| Module | Testing Focus |
|---|---|
| Login | Valid and invalid login credentials |
| Registration | Registration validation and input fields |
| Products | Product display, search, and add to cart |
| Payment | Payment method and amount validation |
| Logout | Successful logout and logout validation |

---

## 6. Module Description

### 1. Login Module

The Login module verifies user authentication using valid and invalid credentials.

Test scenarios include:
- Valid username and password.
- Invalid username.
- Invalid password.
- Empty username or password.
- Null username.

### 2. Registration Module

The Registration module verifies new user registration and input validation.

Test scenarios include:
- Valid registration details.
- Empty name.
- Invalid email.
- Empty email.
- Short password.
- Existing email.

### 3. Products Module

The Products module verifies product-related operations.

Test scenarios include:
- Viewing available products.
- Searching for products.
- Checking product prices.
- Adding products to the cart.
- Searching for invalid products.

### 4. Payment Module

The Payment module validates payment-related operations.

Supported payment methods:
- UPI
- Card
- Cash

The module checks payment method validity and amount validation. It is a simulated payment implementation and does not process real transactions.

### 5. Logout Module

The Logout module verifies whether a user can successfully log out after login.

Test scenarios include:
- Successful logout.
- Logout without an active login session.

---

## 7. Project Folder Structure

The project follows a Maven-based Java project structure.

```text
E-Commerce-Website-Testing/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── ecommerce/
│   │               ├── User.java
│   │               ├── Products.java
│   │               └── Payment.java
│   │
│   └── test/
│       └── java/
│           ├── com/
│           │   ├── ecom/
│           │   │   ├── LoginTest.java
│           │   │   ├── RegistrationTest.java
│           │   │   └── LogoutTest.java
│           │   │
│           │   └── ecommerce/
│           │       └── ProductsTest.java
│
├── pom.xml
├── test-output/
└── README.md
```

**Note:** The `User.java` class contains Login, Registration, and Logout methods. The corresponding TestNG test cases are maintained in separate test classes.

---

## 8. Development Methodology

The project follows a step-by-step testing approach:

1. Understand the project requirements.
2. Identify the modules to be tested.
3. Prepare test scenarios and test cases.
4. Implement module functionality using Java.
5. Develop automated test methods using TestNG.
6. Perform manual testing.
7. Execute the test suite.
8. Analyze and record the results.

---

## 9. Validation and Exception Handling

Validation is performed to check whether the application accepts valid inputs and rejects invalid inputs.

Examples:

- Checking login credentials.
- Validating registration fields.
- Checking email format.
- Validating product names.
- Checking payment methods and payment amounts.
- Verifying logout behavior.

Invalid inputs are handled through validation conditions in Java methods.

---

## 10. Testing

The project includes manual testing and TestNG-based automated test execution.

### Automated Test Modules

- Login Testing
- Registration Testing
- Products Testing
- Logout Testing

### Manual Testing Modules

- Login
- Registration
- Products
- Payment
- Logout

### Test Execution Results

The TestNG test suite was executed successfully.

| Test Execution Details | Result |
|---|---:|
| Total Test Cases | 21 |
| Passed | 21 |
| Failed | 0 |
| Skipped | 0 |

**Execution Status:** Successful

**Note:** Payment functionality is included in the manual testing scope. Automated TestNG test cases for Payment are not included in the current version.

---

## 11. Installation and Execution

### Prerequisites

- Java Development Kit (JDK)
- Eclipse IDE
- Apache Maven
- TestNG
- Git (optional, for cloning the repository)

### Steps to Run the Project

1. Clone or download the project from GitHub.
2. Open Eclipse IDE.
3. Import the project using **File → Import → Existing Maven Projects**.
4. Select the project folder.
5. Allow Maven to download the required dependencies.
6. Open the TestNG test classes.
7. Right-click the test class and select **Run As → TestNG Test**.

### Run Using Maven

Open the terminal in the project directory and execute:

```bash
mvn clean test
```

This command cleans the previous build and executes the configured Maven test suite.

---

## 12. Limitations

- The project covers only the selected e-commerce modules.
- Selenium browser automation is not included.
- Payment processing is simulated and does not involve real transactions.
- Automated Payment testing is not included in the current version.
- Test coverage can be expanded in future versions.

---

## 13. Future Enhancements

- Add more test cases for each module.
- Implement automated Payment test cases.
- Introduce Selenium for browser automation.
- Add detailed test execution reports.
- Include cross-browser testing.
- Add more positive and negative test scenarios.

---

## 14. Conclusion

The E-Commerce Website Testing Project provides practical experience in manual testing and Java-based TestNG testing.

It covers important e-commerce modules such as Login, Registration, Products, Payment, and Logout. The project helps develop an understanding of functional testing, validation, test case execution, and automation testing concepts.

---

## 15. References

- [Java Documentation](https://docs.oracle.com/en/java/)
- [TestNG Documentation](https://testng.org/)
- [Apache Maven Documentation](https://maven.apache.org/guides/)
- [Eclipse IDE](https://www.eclipse.org/ide/)
