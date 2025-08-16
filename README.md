
# OrangeHRM Login Automation 

## 📌 Project Overview

This project automates the **Login functionality of OrangeHRM** using **Selenium, TestNG, and Maven**.
It follows a **modular Page Object Model (POM) framework**, supports **Data-Driven Testing (JSON) and generates Extent Reports** for execution results.

The project is designed for:

* 🔹 Reusability (POM structure, utilities, config-driven)
* 🔹 Data-driven testing (multiple test scenarios from external files)

---

## 🏗️ Tech Stack

* **Java 8+**
* **Maven** (Build & Dependency Management)
* **TestNG** (Test Framework)
* **Selenium WebDriver** (UI Automation)
* **Extent Reports** (Reporting)
* **JSON / Excel** (Test Data Management)

---

## 📂 Project Structure

```
LoginAutomation/
│── pom.xml                     # Maven dependencies
│── testng.xml                  # TestNG suite configuration
│
├── src/
│   ├── main/java/
│   │   ├── config/              # ConfigReader, Constants
│   │   ├── core/                # Base classes (Driver, TestBase)
│   │   ├── pages/               # Page Object Classes (LoginPage, DashboardPage)
│   │   └── utils/               # Utilities (ExcelReader, JSONReader, SeleniumUtils, CustomAssertions)
│   │
│   └── test/java/
│       ├── test_loginPage/      # Test classes (ValidLogin, InvalidLogin, MultipleScenario)
│       └── listeners/           # Retry, Extent Report Listeners
│
├── testdata/                    # Test data files (loginData.json / loginData.xlsx)
└── reports/                     # Generated Extent Reports
```



##  Test Scenarios

✔ Valid Login with correct credentials
✔ Invalid Login with wrong username/password
✔ Empty fields validation
✔ Multiple data-driven scenarios from JSON

