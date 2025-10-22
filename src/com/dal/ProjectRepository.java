package com.dal;

import com.domain.Project;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class ProjectRepository implements GenericRepository<Project> {

    private final ResultSetMapper<Project> mapper = rs -> new Project(
            rs.getInt("project_id"),
            rs.getString("name"),
            rs.getString("description"),
            rs.getDate("start_date").toLocalDate(),
            rs.getDate("end_date").toLocalDate(),
            rs.getDouble("budget"),
            rs.getString("status")
    );

    @Override
    public void create(Project project) throws SQLException {
        String sql = "INSERT INTO Project (name, description, start_date, end_date, budget, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, project.getName());
            ps.setString(2, project.getDescription());
            ps.setDate(3, Date.valueOf(project.getStartDate()));
            ps.setDate(4, Date.valueOf(project.getEndDate()));
            ps.setDouble(5, project.getBudget());
            ps.setString(6, project.getStatus());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    project.setProjectId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Optional<Project> findById(int id) throws SQLException {
        String sql = "SELECT * FROM Project WHERE project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapper.map(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Project> findAll() throws SQLException {
        String sql = "SELECT * FROM Project";
        List<Project> projects = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                projects.add(mapper.map(rs));
            }
        }
        return projects;
    }

    @Override
    public void update(Project project) throws SQLException {
        String sql = "UPDATE Project SET name = ?, description = ?, start_date = ?, end_date = ?, budget = ?, status = ? WHERE project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, project.getName());
            ps.setString(2, project.getDescription());
            ps.setDate(3, Date.valueOf(project.getStartDate()));
            ps.setDate(4, Date.valueOf(project.getEndDate()));
            ps.setDouble(5, project.getBudget());
            ps.setString(6, project.getStatus());
            ps.setInt(7, project.getProjectId());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Project WHERE project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Find projects by department
    public List<Project> findByDepartmentId(int departmentId, String sortBy) throws SQLException {
        String sql = "SELECT p.* FROM Project p " +
                "JOIN Project_Department pd ON p.project_id = pd.project_id " +
                "WHERE pd.department_id = ? AND p.status = 'Active' " +
                "ORDER BY " + sortBy;

        List<Project> projects = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    projects.add(mapper.map(rs));
                }
            }
        }
        return projects;
    }

    // Find projects ending within days
    public List<Project> findProjectsEndingWithinDays(int days) throws SQLException {
        String sql = "SELECT * FROM Project WHERE end_date BETWEEN CURRENT_DATE AND CURRENT_DATE + INTERVAL '" + days + " days'";

        List<Project> projects = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                projects.add(mapper.map(rs));
            }
        }
        return projects;
    }
}
