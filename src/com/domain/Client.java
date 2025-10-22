package com.domain;

import java.util.Objects;

public class Client {
    private int clientId;
    private String name;
    private String industry;
    private String contactPerson;
    private String phone;
    private String email;

    // Constructors
    public Client() {}

    public Client(String name, String industry, String contactPerson, String phone, String email) {
        this.name = name;
        this.industry = industry;
        this.contactPerson = contactPerson;
        this.phone = phone;
        this.email = email;
    }

    public Client(int clientId, String name, String industry, String contactPerson,
                  String phone, String email) {
        this.clientId = clientId;
        this.name = name;
        this.industry = industry;
        this.contactPerson = contactPerson;
        this.phone = phone;
        this.email = email;
    }

    // Getters and Setters
    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return String.format("Client[id=%d, name='%s', industry='%s', contact='%s']",
                clientId, name, industry, contactPerson);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return clientId == client.clientId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId);
    }
}
