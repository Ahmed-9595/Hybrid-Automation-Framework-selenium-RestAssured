# Hybrid Automation Framework (Java +22 + Selenium + TestNG + RestAssured + Allure)

This project is a hybrid automation framework that combines both **API testing** (RestAssured) and **UI testing** (Selenium WebDriver) using the **Page Object Model (POM)** design pattern. The framework is built for scalability, maintainability, and ease of use.

---

## 🚀 **Project Overview**

This automation framework covers the full Employee Management flow for OrangeHRM, including:

### **API Layer (RestAssured)**

* Create Employee (pim/employees)
* Add Personal Details (personal-details)
* Dynamic data generation (email / employee ID)

### **UI Layer (Selenium WebDriver)**

* Login using UI
* Capture session cookie for API authentication
* Search employee
* Fill Contact Details + Upload attachments
* Fill Job Details + Contract Details
* Assertions for all UI validations

### **Framework Features**

* Java 22 or above
* Selenium WebDriver
* TestNG
* RestAssured
* Allure Reporting
* DriverFactory
* Full utils layer (Json, Config, Dates, SharedData, ElementActions)
* POM Structure
* Dynamic test data
* E2E workflow

---

## 📁 **Framework Structure**

```
project
│── src
│ ├── main
│ │ ├── java
│ │ │ ├── api
│ │ │ ├── factory
│ │ │ ├── pages
│ │ │ ├── utils
│ ├── test
│ │ ├── java
│ │ │ ├── Testbase
│ │ │ ├── testcases.api
│ │ │ ├── testcases.ui
│ │ └── resources
│ │ ├── testData
│ │ └── upload-file
│── pom.xml
│── README.md
└── testng.xml
```

---

## 🛠 Prerequisites (Windows Setup)

### 1️⃣ Install Java (JDK)

Ensure Java (JDK) is installed on your system.

#### Steps to Install Java:

1. Download the latest JDK or (Java 22) from Oracle or OpenJDK.
2. Run the installer and follow the setup instructions.
3. Set the JAVA_HOME environment variable:

    * Control Panel → System and Security → System → Advanced system settings
    * Click **Environment Variables**
    * Under **System Variables**, click **New**:

        * Variable Name: `JAVA_HOME`
        * Variable Value: e.g., `C:\Program Files\Java\jdk-22`
4. Add `%JAVA_HOME%\bin` to the **Path** variable.

#### Verify Installation:

```
java -version
```

---

### 2️⃣ Install Maven

Maven is required for dependency management and project building.

#### Steps to Install Maven:

1. Download Apache Maven from the official website.
2. Extract it to a directory (e.g., `C:\apache-maven-3.9.6`).
3. Set the MAVEN_HOME environment variable:

    * Variable Name: `MAVEN_HOME`
    * Variable Value: Maven folder path
4. Add `%MAVEN_HOME%\bin` to the **Path** variable.

#### Verify Installation:

```
mvn -version
```

---

### 3️⃣ Install Allure Report (Optional)

Used for HTML-based automated test reporting.

#### Steps to Install Allure:

1. Download from the official Allure website.
2. Extract to `C:\allure`.
3. Add `C:\allure\bin` to the **Path** environment variable.

#### Verify Installation:

```
allure --version
```

---

### 🚀 Running the Framework in IntelliJ IDEA

### 1️⃣ Install Project Dependencies

From the project root directory:

```
mvn clean install
```

### 2️⃣ Running the Tests

Run all tests:

```
mvn clean test
```

Run with custom browser/environment:

```
mvn clean test -Dbrowser=chrome -Denvironment=dev
```

### 3️⃣ Generate Allure Report

```
allure serve allure-results
```

---

## 🧪 **How the Automation Works**

### **🔹 BeforeMethod Flow**

Each test begins with:

1. Navigate to OrangeHRM login page
2. Login using UI
3. Capture session cookie
4. Create employee using API
5. Open PIM and load employee details

This ensures the employee exists before running contact/job tests.

### **🔹 API Tests**

* `AddEmployeeAPITest` → Creates employee
* `AddPersonalDetailsAPITest` → Adds personal details

### **🔹 UI Tests**

* `ContactDetailsUITest` → Fill contact details + upload attachment
* `JobDetailsUITest` → Fill job + contract details

### **🔹 E2E Journey**

A full flow combining API + UI under a unified test suite.

---

## 📦 **Configuration**

All configs stored in:

```
src/main/config.properties
```

Examples:

```
loginUrl=https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
base.url=https://opensource-demo.orangehrmlive.com/web/index.php/api/v2/
```

---

## 🧩 **Test Data**

Located under:

```
src/test/resources/testData/
```

Files include:

* employee.json
* personal.json
* contactDetails.json
* jobDetails.json

Dynamic data (email, employee ID) automatically generated.

---

## 🧱 **Design Patterns Used**

* **POM (Page Object Model)**
* **Driver Factory**
* **Utils Layer**
* **API Layer Separation**
* **Actions Wrapper** (ElementActions)
* **SharedData Store**
* **TestNG Suite Organization**

---

## ✔️ **Key Benefits**

* Scalable
* Maintainable
* Readable
* Supports CI/CD
* Hybrid API + UI
* Dynamic data-driven
* Stable element interaction

---

## 📞 Support

If you need question feel free to ask.
+201008213356
---

**Author:** Ahmed Abdelaziz
