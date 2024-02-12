package ca.bcit.infosys.snowsoftware.bean.Test;

import java.io.Serializable;

public class Employee implements Serializable {
    private String empID;
    private String firstName;
    private String lastName;
    private String labourGrade;
    private String empManager;
    private String supervisors;

    // Default constructor
    public Employee() {
    }

    // Constructor with parameters
    public Employee(String empID, String firstName, String lastName, String labourGrade, String empManager, String supervisors) {
        this.empID = empID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.labourGrade = labourGrade;
        this.empManager = empManager;
        this.supervisors = supervisors;
    }

    // Getters and setters
    public String getEmpID() {
        return empID;
    }

    public void setEmpID(String empID) {
        this.empID = empID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLabourGrade() {
        return labourGrade;
    }

    public void setLabourGrade(String labourGrade) {
        this.labourGrade = labourGrade;
    }

    public String getEmpManager() {
        return empManager;
    }

    public void setEmpManager(String empManager) {
        this.empManager = empManager;
    }

    public String getSupervisors() {
        return supervisors;
    }

    public void setSupervisors(String supervisors) {
        this.supervisors = supervisors;
    }
}
