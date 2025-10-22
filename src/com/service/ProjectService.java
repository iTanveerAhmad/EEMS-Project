package com.service;


import com.dal.ProjectRepository;
import com.domain.Project;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProjectService {


    private ProjectRepository repository = new ProjectRepository();

    public void createProject(Project project) throws SQLException {
        if (project.getName() == null || project.getName().trim().isEmpty()) {
            throw new SQLException("Project name cannot be empty");
        }
        if (project.getEndDate().isBefore(project.getStartDate())) {
            throw new SQLException("End date cannot be before start date");
        }
        repository.create(project);
    }

    public Optional<Project> getProjectById(int id) throws SQLException {
        return repository.findById(id);
    }

    public List<Project> getAllProjects() throws SQLException {
        return repository.findAll();
    }

    public void updateProject(Project project) throws SQLException {
        repository.update(project);
    }

    public void deleteProject(int id) throws SQLException {
        repository.delete(id);
    }
}
