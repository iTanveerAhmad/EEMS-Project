package com.dal;


import com.domain.Client;

import java.sql.*;
import java.util.*;

public class ClientRepository implements GenericRepository<Client> {

    private final ResultSetMapper<Client> mapper = rs -> new Client(
            rs.getInt("client_id"),
            rs.getString("name"),
            rs.getString("industry"),
            rs.getString("contact_person"),
            rs.getString("phone"),
            rs.getString("email")
    );

    @Override
    public void create(Client client) throws SQLException {
        String sql = "INSERT INTO Client (name, industry, contact_person, phone, email) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, client.getName());
            ps.setString(2, client.getIndustry());
            ps.setString(3, client.getContactPerson());
            ps.setString(4, client.getPhone());
            ps.setString(5, client.getEmail());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    client.setClientId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Optional<Client> findById(int id) throws SQLException {
        String sql = "SELECT * FROM Client WHERE client_id = ?";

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
    public List<Client> findAll() throws SQLException {
        String sql = "SELECT * FROM Client";
        List<Client> clients = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                clients.add(mapper.map(rs));
            }
        }
        return clients;
    }

    @Override
    public void update(Client client) throws SQLException {
        String sql = "UPDATE Client SET name = ?, industry = ?, contact_person = ?, phone = ?, email = ? WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, client.getName());
            ps.setString(2, client.getIndustry());
            ps.setString(3, client.getContactPerson());
            ps.setString(4, client.getPhone());
            ps.setString(5, client.getEmail());
            ps.setInt(6, client.getClientId());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Client WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Find clients by project
    public List<Client> findByProjectId(int projectId) throws SQLException {
        String sql = "SELECT c.* FROM Client c " +
                "JOIN Project_Client pc ON c.client_id = pc.client_id " +
                "WHERE pc.project_id = ?";

        List<Client> clients = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    clients.add(mapper.map(rs));
                }
            }
        }
        return clients;
    }
}