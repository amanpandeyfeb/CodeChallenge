package com.bigcompany.organalyzer.service;

import com.bigcompany.organalyzer.model.Employee;
import java.util.*;
import java.util.stream.Collectors;

public class OrganizationAnalyzer {

    private List<Employee> employees;

    public OrganizationAnalyzer(List<Employee> employees) {
        this.employees = employees;
    }

    public void analyze() {
        checkManagerSalaries();
        checkLongReportingLines();
    }

    private void checkManagerSalaries() {
        Map<Integer, List<Employee>> managerMap = new HashMap<>();

        for (Employee employee : employees) {
            if (employee.getManagerId() != null) {
                managerMap.computeIfAbsent(employee.getManagerId(), k -> new ArrayList<>()).add(employee);
            }
        }

        for (Employee manager : employees) {
            if (manager.getManagerId() == null) continue; // Skip CEO
            List<Employee> subordinates = managerMap.get(manager.getId());
            if (subordinates != null && !subordinates.isEmpty()) {
                double averageSalary = subordinates.stream().mapToDouble(Employee::getSalary).average().orElse(0);
                double minRequiredSalary = averageSalary * 1.2;
                double maxAllowedSalary = averageSalary * 1.5;

                if (manager.getSalary() < minRequiredSalary) {
                    System.out.printf("Manager %s %s earns less than required by %.2f\n", 
                                      manager.getFirstName(), manager.getLastName(), 
                                      minRequiredSalary - manager.getSalary());
                } else if (manager.getSalary > maxAllowedSalary) {
                    System.out.printf("Manager %s %s earns more than allowed by %.2f\n", 
                                      manager.getFirstName(), manager.getLastName(), 
                                      manager.getSalary() - maxAllowedSalary);
                }
            }
        }
    }

    private void checkLongReportingLines() {
        Map<Integer, List<Integer>> reportingLines = new HashMap<>();
        for (Employee employee : employees) {
            if (employee.getManagerId() != null) {
                reportingLines.computeIfAbsent(employee.getManagerId(), k -> new ArrayList<>()).add(employee.getId());
            }
        }

        for (Employee employee : employees) {
            if (employee.getManagerId() == null) continue; // Skip CEO
            int depth = getReportingDepth(employee.getId(), reportingLines);
            if (depth > 4) {
                System.out.printf("Employee %s %s has a reporting line too long by %d levels\n", 
                                  employee.getFirstName(), employee.getLastName(), 
                                  depth - 4);
            }
        }
    }

    private int getReportingDepth(int employeeId, Map<Integer, List<Integer>> reportingLines) {
        int depth = 0;
        while (reportingLines.containsKey(employeeId)) {
            depth++;
            employeeId = reportingLines.get(employeeId).get(0); // Assuming single reporting line for simplicity
        }
        return depth;
    }
}