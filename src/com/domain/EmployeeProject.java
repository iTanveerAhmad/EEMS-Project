package com.domain;

public class EmployeeProject {
    private int employeeId;
    private int projectId;
    private int timeAllocationPercentage;

    public EmployeeProject() {}

    public EmployeeProject(int employeeId, int projectId, int timeAllocationPercentage) {
        this.employeeId = employeeId;
        this.projectId = projectId;
        this.timeAllocationPercentage = timeAllocationPercentage;
    }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }

    public int getTimeAllocationPercentage() { return timeAllocationPercentage; }
    public void setTimeAllocationPercentage(int timeAllocationPercentage) {
        this.timeAllocationPercentage = timeAllocationPercentage;
    }

    @Override
    public String toString() {
        return String.format("EmployeeProject[empId=%d, projId=%d, allocation=%d%%]",
                employeeId, projectId, timeAllocationPercentage);
    }
}

