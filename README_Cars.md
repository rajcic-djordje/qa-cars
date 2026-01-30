# Cars – Web Application (QA Project)

![PHP](https://img.shields.io/badge/PHP-8.x-blue)
![MySQL](https://img.shields.io/badge/MySQL-Database-orange)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-green)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red)
![Maven](https://img.shields.io/badge/Maven-Build-lightgrey)
![WAMP](https://img.shields.io/badge/WAMP-Local_Server-purple)

## Overview

**Cars** is a web-based application for browsing used car listings.
The project was created for academic purposes with a strong focus on **QA automation and UI testing**.

The repository consists of two clearly separated parts:

- **PHP + MySQL web application** (System Under Test)
- **Automated QA testing project** implemented in **Java using Selenium and TestNG**

The main goal of this project is to demonstrate **end-to-end UI testing** of a real web application using the **Page Object Model (POM)**.

---

## Technologies

### Web Application
- PHP
- MySQL
- HTML / CSS
- Apache (WAMP)

### QA & Automation
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

---

## Project Structure

```
QA - Cars/
│
├── automobili/
│   │
│   ├── polovniautomobili/
│   │   └── PolovniAutomobili2025/
│   │       ├── index.php            # Home page (car listings)
│   │       ├── login.php            # Login page
│   │       ├── automobil.php        # Single car details page
│   │       ├── db.php               # Database connection
│   │       ├── cars.sql             # Database dump
│   │       └── slike/               # Car images
│   │
│   └── automobili/
│       ├── pom.xml                  # Maven configuration
│       ├── src/
│       │   ├── main/java/com/imi/polovniautomobili/
│       │   │   ├── BasePage.java
│       │   │   ├── HomePage.java
│       │   │   └── LoginPage.java
│       │   │
│       │   └── test/java/com/imi/polovniautomobili/
│       │       ├── HomePageTest.java
│       │       └── LoginPageTest.java
│       │
│       └── testngsuite.xml          # TestNG suite configuration
│
└── README.md
```

---

## Web Application (System Under Test)

The PHP application (**PolovniAutomobili2025**) provides:
- Display of used car listings
- Detailed view of individual cars
- User login functionality
- Image support for car advertisements

### Running the Web Application

1. Start **WAMP Server**
2. Copy the folder:
   ```
   automobili/polovniautomobili/PolovniAutomobili2025
   ```
   into:
   ```
   C:\wamp64\www\
   ```
3. Open **phpMyAdmin**
4. Create a database (e.g. `cars`)
5. Import `cars.sql`
6. Verify database credentials in `db.php`
7. Open the application in the browser:
   ```
   http://localhost/PolovniAutomobili2025/index.php
   ```

---

## QA Automation – What Is Tested

The QA automation module is located in:

```
automobili/automobili/
```

### Tested Functionalities
- Home page loading and visibility
- Display of car listings
- Login functionality
- Navigation to car details pages
- Presence and correctness of UI elements

### Testing Architecture
- **Page classes** define locators and page-specific actions
- **Test classes** contain test scenarios
- **BasePage** handles shared WebDriver logic

The project follows the **Page Object Model (POM)** for clean, maintainable, and scalable test code.

---

## Running Automated Tests

### Prerequisites
- Java JDK 8+
- Maven
- Firefox browser
- GeckoDriver
- Running WAMP server
- IntelliJ IDEA (recommended)

### Run Tests

```bash
mvn test
```

or by running:

```bash
testngsuite.xml
```

---

## Notes

- The project is intended for **local development and testing**
- Database credentials are configured for localhost
- The `target/` directory should be excluded from version control

---

## Author

Academic QA & software testing project  
Focused on Selenium automation and UI testing.
