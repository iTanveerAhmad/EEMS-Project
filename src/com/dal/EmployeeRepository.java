package com.dal;

import com.domain.Employee;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class EmployeeRepository implements GenericRepository<Employee> {

    private final ResultSetMapper<Employee> mapper = rs -> new Employee(
            rs.getInt("employee_id"),
            rs.getString("full_name"),
            rs.getString("title"),
            rs.getDate("hire_date").toLocalDate(),
            rs.getDouble("salary"),
            rs.getInt("department_id")
    );

    @Override
    public void create(Employee emp) throws SQLException {
        String sql = "INSERT INTO Employee (full_name, title, hire_date, salary, department_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, emp.getFullName());
            ps.setString(2, emp.getTitle());
            ps.setDate(3, Date.valueOf(emp.getHireDate()));
            ps.setDouble(4, emp.getSalary());
            ps.setInt(5, emp.getDepartmentId());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    emp.setEmployeeId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Optional<Employee> findById(int id) throws SQLException {
        String sql = "SELECT * FROM Employee WHERE employee_id = ?";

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
    public List<Employee> findAll() throws SQLException {
        String sql = "SELECT * FROM Employee";
        List<Employee> employees = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                employees.add(mapper.map(rs));
            }
        }
        return employees;
    }

    @Override
    public void update(Employee emp) throws SQLException {
        String sql = "UPDATE Employee SET full_name = ?, title = ?, hire_date = ?, salary = ?, department_id = ? WHERE employee_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getFullName());
            ps.setString(2, emp.getTitle());
            ps.setDate(3, Date.valueOf(emp.getHireDate()));
            ps.setDouble(4, emp.getSalary());
            ps.setInt(5, emp.getDepartmentId());
            ps.setInt(6, emp.getEmployeeId());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Employee WHERE employee_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Additional method for project assignment
    public List<Employee> findByProjectId(int projectId) throws SQLException {
        String sql = "SELECT e.* FROM Employee e " +
                "JOIN Employee_Project ep ON e.employee_id = ep.employee_id " +
                "WHERE ep.project_id = ?";
        List<Employee> employees = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    employees.add(mapper.map(rs));
                }
            }
        }
        return employees;
    }
}
