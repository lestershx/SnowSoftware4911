package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * The EmployeeData class represents the data and operations related to employee management.
 * It is responsible for managing the list of employees and performing various operations on them,
 * such as adding, editing, deleting, and changing the password for an employee.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("EmployeeData")
@SessionScoped
public class EmployeeData implements Serializable {

    /**
     * The EmployeeEntityManager class provides methods to manage employee data in the database.
     * It is responsible for performing CRUD operations on the Employee entity.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * The currentEmployee variable represents the currently selected employee.
     * It holds an instance of the Employee class.
     */
    private Employee currentEmployee;

    /**
     * The employeeList variable represents a list of Employee objects.
     * The list contains all the employees managed by the system.
     */
    private List<Employee> employeeList;

    /**
     * The newEmployee variable represents a new employee to be added to the system.
     */
    private Employee newEmployee;

    /**
     * Changes the password for the given employee.
     *
     * @param employee The employee object for which the password needs to be changed.
     * @return A string representing the status of the password change operation.
     */
    public String changePassword(Employee employee) {
        return null;
    }

    /**
     * Adds a new employee to the system.
     *
     * @param employee The employee object to be added.
     * @return A string representing the status of the operation.
     */
    public String addNewEmployee(Employee employee) {
        return null;
    }

    /**
     * Edits the details of an existing employee.
     *
     * @param employee The employee object to have its details updated.
     */
    public void editEmployee(Employee employee) {

    }

    /**
     * Deletes an employee from the system.
     *
     * @param employeeId The ID of the employee to be deleted.
     */
    public void deleteEmployee(int employeeId) {

    }

    /**
     * Refreshes the list of employees.
     * This method updates the employeeList with the latest data from the database.
     * It is called to synchronize the UI with any changes that may have occurred
     * since the last update.
     */
    public void refreshList() {

    }

    /**
     * Retrieves the currently selected employee.
     *
     * @return The Employee object representing the currently selected employee.
     */
    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    /**
     * Sets the currently selected employee.
     *
     * @param currentEmployee The Employee object representing the currently selected employee.
     */
    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }

    /**
     * Retrieves the list of employees.
     * This method returns the employeeList, which contains all the employees stored in the system.
     *
     * @return The list of Employee objects representing the employees.
     */
    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    /**
     * Sets the list of employees.
     *
     * @param employeeList The list of Employee objects representing the employees.
     */
    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    /**
     * Retrieves a new instance of the Employee object.
     *
     * @return A new instance of the Employee object.
     */
    public Employee getNewEmployee() {
        return newEmployee;
    }

    /**
     * Sets the new employee for the EmployeeData object.
     *
     * @param newEmployee The Employee object representing the new employee.
     */
    public void setNewEmployee(Employee newEmployee) {
        this.newEmployee = newEmployee;
    }
}
