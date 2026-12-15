# E-Commerce Website Testing Project

**Project Type:** E-Commerce Website Testing  
**Sprint:** Sprint-2  
**Technology:** Java, TestNG, Manual Testing  
**Build Tool:** Maven

---

## 1. Project Overview

### Introduction
The E-Commerce Website Testing Project focuses on testing the functionality of an e-commerce website to ensure that its major features work correctly and meet user expectations.

The project uses Java, TestNG, and Manual Testing to verify different website modules.

### Problem Statement
An e-commerce website must provide a smooth and reliable shopping experience. Any issues in login, registration, product selection, payment, or logout can affect users. Therefore, proper testing is required to identify errors and verify website functionality.

### Objectives
- To test the major modules of an e-commerce website.
- To identify functional defects.
- To verify that website features work as expected.
- To understand manual and automation testing.
- To execute test methods using Java and TestNG.

### Project Scope
The project covers the following modules:
1. Login
2. Registration
3. Products
4. Payment
5. Logout

---

## 2. Functional and Non-Functional Requirements

### Functional Requirements
- Users should be able to log in.
- New users should be able to register.
- Users should be able to view and interact with products.
- Users should be able to proceed through the payment module.
- Users should be able to log out.

### Non-Functional Requirements
- The website should be easy to use.
- Website operations should respond properly.
- User information should be handled securely.
- The website should work reliably.

---

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| TestNG | Test execution and test management |
| Manual Testing | Manual verification of website features |
| Maven | Project and dependency management |
| Eclipse IDE | Development environment |

---

## 4. System Architecture

The project follows a testing-based structure.

**Testing Flow:**

1. Open the e-commerce website.
2. Select the module to test.
3. Execute manual test cases or automated test methods.
4. Verify actual results against expected results.
5. Record the test execution status.

---

## 5. Test Case Design

Test cases are designed to verify the functionality of different modules.

| Module | Testing Focus |
|---|---|
| Login | Valid and invalid login |
| Registration | User registration validation |
| Products | Product display and selection |
| Payment | Payment process verification |
| Logout | Successful logout |

---

## 6. Module Description

### 1. Login Module
Tests the login functionality using valid and invalid user credentials.

### 2. Registration Module
Verifies user registration and input validation.

### 3. Products Module
Checks product display, selection, and related functionality.

### 4. Payment Module
Verifies the payment process and related functionality.

### 5. Logout Module
Checks whether users can successfully log out of the website.

---

## 7. Project Folder Structure

The project follows a Maven-based Java project structure.

```text
E-Commerce-Website-Testing/
│
├── src/
│   ├── main/
│   └── test/
│       └── java/
│           └── [Test Classes]
│
├── pom.xml
├── test-output/
└── README.md
```

*Note: The folder structure may vary according to the actual Eclipse project.*

---

## 8. Development Methodology

The project follows a step-by-step testing approach:

1. Understand the website requirements.
2. Identify the modules to be tested.
3. Prepare test cases.
4. Perform manual testing.
5. Develop Java TestNG test methods.
6. Execute the tests.
7. Record and analyze the results.

---

## 9. Validation and Exception Handling

Validation is performed to check whether the website accepts valid inputs and handles invalid inputs correctly.

Examples:
- Checking login credentials.
- Validating registration fields.
- Verifying product-related operations.
- Checking payment functionality.
- Verifying logout behavior.

Java exception handling can be used to manage unexpected errors during test execution.

---

## 10. Testing

The project includes manual testing and TestNG-based test execution.

### Test Modules

- Login Testing
- Registration Testing
- Products Testing
- Payment Testing
- Logout Testing

### Testing Process
- Execute test cases.
- Compare actual and expected results.
- Identify failed test cases.
- Report defects when found.

*Actual test execution results should be added after running the test cases.*

---

## 11. Installation and Execution

### Prerequisites
- Java Development Kit (JDK)
- Eclipse IDE
- Maven
- TestNG

### Steps to Run
1. Clone or download the project from GitHub.
2. Open Eclipse IDE.
3. Import the project as an Existing Maven Project.
4. Allow Maven to download the required dependencies.
5. Open the TestNG test classes.
6. Run the test methods using TestNG.
7. Check the test execution results.

---

## 12. Limitations

- Testing is limited to the selected e-commerce website.
- Only the selected modules are covered.
- Results depend on the website's availability.
- Test coverage may be expanded in future versions.

---

## 13. Future Enhancements

- Add more test cases for each module.
- Improve automation test coverage.
- Add detailed test execution reports.
- Include cross-browser testing.
- Add more validation and negative test scenarios.

---

## 14. Conclusion

The E-Commerce Website Testing Project provides practical experience in manual testing and Java-based TestNG testing. It helps verify important e-commerce functionalities such as login, registration, products, payment, and logout.

This project improves understanding of software testing concepts, test case execution, and automation testing.

---

## 15. References

- Java Documentation: https://docs.oracle.com/en/java/
- TestNG Documentation: https://testng.org/
- Apache Maven Documentation: https://maven.apache.org/guides/
- Eclipse IDE: https://www.eclipse.org/ide/
