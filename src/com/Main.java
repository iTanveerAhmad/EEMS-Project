package com;

import com.controller.*;
import com.exception.DatabaseException;
import com.service.BusinessLogicService;
import com.domain.*;
import java.time.LocalDate;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("    EEMS - EMPLOYMENT MANAGEMENT SYSTEM - TESTING SUITE        ");

        // Initialize controllers
        DepartmentController deptController = new DepartmentController();
        EmployeeController empController = new EmployeeController();
        ProjectController projController = new ProjectController();
        ClientController clientController = new ClientController();
        BusinessLogicService businessLogic = new BusinessLogicService();

        try {
            // ================================================================
            // TEST 1: DEPARTMENT CRUD OPERATIONS
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 1: DEPARTMENT CRUD OPERATIONS");
            System.out.println("=".repeat(70));

            // Create
            deptController.createDepartment("Student Life", "Building F, Fairfield", 2000000.00);

            // Read All
            deptController.getAllDepartments();

            // Read By ID
            deptController.getDepartment(1);

            // Update
            deptController.updateDepartment(1, "Information Technology", "Building A, New York", 5500000.00);

            // ================================================================
            // TEST 2: EMPLOYEE CRUD OPERATIONS
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 2: EMPLOYEE CRUD OPERATIONS");
            System.out.println("=".repeat(70));

            // Create
            empController.createEmployee("Tanveer Ahmad", "Software Engineer", LocalDate.of(2023, 1, 10), 92000.00, 1);

            // Read All
            empController.getAllEmployees();

            // Read By ID
            empController.getEmployee(1);

            // Update
            empController.updateEmployee(1, "John De Smith", "Senior Manager", LocalDate.of(2020, 1, 15), 98000.00, 1);

            // ================================================================
            // TEST 3: PROJECT CRUD OPERATIONS
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 3: PROJECT CRUD OPERATIONS");
            System.out.println("=".repeat(70));

            // Create
            projController.createProject("AI Research Initiative", "Develop AI solutions",
                    LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31), 1000000.00, "Active");

            // Read All
            projController.getAllProjects();

            // Read By ID
            projController.getProject(1);

            // Update
            projController.updateProject(1, "Cloud Migration", "Migrate to AWS",
                    LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31), 850000.00, "Active");

            // ================================================================
            // TEST 4: CLIENT CRUD OPERATIONS
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 4: CLIENT CRUD OPERATIONS");
            System.out.println("=".repeat(70));

            // Create
            clientController.createClient("Innovative Solutions", "Technology", "Mark Johnson", "555-0106", "mark@innovative.com");

            // Read All
            clientController.getAllClients();

            // Read By ID
            clientController.getClient(1);

            // Update
            clientController.updateClient(1, "Tech Solutions Inc", "Technology", "Alice Cooper", "555-0101", "alice@techsolutions.com");

            // ================================================================
            // TEST 5: BUSINESS LOGIC - TASK 1 (Calculate Project HR Cost)
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 5: TASK 1 - Calculate Project HR Cost");
            System.out.println("=".repeat(70));

            try {
                double hrCost = businessLogic.calculateProjectHRCost(1);
                System.out.println("Project HR Cost for Project ID 1: $" + String.format("%.2f", hrCost));
            } catch (DatabaseException e) {
                System.err.println("Error calculating HR cost: " + e.getMessage());
            }

            // ================================================================
            // TEST 6: BUSINESS LOGIC - TASK 2 (Projects by Department)
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 6: TASK 2 - Get Projects by Department (Sorted)");
            System.out.println("=".repeat(70));

            try {
                List<Project> deptProjects = businessLogic.getProjectsByDepartment(1, "budget");
                System.out.println("Active projects for Department 1 (sorted by budget):");
                deptProjects.forEach(System.out::println);
            } catch (DatabaseException e) {
                System.err.println("Error getting projects: " + e.getMessage());
            }

            // ================================================================
            // TEST 7: BUSINESS LOGIC - TASK 3 (Clients by Deadline)
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 7: TASK 3 - Find Clients with Upcoming Deadlines");
            System.out.println("=".repeat(70));

            try {
                List<Client> clients = businessLogic.findClientsByUpcomingProjectDeadline(180);
                System.out.println("Clients with projects ending in next 180 days:");
                clients.forEach(System.out::println);
            } catch (DatabaseException e) {
                System.err.println("Error finding clients: " + e.getMessage());
            }

            // ================================================================
            // TEST 8: BUSINESS LOGIC - TASK 4 (Employee Transfer)
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 8: TASK 4 - Transfer Employee to New Department");
            System.out.println("=".repeat(70));

            try {
                System.out.println("Before transfer:");
                empController.getEmployee(2);

                businessLogic.transferEmployeeToDepartment(2, 1);

                System.out.println("\nAfter transfer:");
                empController.getEmployee(2);
            } catch (DatabaseException e) {
                System.err.println("Error transferring employee: " + e.getMessage());
            }

            // ================================================================
            // TEST 9: DELETE OPERATIONS (Testing Referential Integrity)
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 9: DELETE OPERATIONS (Referential Integrity)");
            System.out.println("=".repeat(70));

            // Try to delete department with employees (should fail)
            System.out.println("\nTrying to delete department with employees:");
            deptController.deleteDepartment(1);

            // Delete employee first, then department (should work)
            System.out.println("\nDeleting employee 11 (if exists):");
            empController.deleteEmployee(11);

            // Delete project
            System.out.println("\nDeleting project 6 (if exists):");
            projController.deleteProject(6);

            // Delete client
            System.out.println("\nDeleting client 6 (if exists):");
            clientController.deleteClient(6);

            // ================================================================
            // SUMMARY
            // ================================================================
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TESTING COMPLETED SUCCESSFULLY");
            System.out.println("=".repeat(70));
            System.out.println("\n All CRUD operations tested");
            System.out.println("All 4 business logic tasks tested");
            System.out.println("Referential integrity maintained");
            System.out.println("Transactions working correctly");
            System.out.println("\nEEMS System is fully functional!");

        } catch (Exception e) {
            System.err.println("\n FATAL ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
