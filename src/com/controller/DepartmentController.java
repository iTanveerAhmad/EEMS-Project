package com.controller;

import com.domain.Department;
import com.exception.DatabaseException;
import com.exception.DepartmentException;
import com.service.DepartmentService;

import java.util.Optional;

public class DepartmentController {

    private DepartmentService service = new DepartmentService();

    public void createDepartment(String name, String location, double budget) {
        try {
            Department dept = new Department(name, location, budget);
            service.createDepartment(dept);
            System.out.println("Department created successfully: " + dept);
        } catch (DepartmentException e) {
            System.err.println("Validation Error: " + e.getMessage());
        } catch (DatabaseException e) {
            System.err.println("Database Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void getDepartment(int id) {
        try {
            Optional<Department> dept = service.getDepartmentById(id);
            if (dept.isPresent()) {
                System.out.println("Department found: " + dept.get());
            } else {
                System.out.println("Department not found with ID: " + id);
            }
        } catch (DatabaseException e) {
            System.err.println("Database Error: " + e.getMessage());
        }
    }

    public void deleteDepartment(int id) {
        try {
            service.deleteDepartment(id);
            System.out.println("Department deleted successfully");
        } catch (DepartmentException e) {
            System.err.println("Business Rule Error: " + e.getMessage());
        } catch (DatabaseException e) {
            System.err.println("Database Error: " + e.getMessage());
        }
    }

    public void getAllDepartments() {
        try {
            service.getAllDepartments();
            System.out.println("Department deleted successfully");
        } catch (DatabaseException e) {
            System.err.println("Database Error: " + e.getMessage());
        }
    }


    public void updateDepartment(int id, String department, String location, double budget) {
        try {
            Department dept = new Department(id,department, location, budget);
            service.updateDepartment(dept);
            System.out.println("Department deleted successfully");
        } catch (DatabaseException e) {
            System.err.println("Database Error: " + e.getMessage());
        } catch (DepartmentException e) {
            throw new RuntimeException("Department Exception: "+e);
        }
    }
}