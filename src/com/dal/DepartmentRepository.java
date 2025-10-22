package com.dal;

import com.domain.Department;

import java.sql.*;
import java.util.*;

public class DepartmentRepository implements GenericRepository<Department> {

    // Lambda - ResultSet mapper
    private final ResultSetMapper<Department> mapper = rs -> new Department(
            rs.getInt("department_id"),
            rs.getString("name"),
            rs.getString("location"),
            rs.getDouble("annual_budget")
    );

    @Override
    public void create(Department dept) throws SQLException {
        String checkSql = "SELECT COUNT(*) FROM department WHERE name = ?";
        String insertSql = "INSERT INTO department (name, location, annual_budget) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql);
             PreparedStatement insertStmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {

            checkStmt.setString(1, dept.getName());
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                throw new SQLException("Department name already exists: " + dept.getName());
            }

            insertStmt.setString(1, dept.getName());
            insertStmt.setString(2, dept.getLocation());
            insertStmt.setDouble(3, dept.getAnnualBudget());
            insertStmt.executeUpdate();

            try (ResultSet genKeys = insertStmt.getGeneratedKeys()) {
                if (genKeys.next()) {
                    dept.setDepartmentId(genKeys.getInt(1));
                }
            }
        }
    }

    @Override
    public Optional<Department> findById(int id) throws SQLException {
        String sql = "SELECT * FROM Department WHERE department_id = ?";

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
    public List<Department> findAll() throws SQLException {
        String sql = "SELECT * FROM Department";
        List<Department> departments = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                departments.add(mapper.map(rs));
            }
        }
        return departments;
    }

    @Override
    public void update(Department dept) throws SQLException {
        String sql = "UPDATE Department SET name = ?, location = ?, annual_budget = ? WHERE department_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dept.getName());
            ps.setString(2, dept.getLocation());
            ps.setDouble(3, dept.getAnnualBudget());
            ps.setInt(4, dept.getDepartmentId());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        // Check if department has employees
        String checkSql = "SELECT COUNT(*) FROM Employee WHERE department_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {

            checkPs.setInt(1, id);
            try (ResultSet rs = checkPs.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    throw new SQLException("Cannot delete department with employees. Transfer employees first.");
                }
            }

            String deleteSql = "DELETE FROM Department WHERE department_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }
    }
}
