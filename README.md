# IRCTC Flight Search Automation

Automates flight search functionality on IRCTC Air using Selenium WebDriver and TestNG. The suite supports multi-browser execution, dynamic form handling, screenshot capture, and data-driven testing for validating search results.

---

## Project Overview

This project simulates a user searching for flights from Hyderabad to Pune for today's date. It validates the correctness of search results, logs relevant test data, captures screenshots, and generates a detailed HTML report.

---

## Problem Statement

Automate the IRCTC Air flight search:

- Source: Hyderabad  
- Destination: Pune  
- Date: Today  
- Class: Business  

---

## Automation Scope

- Multi-browser support (Chrome & Edge)  
- Form filling with dynamic dropdowns and date picker  
- Screenshot capture on success/failure  
- Validation of search results (cities and date)  
- Data-driven testing using Excel  
- Rich reporting with ExtentReports  
- Page Object Model for modular code  

---

## Tech Stack

- **Java** – Core programming language  
- **Selenium WebDriver** – Used for browser automation  
- **TestNG** – Testing framework with annotations  
- **Apache POI** – For reading and writing Excel files  
- **ExtentReports** – Generates HTML reports for test execution  
- **WebDriverManager** – Manages browser driver binaries automatically  
- **Page Object Model (POM)** – Ensures clean and maintainable test structure  

---

## Project Structure
```
irctc-flight-automation/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/flightautomation/
│   │   │       ├── base/
│   │   │       ├── pages/
│   │   │       ├── util/
│   │   └── resources/
│   │       └── config.properties
│   └── test/
│       ├── java/
│       │   └── com/flightautomation/
│       │       ├── test/
│       │       └── listeners/
│       └── resources/
│           └── flightData.xlsx
├── test-output/
│   ├── ExtentReport.html
│   └── screenshots/
├── pom.xml
└── README.md
```
---
## Test Case Scenarios

### Test Case 1: Flight Search Functionality

**Objective**: Verify that a user can successfully search for flights from Hyderabad to Pune for today's date in Business class.

**Steps**:
1. Launch the IRCTC Air website.
2. Enter "Hyderabad" in the source field.
3. Enter "Pune" in the destination field.
4. Select today's date from the calendar.
5. Choose "Business" class from the dropdown.
6. Click on the "Search" button.
7. Wait for the results page to load.

**Expected Result**:
- The results page should display flights from Hyderabad to Pune.
- The selected date should match today's date.
- The class should be reflected as Business in the search summary.
- At least one flight should be listed.

**Validation**:
- Assert that the source and destination cities are correctly displayed.
- Assert that the date shown matches the selected date.
- Capture a screenshot of the results page.

---

### Test Case 2: Data-Driven Flight Search

**Objective**: Validate flight search functionality using multiple source-destination pairs from an Excel file.

**Steps**:
1. Read test data from `flightData.xlsx`.
2. For each row:
   - Enter source and destination cities.
   - Select today's date.
   - Choose Business class.
   - Perform flight search.
3. Log the number of flights found for each pair.

**Expected Result**:
- The application should handle multiple searches without failure.
- Results should be relevant to the input cities.

**Validation**:
- Assert that each search result matches the input cities.
- Log flight names and count for each test case.
- Capture screenshots for each search.

---

### Test Case 3: Result Validation

**Objective**: Ensure that the search results match the input criteria.

**Steps**:
1. Perform a flight search with known input (e.g., Hyderabad → Pune).
2. Extract flight details from the results page.
3. Validate that all flights are between the selected cities.
4. Validate that the displayed date matches the selected date.

**Expected Result**:
- All listed flights should be from Hyderabad to Pune.
- The travel date should match the selected date.

**Validation**:
- Use assertions to compare input and output values.
- Log flight names, departure times, and prices.
- Capture screenshot of the validated result.

---

## Setup Instructions

1. Clone the repository  
   git clone https://github.com/<your-username>/irctc-flight-automation.git

2. Install dependencies  
   mvn clean install  
   Or import the project into an IDE with Maven support.

3. Configure the environment  
   Modify `config.properties` for browser and URL settings.

---

## Running Tests

### From Command Line

mvn test

### Run Specific Test Class

mvn -Dtest=FlightSearchTest test

### Run with Specific Browser

Set browser in `config.properties`:

browser=chrome

### From IDE

- Right-click on `testng.xml` → Run as TestNG Suite  
- Or run any test class directly  

---

## Reports and Screenshots

- Extent Report: `test-output/ExtentReport.html`  
- Screenshots: `test-output/screenshots/flight_result_[from]_to_[to].png`  

---

## Best Practices Implemented

- Page Object Model with PageFactory  
- Explicit waits for dynamic elements  
- Excel-driven testing with Apache POI  
- Screenshot capture on failure and success  
- Integration with ExtentReports  
- Cross-browser support  
- Modular and reusable architecture



 
