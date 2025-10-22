package com;

import com.controller.*;
import com.exception.DatabaseException;
import com.exception.DepartmentException;
import com.exception.EmployeeException;
import com.service.BusinessLogicService;
import com.dal.EmployeeProjectRepository;
import java.sql.SQLException;

public class EEMSTest {

    public static void main(String[] args) throws DatabaseException {
        System.out.println("=== EEMS ADDITIONAL TESTS ===\n");

        testEmployeeProjectAssignment();
        testBusinessLogicTasks();
    }

    private static void testEmployeeProjectAssignment() {
        System.out.println("--- Testing Employee-Project Assignment ---");

        EmployeeProjectRepository empProjRepo = new EmployeeProjectRepository();

        try {
            // Assign employee to project
            empProjRepo.assignEmployeeToProject(1, 1, 50);
            System.out.println("✓ Employee assigned to project");

            // Get time allocation
            int allocation = empProjRepo.getTimeAllocation(1, 1);
            System.out.println("✓ Time allocation: " + allocation + "%");

            // Update time allocation
            empProjRepo.updateTimeAllocation(1, 1, 60);
            System.out.println("✓ Time allocation updated");

        } catch (SQLException e) {
            System.err.println("✗ Error: " + e.getMessage());
        }
    }

    private static void testBusinessLogicTasks() throws DatabaseException {
        System.out.println("\n--- Testing All 4 Business Logic Tasks ---");

        BusinessLogicService service = new BusinessLogicService();

        try {
            // Task 1
            System.out.println("\nTask 1: Calculate HR Cost");
            double cost = service.calculateProjectHRCost(1);
            System.out.println("HR Cost: $" + String.format("%.2f", cost));

            // Task 2
            System.out.println("\nTask 2: Projects by Department");
            service.getProjectsByDepartment(1, "budget").forEach(System.out::println);

            // Task 3
            System.out.println("\nTask 3: Clients with Upcoming Deadlines");
            service.findClientsByUpcomingProjectDeadline(180).forEach(System.out::println);

            // Task 4
            System.out.println("\nTask 4: Transfer Employee");
            service.transferEmployeeToDepartment(3, 2);

            System.out.println("\n✓ All tasks completed successfully!");

        } catch (EmployeeException | DepartmentException e) {
            throw new RuntimeException(e);
        }
    }
}
