# Ditto Insurance UI Automation Framework



## Overview



This project automates the health insurance premium calculation flow on the Ditto Insurance website using Selenium WebDriver, Java, TestNG, and the Page Object Model (POM).



## Tech Stack



- Java

- Selenium WebDriver

- TestNG

- Maven

- WebDriverManager

- Extent Reports

- Git & GitHub



## Framework Design



- Page Object Model (POM)

- BaseTest for common setup and teardown

- DriverFactory for WebDriver management

- Utility classes for screenshots and reporting

- TestNG Listeners for reporting



## Project Structure



```

src

├── main

│   └── java

│       ├── base

│       ├── pages

│       └── utils

│

└── test

    └── java

        └── tests

```



## Test Scenario



Automates the following flow:



1. Open Ditto Insurance website

2. Select Health Insurance

3. Select HDFC ERGO

4. Enter policy details

5. Enter member details

6. Enter age and pincode

7. Calculate premium

8. Validate premium page

9. Verify cover amount



## Features



- Selenium WebDriver automation

- Page Object Model

- Reusable DriverFactory

- Extent HTML Reports

- Screenshot utility

- TestNG framework

- Maven build support



## How to Run



Clone the repository:



```bash

git clone git@github.com:m748130/Ditoo-insurance.git

```



Navigate to the project:



```bash

cd Ditoo-insurance

```



Run the tests:



```bash

mvn clean test

```



## Reports



After execution, the Extent HTML report is generated inside the `Reports` folder.



## Author



Meghana Bodapati