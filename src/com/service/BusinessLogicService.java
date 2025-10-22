package com.service;

import com.dal.*;
import com.domain.*;
import com.exception.DatabaseException;
import com.exception.DepartmentException;
import com.exception.EmployeeException;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class BusinessLogicService {
    
    private EmployeeRepository employeeRepo = new EmployeeRepository();
    private ProjectRepository projectRepo = new ProjectRepository();
    private ClientRepository clientRepo = new ClientRepository();
    private EmployeeProjectRepository empProjRepo = new EmployeeProjectRepository();
    private DepartmentRepository deptRepo = new DepartmentRepository();

    // TASK 1: Calculate Project HR Cost
    public double calculateProjectHRCost(int projectId) throws DatabaseException {
        try {
            // Get project
            Optional<Project> projectOpt = projectRepo.findById(projectId);
            if (!projectOpt.isPresent()) {
                throw new DatabaseException("Project not found with ID: " + projectId);
            }

            Project project = projectOpt.get();

            // Calculate duration in months
            long days = ChronoUnit.DAYS.between(project.getStartDate(), project.getEndDate());
            int months = (int) Math.ceil(days / 30.0);

            // Get employees assigned to project
            List<EmployeeProject> assignments = empProjRepo.findByProjectId(projectId);

            // Calculate cost using Lambda and Streams
            double totalCost = assignments.stream()
                    .mapToDouble(assignment -> {
                        try {
                            Employee emp = employeeRepo.findById(assignment.getEmployeeId()).orElse(null);
                            if (emp != null) {
                                double monthlySalary = emp.getSalary() / 12.0;
                                double allocationFactor = assignment.getTimeAllocationPercentage() / 100.0;
                                return monthlySalary * months * allocationFactor;
                            }
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                        return 0.0;
                    })
                    .sum();

            return totalCost;
        } catch (SQLException e) {
            throw new DatabaseException("Error calculating project HR cost", e);
        }
    }

    // TASK 2: Get Projects by Department
    public List<Project> getProjectsByDepartment(int departmentId, String sortBy) throws DatabaseException {
        try {
            List<String> validSortFields = Arrays.asList("budget", "end_date", "name", "start_date");
            if (!validSortFields.contains(sortBy)) {
                sortBy = "budget";
            }
            return projectRepo.findByDepartmentId(departmentId, sortBy);
        } catch (SQLException e) {
            throw new DatabaseException("Error getting projects by department", e);
        }
    }

    // TASK 3: Find Clients by Deadline
    public List<Client> findClientsByUpcomingProjectDeadline(int daysUntilDeadline) throws DatabaseException {
        try {
            List<Project> upcomingProjects = projectRepo.findProjectsEndingWithinDays(daysUntilDeadline);

            Set<Integer> clientIds = new HashSet<>();
            List<Client> clients = new ArrayList<>();

            for (Project project : upcomingProjects) {
                List<Client> projectClients = clientRepo.findByProjectId(project.getProjectId());
                projectClients.stream()
                        .filter(client -> !clientIds.contains(client.getClientId()))
                        .forEach(client -> {
                            clientIds.add(client.getClientId());
                            clients.add(client);
                        });
            }

            return clients;
        } catch (SQLException e) {
            throw new DatabaseException("Error finding clients by deadline", e);
        }
    }

    // TASK 4: Transfer Employee (Transaction)
    public void transferEmployeeToDepartment(int employeeId, int newDepartmentId)
            throws EmployeeException, DepartmentException, DatabaseException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // Validate employee
            Optional<Employee> empOpt = employeeRepo.findById(employeeId);
            if (!empOpt.isPresent()) {
                throw new EmployeeException("Employee not found with ID: " + employeeId);
            }

            // Validate department
            Optional<Department> deptOpt = deptRepo.findById(newDepartmentId);
            if (!deptOpt.isPresent()) {
                throw new DepartmentException("Department not found with ID: " + newDepartmentId);
            }

            Employee employee = empOpt.get();

            // Check if already in same department
            if (employee.getDepartmentId() == newDepartmentId) {
                throw new EmployeeException("Employee is already in this department");
            }

            // Update
            employee.setDepartmentId(newDepartmentId);
            employeeRepo.update(employee);

            conn.commit();
            System.out.println("✓ Employee transferred successfully");

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw new DatabaseException("Database error during employee transfer", e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}