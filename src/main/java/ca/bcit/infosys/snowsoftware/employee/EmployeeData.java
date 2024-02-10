package ca.bcit.infosys.snowsoftware.employee;

import ca.bcit.infosys.employee.Employee;
import jakarta.annotation.PostConstruct;

import java.util.List;

/**
 * Manages the employees in the System.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
public class EmployeeData {

    private EmployeeEntityManager employeeEntityManager;

    private Employee currentEmployee;

    private List<Employee> employeeList;

    private Employee newEmployee;

    @PostConstruct
    public void init() {
    }

    public String changePassword(Employee employee) {
        //TODO: add functionality to change password
        return null;
    }

    public String addNewEmployee() {
        //TODO: add functionality to add new employee
        return null;
    }

    public void editEmployee() {
        //TODO: add functionality to edit employee
    }

    public void deleteEmployee() {
        //TODO: add functionality to delete employee
    }

    public void refreshList() {
        //TODO: add functionality to refresh list of employees
    }

    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }
}
