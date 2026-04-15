# lambdatest-assignment
# TestMu AI Selenium 101 Certification Assignment

## Project Overview
This project automates 3 test scenarios on the TestMu AI Selenium Playground using Selenium WebDriver, TestNG, and Maven.

## Tech Stack
- Language: Java
- Framework: TestNG
- Build Tool: Maven
- Grid: TestMu AI (LambdaTest backend)
- Parallel Execution: 2 browsers/OS combinations

## How to Run the Tests

```bash
# Run all tests in parallel
mvn test -DsuiteXmlFile=testng.xml

Test Execution Details

Parallel Execution: parallel="tests" thread-count="2"
Browser/OS Combinations:
Windows 11 + Chrome (latest)
macOS Sequoia + Safari (latest)

Capabilities Enabled: Network logs, Video recording, Screenshots, Console logs
Locators Used: LinkText, ID, CSS Selector, XPath (more than 3 types as required)

