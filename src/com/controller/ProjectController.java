package com.controller;

import com.domain.Project;
import com.service.ProjectService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ProjectController {

    private ProjectService service = new ProjectService();

    public void createProject(String name, String description, LocalDate startDate, LocalDate endDate, double budget, String status) {
        try {
            Project project = new Project(name, description, startDate, endDate, budget, status);
            service.createProject(project);
            System.out.println("Project created successfully: " + project);
        } catch (SQLException e) {
            System.err.println("Error creating project: " + e.getMessage());
        }
    }

    public void getProject(int id) {
        try {
            Optional<Project> project = service.getProjectById(id);
            if (project.isPresent()) {
                System.out.println("Project found: " + project.get());
            } else {
                System.out.println("Project not found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving project: " + e.getMessage());
        }
    }

    public void getAllProjects() {
        try {
            List<Project> projects = service.getAllProjects();
            System.out.println("\n=== ALL PROJECTS ===");
            projects.forEach(System.out::println);
        } catch (SQLException e) {
            System.err.println("Error retrieving projects: " + e.getMessage());
        }
    }

    public void updateProject(int id, String name, String description, LocalDate startDate, LocalDate endDate, double budget, String status) {
        try {
            Project project = new Project(id, name, description, startDate, endDate, budget, status);
            service.updateProject(project);
            System.out.println("Project updated successfully");
        } catch (SQLException e) {
            System.err.println("Error updating project: " + e.getMessage());
        }
    }

    public void deleteProject(int id) {
        try {
            service.deleteProject(id);
            System.out.println("Project deleted successfully");
        } catch (SQLException e) {
            System.err.println("Error deleting project: " + e.getMessage());
        }
    }
}
