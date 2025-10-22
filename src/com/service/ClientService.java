package com.service;

import com.dal.ClientRepository;
import com.domain.Client;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClientService {

    private ClientRepository repository = new ClientRepository();

    public void createClient(Client client) throws SQLException {
        if (client.getName() == null || client.getName().trim().isEmpty()) {
            throw new SQLException("Client name cannot be empty");
        }
        repository.create(client);
    }

    public Optional<Client> getClientById(int id) throws SQLException {
        return repository.findById(id);
    }

    public List<Client> getAllClients() throws SQLException {
        return repository.findAll();
    }

    public void updateClient(Client client) throws SQLException {
        repository.update(client);
    }

    public void deleteClient(int id) throws SQLException {
        repository.delete(id);
    }
}
