# BIG COMPANY Organizational Structure Analyzer

This project analyzes the organizational structure of a company based on employee data provided in a CSV file. It ensures that managers earn the appropriate salary relative to their direct subordinates and identifies employees with long reporting lines.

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
