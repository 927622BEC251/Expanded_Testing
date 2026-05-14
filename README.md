# ExpandTest – Selenium Java Framework

## Project Overview

ExpandTest is a Selenium Java Automation Framework for:

🔗 [https://practice.expandtesting.com](https://practice.expandtesting.com)

### Technologies Used

* Java
* Selenium
* TestNG
* Maven
* WebDriverManager
* Extent Reports

### Framework Principles

* Readability
* Reusability
* Maintainability
* DRY Principle
* KISS Principle
* Modularity
* Encapsulation
* Scalability

---

# Modules Covered

## 1. Authentication

* Register
* Login
* Logout
* Invalid login validation
* Empty field validation

## 2. Notes

* Create note
* Edit note
* Delete note
* Filter notes

## 3. Forms

* Input fields
* Dropdowns
* Checkboxes
* Radio buttons

## 4. Alerts

* JS Alert
* JS Confirm
* JS Prompt

## 5. Validations

* Empty fields
* Invalid email
* Password validation

---

# Main Features

* Page Object Model (POM)
* Data Driven Testing
* Screenshot on failure
* Extent Reports
* Retry failed tests
* Parallel execution
* Headless execution
* WebDriverWait & FluentWait
* No Thread.sleep()

---

# Project Structure

```bash
ExpandTest/
│
├── src/
│   ├── main/java/
│   │   ├── base/
│   │   ├── pages/
│   │   ├── utils/
│   │   └── listeners/
│   │
│   ├── test/java/
│   │   ├── tests/
│   │   └── dataprovider/
│
├── screenshots/
├── reports/
├── testng.xml
├── pom.xml
└── README.md
```

---

# Maven Dependencies

```xml
selenium-java
testng
webdrivermanager
extentreports
apache poi
```

---

# Config Properties

```properties
browser=chrome
baseUrl=https://practice.expandtesting.com
explicitWait=40
headless=false
```

---

# Test Execution

## Run Using Maven

```bash
mvn clean test
```

## Run Using TestNG

```bash
testng.xml
```

---

# TestNG Features

* @Test
* @BeforeMethod
* @AfterMethod
* @DataProvider
* @Listeners

---

# Wait Strategy

### Used:

* WebDriverWait
* FluentWait

❌ Thread.sleep() not used

---

# Reporting Features

* Advanced Extent Report
* Pass/Fail Status
* Screenshot on failure
* Timestamp report
* Charts and dashboard

---

# Test Coverage

| Module           | Tests |
| ---------------- | ----- |
| Authentication   | 15    |
| Notes            | 20    |
| Forms            | 15    |
| Alerts           | 10    |
| Validations      | 10    |
| Dynamic Elements | 5     |
| Failure Tests    | 5     |
| Total            | 80    |

---

# Coding Standards

✅ Readable code

✅ Reusable methods

✅ No duplicate code

✅ Simple framework design

✅ Separate Page & Test classes

✅ Centralized configuration

---

# Important Rules

* No Thread.sleep()
* No hardcoded URLs
* No WebDriver code inside tests
* All tests use POM
* Screenshot on failure enabled

---

# Sample Flow

```text
Launch Browser
→ Login
→ Perform Actions
→ Validate Results
→ Generate Report
→ Close Browser
```

---

# Future Enhancements

* Jenkins Integration
* Docker Support
* Allure Reports
* Cross Browser Testing

---

# Conclusion

ExpandTest is a clean and scalable Selenium Automation Framework designed for hackathons and real-world projects using industry best practices.
