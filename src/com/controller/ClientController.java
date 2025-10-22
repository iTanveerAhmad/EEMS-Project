package com.controller;

import com.domain.Client;
import com.service.ClientService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClientController {

    private ClientService service = new ClientService();

    public void createClient(String name, String industry, String contactPerson, String phone, String email) {
        try {
            Client client = new Client(name, industry, contactPerson, phone, email);
            service.createClient(client);
            System.out.println("Client created successfully: " + client);
        } catch (SQLException e) {
            System.err.println("Error creating client: " + e.getMessage());
        }
    }

    public void getClient(int id) {
        try {
            Optional<Client> client = service.getClientById(id);
            if (client.isPresent()) {
                System.out.println("Client found: " + client.get());
            } else {
                System.out.println("Client not found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving client: " + e.getMessage());
        }
    }

    public void getAllClients() {
        try {
            List<Client> clients = service.getAllClients();
            System.out.println("\n=== ALL CLIENTS ===");
            clients.forEach(System.out::println);
        } catch (SQLException e) {
            System.err.println("Error retrieving clients: " + e.getMessage());
        }
    }

    public void updateClient(int id, String name, String industry, String contactPerson, String phone, String email) {
        try {
            Client client = new Client(id, name, industry, contactPerson, phone, email);
            service.updateClient(client);
            System.out.println("Client updated successfully");
        } catch (SQLException e) {
            System.err.println("Error updating client: " + e.getMessage());
        }
    }

    public void deleteClient(int id) {
        try {
            service.deleteClient(id);
            System.out.println("Client deleted successfully");
        } catch (SQLException e) {
            System.err.println("Error deleting client: " + e.getMessage());
        }
    }
}
