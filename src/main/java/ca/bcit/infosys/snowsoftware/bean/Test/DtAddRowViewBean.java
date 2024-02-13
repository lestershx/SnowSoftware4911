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
    private List<Timesheet> timesheetList;
    private double[] dailyHours;
    private double totalHours;

    @PostConstruct
    public void init() {
        // Initialize employeeList with sample data
        employeeList = new ArrayList<>();

        // Add sample employees
        employeeList.add(new Employee("ID001", "John", "Doe", "Grade A", "Manager 1", "Supervisor 1"));
        employeeList.add(new Employee("ID002", "Jane", "Smith", "Grade B", "Manager 2", "Supervisor 2"));
        // Add more sample employees as needed

        // Initialize timesheetList with sample data
        timesheetList = new ArrayList<>();
        timesheetList.add(new Timesheet("010", "SICK", 40, 0, 0, 8,
                8, 8, 8, 8, "Notes 1"));
        timesheetList.add(new Timesheet("010", "VACN", 40, 0, 0, 8,
                8, 8, 8, 8, "Notes 2"));
        timesheetList.add(new Timesheet("010", "SHOL", 40, 0, 0, 8,
                8, 8, 8, 8, "Notes 2"));
        timesheetList.add(new Timesheet("010", "FLEX", 40, 0, 0, 8,
                8, 8, 8, 8, "Notes 2"));

        // Initialize dailyHours array
        dailyHours = new double[7];
        updateTotalHours();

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

    // Update total hours based on timesheetList
    private void updateTotalHours() {
        // Reset daily hours
        for (int i = 0; i < dailyHours.length; i++) {
            dailyHours[i] = 0;
        }

        // Update daily hours
        for (Timesheet timesheet : timesheetList) {
            dailyHours[0] += timesheet.getSun();
            dailyHours[1] += timesheet.getSat();
            dailyHours[2] += timesheet.getMon();
            dailyHours[3] += timesheet.getTues();
            dailyHours[4] += timesheet.getWen();
            dailyHours[5] += timesheet.getThur();
            dailyHours[6] += timesheet.getFri();
        }

        // Update total hours
        totalHours = 0;
        for (double hours : dailyHours) {
            totalHours += hours;
        }
    }

    // Getters and setters
    public List<Timesheet> getTimesheetList() {
        return timesheetList;
    }

    public void setTimesheetList(List<Timesheet> timesheetList) {
        this.timesheetList = timesheetList;
        updateTotalHours(); // Update total hours when timesheetList is set
    }

    public double[] getDailyHours() {
        return dailyHours;
    }

    public double getTotalHours() {
        return totalHours;
    }
}
