package com.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Employee {

    private int employeeId;
    private String fullName;
    private String title;
    private LocalDate hireDate;
    private double salary;
    private int departmentId;

    // Constructors
    public Employee() {}

    public Employee(String fullName, String title, LocalDate hireDate, double salary, int departmentId) {
        this.fullName = fullName;
        this.title = title;
        this.hireDate = hireDate;
        this.salary = salary;
        this.departmentId = departmentId;
    }

    public Employee(int employeeId, String fullName, String title, LocalDate hireDate,
                    double salary, int departmentId) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.title = title;
        this.hireDate = hireDate;
        this.salary = salary;
        this.departmentId = departmentId;
    }

    // Getters and Setters
    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }

    @Override
    public String toString() {
        return String.format("Employee[id=%d, name='%s', title='%s', salary=%.2f, deptId=%d]",
                employeeId, fullName, title, salary, departmentId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return employeeId == employee.employeeId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}
