package ca.bcit.infosys.snowsoftware.bean;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.inject.Inject;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.List;

/**
 * The EmployeeData class represents the data related to Employees that will
 * be used in the frontend.
 *
 * @author Brandon Chan
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("EmployeeData")
@SessionScoped
public class EmployeeData implements Serializable {

    /**
     * The employeeEntityManager variable is an instance of the
     * EmployeeEntityManager class.
     * It handles CRUD functionality for the Employee entity.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * Represents the currently logged in employee.
     */
    private Employee currentEmployee;

    public Employee getEmployeeToEdit() {
        return employeeToEdit;
    }

    public void setEmployeeToEdit(
        Employee employeeToEdit) {
        this.employeeToEdit = employeeToEdit;
    }

    private Employee employeeToEdit;

    /**
     * Represents a list of employees visible for certain roles and pages, such
     * as Employee Manager, Human Resources, etc.
     */
    private List<Employee> employeeList;

    /**
     * Getter for the currentEmployee.
     * @return currentEmployee
     */
    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    /**
     * Setter for the currentEmployee.
     * @param currentEmployee to be set
     */
    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }

    /* TODO: this method should refresh list based on your role.
        ie if you are a PM, employeeList should only show employees associated
        with the projects you are managing.
     */

    /**
     * Returns all employees required in view based on role.
     * @return List of Employees
     */
    public List<Employee> getAllEmployees() {
        this.employeeList = employeeEntityManager.getAllEmployees();
        return employeeList;
    }

    /**
     * Edits an Employee
     * @return a string for navigation
     */
    public String editEmployee() {
        if (employeeToEdit != null) {
            employeeEntityManager.merge(employeeToEdit);
            employeeEntityManager.getAllEmployees();
            PrimeFaces.current().executeScript("PF('manageProductDialog').hide()");
            return "success";
        } else {
            return null;
        }
    }

    /**
     * Deletes an employee
     * @return a string for navigation
     */
    public String deleteEmployee() {
        if (employeeToEdit != null) {
            // Retrieve the managed entity or reattach it if detached
            Employee managedEmployee = employeeEntityManager.find(employeeToEdit.getEmployeeId());
            // Remove the entity
            employeeEntityManager.remove(managedEmployee);
            // Clear the reference to avoid accidental use
            employeeToEdit = null;
            // Refresh or update any necessary data
            employeeEntityManager.getAllEmployees();

            return "success";
        } else {
            return null;
        }


    }


    /**
     * Returns all employees required in view based on role.
     */
    public void refreshList() {
        employeeEntityManager.getAllEmployees();
    }

    /**
     * Changes the current employee's password.
     * @param newPassword the employee's new password.
     * @return string for navigation.
     *
     */
    public boolean changePassword(String newPassword) {
        if (currentEmployee != null) {
            currentEmployee.setPassword(newPassword);
            employeeEntityManager.merge(currentEmployee);
            return true;
        }
        return false;
    }
}
