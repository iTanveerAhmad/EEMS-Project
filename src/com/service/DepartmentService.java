package com.service;


import com.dal.DepartmentRepository;
import com.domain.Department;
import com.exception.DatabaseException;
import com.exception.DepartmentException;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class DepartmentService {

    private DepartmentRepository repository = new DepartmentRepository();

    public void createDepartment(Department department) throws DepartmentException, DatabaseException {
        try {
            // Validation
            if (department.getName() == null || department.getName().trim().isEmpty()) {
                throw new DepartmentException("Department name cannot be empty");
            }
            if (department.getAnnualBudget() < 0) {
                throw new DepartmentException("Annual budget cannot be negative");
            }

            repository.create(department);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while creating department", e);

        }
    }

    public Optional<Department> getDepartmentById(int id) throws DatabaseException {
        try {
            return repository.findById(id);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while retrieving department", e);
        }
    }

    public List<Department> getAllDepartments() throws DatabaseException {
        try {
            return repository.findAll();
        } catch (SQLException e) {
            throw new DatabaseException("Database error while retrieving departments", e);
        }
    }

    public void updateDepartment(Department department) throws DepartmentException, DatabaseException {
        try {
            if (department.getDepartmentId() <= 0) {
                throw new DepartmentException("Invalid department ID");
            }
            repository.update(department);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while updating department", e);
        }
    }

    public void deleteDepartment(int id) throws DepartmentException, DatabaseException {
        try {
            repository.delete(id);
        } catch (SQLException e) {
            // Check if it's a referential integrity violation
            if (e.getMessage().contains("employees")) {
                throw new DepartmentException("Cannot delete department with employees", e);
            }
            throw new DatabaseException("Database error while deleting department", e);
        }
    }
}