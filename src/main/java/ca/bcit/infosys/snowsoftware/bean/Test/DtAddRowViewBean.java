package ca.bcit.infosys.snowsoftware.bean.Test;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class DtAddRowViewBean implements Serializable {

    private List<Employee> employeeList;

    @PostConstruct
    public void init() {
        // Initialize employeeList with sample data
        employeeList = new ArrayList<>();
        
        // Add sample employees
        employeeList.add(new Employee("ID001", "John", "Doe", "Grade A", "Manager 1", "Supervisor 1"));
        employeeList.add(new Employee("ID002", "Jane", "Smith", "Grade B", "Manager 2", "Supervisor 2"));
        // Add more sample employees as needed
    }

    // Method to handle row edit event
    public void onRowEdit() {
        // Logic to handle row edit
    }

    // Method to handle row cancel event
    public void onRowCancel() {
        // Logic to handle row cancel
    }

    // Getters and setters
    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }
}
