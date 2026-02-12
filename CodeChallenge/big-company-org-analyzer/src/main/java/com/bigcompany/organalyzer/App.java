package com.bigcompany.organalyzer;

import java.io.IOException;
import java.util.List;

import com.bigcompany.organalyzer.model.Employee;
import com.bigcompany.organalyzer.parser.CsvEmployeeParser;
import com.bigcompany.organalyzer.service.OrganizationAnalyzer;
import com.bigcompany.organalyzer.reporter.ConsoleReporter;

public class App {
    public static void main(String[] args) {
        CsvEmployeeParser parser = new CsvEmployeeParser("src/main/resources/employees.csv");
        OrganizationAnalyzer analyzer = new OrganizationAnalyzer();
        ConsoleReporter reporter = new ConsoleReporter();

        try {
            List<Employee> employees = parser.parse();
            analyzer.analyze(employees);
            reporter.report(analyzer.getSalaryIssues(), analyzer.getLongReportingLines());
        } catch (IOException e) {
            System.err.println("Error reading the CSV file: " + e.getMessage());
        }
    }
}