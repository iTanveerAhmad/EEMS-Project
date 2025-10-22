package com.dal;

import com.domain.EmployeeProject;

import java.sql.*;
import java.util.*;

public class EmployeeProjectRepository {

    private final ResultSetMapper<EmployeeProject> mapper = rs -> new EmployeeProject(
            rs.getInt("employee_id"),
            rs.getInt("project_id"),
            rs.getInt("time_allocation_percentage")
    );

    public void assignEmployeeToProject(int employeeId, int projectId, int timeAllocation) throws SQLException {
        String sql = "INSERT INTO Employee_Project (employee_id, project_id, time_allocation_percentage) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ps.setInt(2, projectId);
            ps.setInt(3, timeAllocation);

            ps.executeUpdate();
        }
    }

    public void removeEmployeeFromProject(int employeeId, int projectId) throws SQLException {
        String sql = "DELETE FROM Employee_Project WHERE employee_id = ? AND project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ps.setInt(2, projectId);

            ps.executeUpdate();
        }
    }

    public void updateTimeAllocation(int employeeId, int projectId, int timeAllocation) throws SQLException {
        String sql = "UPDATE Employee_Project SET time_allocation_percentage = ? WHERE employee_id = ? AND project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, timeAllocation);
            ps.setInt(2, employeeId);
            ps.setInt(3, projectId);

            ps.executeUpdate();
        }
    }

    public int getTimeAllocation(int employeeId, int projectId) throws SQLException {
        String sql = "SELECT time_allocation_percentage FROM Employee_Project WHERE employee_id = ? AND project_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ps.setInt(2, projectId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("time_allocation_percentage");
                }
            }
        }
        return 0;
    }

    public List<EmployeeProject> findByProjectId(int projectId) throws SQLException {
        String sql = "SELECT * FROM Employee_Project WHERE project_id = ?";
        List<EmployeeProject> assignments = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    assignments.add(mapper.map(rs));
                }
            }
        }
        return assignments;
    }
}
