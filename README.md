# automationexercise.com-Website-Automation
Selenium WebDriver automation framework built using Java, JUnit, and Page Object Model (POM) with PageFactory, featuring explicit waits and Extent Reports for test execution reporting.


# Selenium Automation Framework – AutomationExercise

## 📌 Project Overview

This project is a **UI Test Automation Framework** built using **Selenium WebDriver with Java**, following the **Page Object Model (POM) design pattern** and **PageFactory** for efficient element management.

The framework automates multiple user flows on the AutomationExercise website and generates execution reports using **Extent Reports**.

The goal of this project is to demonstrate best practices in:

* Test automation design
* Code maintainability
* Reusability
* Reporting
* Synchronization

---

## 🛠️ Tech Stack

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Testing Framework:** JUnit 4.13.2
* **Design Pattern:** Page Object Model (POM) with PageFactory
* **Reporting:** Extent Reports
* **Driver Management:** WebDriverManager
* **Build Tool:** Maven
* **IDE:** Visual Studio Code

---

## 📂 Project Structure

```
project-root
│
├── src/test/java
│
├── base
│   └── BaseTest.java
│
├── pages
├── tests
├── utils
│   └── ExtentManager.java
│
└── test-output
    └── ExtentReport.html
```

---

## ⚙️ Framework Features

* Page Object Model (POM) architecture
* PageFactory for element initialization
* Explicit Waits for synchronization
* Reusable BaseTest setup
* Extent HTML execution reports
* WebDriverManager for automatic driver setup
* Clean separation of test logic and page actions

---

## 🧪 Automated Test Scenarios

Some of the automated test cases include:

### User Management

* Register User
* Login with valid credentials
* Login with invalid credentials
* Logout User
* Register with existing email

### Product Testing

* Verify all products page
* View product detail page
* Search product functionality
* Verify product details (name, category, price, availability, condition, brand)

### Other Functionalities

* Contact Us form
* Verify Test Cases page
* Verify subscription in home page

### Navigate to project directory

```bash
cd your-repository-name
```

### Run tests using Maven

```bash
mvn test
```

Or run the test classes directly from your IDE.

---

## 📊 Test Execution Report

After execution, the **Extent HTML report** will be generated at:

```
test-output/ExtentReport.html
```

Open the report in a browser to view:

* Passed tests
* Failed tests
* Execution logs
* Test details

---

## 📌 Best Practices Implemented

* Separation of concerns using POM
* Reusable methods for actions
* Centralized WebDriver setup
* Explicit waits for stability
* Independent test cases
* Clean reporting structure

---

## 👨‍💻 Author

**Chandramohan Halemani**

Automation Test Engineer | Selenium | Java | API Testing | Playwright

---
