# Selenium Data Driven Automation Framework

## Project Overview
This project demonstrates a Selenium automation framework built using Java, Selenium WebDriver, TestNG, and Maven.  
The framework follows the Page Object Model (POM) design pattern and supports Data Driven Testing using Excel files with Apache POI.

The framework automates login functionality of the SauceDemo web application.

Application URL:
https://www.saucedemo.com

---

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Apache POI
- Page Object Model (POM)

---

## Project Structure

src
 ├── main
 │   ├── java
 │   │   ├── base
 │   │   ├── pages
 │   │   └── utilities
 │   │
 │   └── resources
 │       ├── config.properties
 │       └── testdata.xlsx
 │
 └── test
     └── java
         └── tests

testng.xml  
pom.xml

---

## Framework Features

- Page Object Model Design Pattern
- Data Driven Testing using Excel
- TestNG Test Execution
- Configurable Environment using Properties File
- Modular Automation Framework

---

## Test Scenario

Automated Login Test for SauceDemo website.

Test Steps:
1. Launch browser
2. Navigate to application URL
3. Read username and password from Excel file
4. Enter login credentials
5. Click login button
6. Verify login functionality

---

## Test Data

Excel file location:

src/main/resources/testdata.xlsx

Example data:

username | password  
standard_user | secret_sauce

---

## How to Run the Project

1. Clone the repository
2. Import the project as a Maven project in Eclipse
3. Install Maven dependencies
4. Run the TestNG suite

Run using:

testng.xml → Run As → TestNG Suite

---

## Future Enhancements

- WebDriverManager integration
- Screenshot capture on test failure
- Extent Reports for reporting
- CI/CD integration using Jenkins

---

## Author

Nivedha Sekar
