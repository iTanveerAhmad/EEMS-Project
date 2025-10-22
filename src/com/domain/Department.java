package com.domain;

import java.util.Objects;

// ============================================================================
// 1. DEPARTMENT ENTITY
// ============================================================================

public class Department {
    private int departmentId;
    private String name;
    private String location;
    private double annualBudget;

    // Constructors
    public Department() {}

    public Department(String name, String location, double annualBudget) {
        this.name = name;
        this.location = location;
        this.annualBudget = annualBudget;
    }

    public Department(int departmentId, String name, String location, double annualBudget) {
        this.departmentId = departmentId;
        this.name = name;
        this.location = location;
        this.annualBudget = annualBudget;
    }

    // Getters and Setters
    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getAnnualBudget() { return annualBudget; }
    public void setAnnualBudget(double annualBudget) { this.annualBudget = annualBudget; }

    @Override
    public String toString() {
        return String.format("Department[id=%d, name='%s', location='%s', budget=%.2f]",
                departmentId, name, location, annualBudget);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return departmentId == that.departmentId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(departmentId);
    }
}
