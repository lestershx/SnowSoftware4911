package ca.bcit.infosys.snowsoftware.models;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("EmployeeData")
@SessionScoped
public class EmployeeData implements Serializable {
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    private Employee currentEmployee;

    private List<Employee> employeeList;

    private Employee newEmployee;

    public String changePassword(Employee employee) {

    }

    public String addNewEmployee(Employee employee) {

    }

    public void editEmployee(Employee employee) {

    }

    public void deleteEmployee(int employeeId) {

    }

    public void refreshList() {

    }

    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    public Employee getNewEmployee() {
        return newEmployee;
    }

    public void setNewEmployee(Employee newEmployee) {
        this.newEmployee = newEmployee;
    }
}
