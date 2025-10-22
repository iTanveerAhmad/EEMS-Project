package com.service;

import com.dal.EmployeeRepository;
import com.domain.Employee;
import com.exception.DatabaseException;
import com.exception.EmployeeException;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class EmployeeService {

    private EmployeeRepository repository = new EmployeeRepository();

    public void createEmployee(Employee employee) throws EmployeeException, DatabaseException {
        try {
            // Validation
            if (employee.getFullName() == null || employee.getFullName().trim().isEmpty()) {
                throw new EmployeeException("Employee name cannot be empty");
            }
            if (employee.getSalary() < 0) {
                throw new EmployeeException("Salary cannot be negative");
            }
            if (employee.getDepartmentId() <= 0) {
                throw new EmployeeException("Invalid department ID");
            }

            repository.create(employee);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while creating employee", e);
        }
    }

    public Optional<Employee> getEmployeeById(int id) throws DatabaseException {
        try {
            return repository.findById(id);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while retrieving employee", e);
        }
    }

    public List<Employee> getAllEmployees() throws DatabaseException {
        try {
            return repository.findAll();
        } catch (SQLException e) {
            throw new DatabaseException("Database error while retrieving employees", e);
        }
    }

    public void updateEmployee(Employee employee) throws EmployeeException, DatabaseException {
        try {
            if (employee.getEmployeeId() <= 0) {
                throw new EmployeeException("Invalid employee ID");
            }
            repository.update(employee);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while updating employee", e);
        }
    }

    public void deleteEmployee(int id) throws DatabaseException {
        try {
            repository.delete(id);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while deleting employee", e);
        }
    }

    public List<Employee> getEmployeesByProject(int projectId) throws DatabaseException {
        try {
            return repository.findByProjectId(projectId);
        } catch (SQLException e) {
            throw new DatabaseException("Database error while retrieving employees by project", e);
        }
    }
}
