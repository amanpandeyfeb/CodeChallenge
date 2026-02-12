# BIG COMPANY Organizational Structure Analyzer

This project analyzes the organizational structure of a company based on employee data provided in a CSV file. It ensures that managers earn the appropriate salary relative to their direct subordinates and identifies employees with long reporting lines.

## Project Structure

```
big-company-org-analyzer
├── pom.xml
├── README.md
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── bigcompany
│   │   │           └── organalyzer
│   │   │               ├── App.java
│   │   │               ├── model
│   │   │               │   └── Employee.java
│   │   │               ├── parser
│   │   │               │   └── CsvEmployeeParser.java
│   │   │               ├── service
│   │   │               │   └── OrganizationAnalyzer.java
│   │   │               ├── reporter
│   │   │               │   └── ConsoleReporter.java
│   │   │               └── util
│   │   │                   └── CsvUtils.java
│   │   └── resources
│   │       └── employees.csv
│   └── test
│       └── java
│           └── com
│               └── bigcompany
│                   └── organalyzer
│                       ├── OrganizationAnalyzerTest.java
│                       └── CsvEmployeeParserTest.java
```

## Requirements

- Java SE (any version)
- Maven for project structure and build
- JUnit for testing

## Features

1. **Salary Compliance Check**: The application checks if each manager earns at least 20% more than the average salary of their direct subordinates, but no more than 50% more.
2. **Reporting Line Analysis**: It identifies employees who have more than 4 managers between them and the CEO.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) installed on your machine.
- Maven installed for building the project.

### Building the Project

To build the project, navigate to the project directory and run:

```
mvn clean install
```

### Running the Application

To run the application, execute the following command:

```
mvn exec:java -Dexec.mainClass="com.bigcompany.organalyzer.App"
```

### Running Tests

To run the unit tests, use the following command:

```
mvn test
```

## CSV File Format

The employee data should be structured in the following format:

```
Id,firstName,lastName,salary,managerId
123,Joe,Doe,60000,
124,Martin,Chekov,45000,123
125,Bob,Ronstad,47000,123
300,Alice,Hasacat,50000,124
305,Brett,Hardleaf,34000,300
```

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.