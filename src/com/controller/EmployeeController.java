package com.controller;

import com.domain.Employee;
import com.exception.DatabaseException;
import com.exception.EmployeeException;
import com.service.EmployeeService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class EmployeeController {
    private EmployeeService service = new EmployeeService();

    public void createEmployee(String fullName, String title, LocalDate hireDate, double salary, int deptId) {
        try {
            Employee emp = new Employee(fullName, title, hireDate, salary, deptId);
            service.createEmployee(emp);
            System.out.println("Employee created successfully: " + emp);
        } catch (EmployeeException | DatabaseException e) {
            throw new RuntimeException(e);
        }
    }

    public void getEmployee(int id) {
        try {
            Optional<Employee> emp = service.getEmployeeById(id);
            if (emp.isPresent()) {
                System.out.println("Employee found: " + emp.get());
            } else {
                System.out.println("Employee not found with ID: " + id);
            }
        } catch (DatabaseException e) {
            System.err.println("Error retrieving employee: " + e.getMessage());
        }
    }

    public void getAllEmployees() {
        try {
            List<Employee> employees = service.getAllEmployees();
            System.out.println("\n=== ALL EMPLOYEES ===");
            employees.forEach(System.out::println);
        } catch (DatabaseException e) {
            System.err.println("Error retrieving employees: " + e.getMessage());
        }
    }

    public void updateEmployee(int id, String fullName, String title, LocalDate hireDate, double salary, int deptId) {
        try {
            Employee emp = new Employee(id, fullName, title, hireDate, salary, deptId);
            service.updateEmployee(emp);
            System.out.println("Employee updated successfully");
        } catch (EmployeeException | DatabaseException e) {
            System.err.println("Error updating employee: " + e.getMessage());
        }
    }

    public void deleteEmployee(int id) {
        try {
            service.deleteEmployee(id);
            System.out.println("Employee deleted successfully");
        } catch (DatabaseException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
        }
    }
}
