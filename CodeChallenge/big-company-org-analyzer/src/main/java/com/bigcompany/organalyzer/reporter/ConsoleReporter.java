package com.bigcompany.organalyzer.reporter;

import com.bigcompany.organalyzer.model.Employee;
import java.util.List;

public class ConsoleReporter {

    public void reportSalaryIssues(List<Employee> employees) {
        for (Employee employee : employees) {
            if (employee.getManagerId() != null) {
                double averageSubordinateSalary = calculateAverageSubordinateSalary(employee, employees);
                double minRequiredSalary = averageSubordinateSalary * 1.2;
                double maxAllowedSalary = averageSubordinateSalary * 1.5;

                if (employee.getSalary() < minRequiredSalary) {
                    System.out.printf("Manager %s %s earns less than required by: %.2f%n", 
                                      employee.getFirstName(), employee.getLastName(), 
                                      minRequiredSalary - employee.getSalary());
                } else if (employee.getSalary() > maxAllowedSalary) {
                    System.out.printf("Manager %s %s earns more than allowed by: %.2f%n", 
                                      employee.getFirstName(), employee.getLastName(), 
                                      employee.getSalary() - maxAllowedSalary);
                }
            }
        }
    }

    public void reportLongReportingLines(List<Employee> employees) {
        for (Employee employee : employees) {
            int reportingLineLength = calculateReportingLineLength(employee, employees);
            if (reportingLineLength > 4) {
                System.out.printf("Employee %s %s has a reporting line too long by: %d%n", 
                                  employee.getFirstName(), employee.getLastName(), 
                                  reportingLineLength - 4);
            }
        }
    }

    private double calculateAverageSubordinateSalary(Employee manager, List<Employee> employees) {
        return employees.stream()
                .filter(e -> e.getManagerId() != null && e.getManagerId().equals(manager.getId()))
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
    }

    private int calculateReportingLineLength(Employee employee, List<Employee> employees) {
        int length = 0;
        while (employee.getManagerId() != null) {
            length++;
            employee = employees.stream()
                    .filter(e -> e.getId().equals(employee.getManagerId()))
                    .findFirst()
                    .orElse(null);
            if (employee == null) break;
        }
        return length;
    }
}