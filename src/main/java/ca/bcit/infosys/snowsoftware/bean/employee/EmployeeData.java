package ca.bcit.infosys.snowsoftware.bean.employee;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Named;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.inject.Inject;
import jakarta.jms.MapMessage;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import static org.primefaces.component.focus.FocusBase.PropertyKeys.context;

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

    /**
     * Represents employee to edit.
     */
    private Employee employeeToEdit;

    /**
     * Represents the labour grade of an employee to edit.
     */
    private Employee.LabourGrade employeeToEditLabourGrade;

    /**
     * Represents a selected role for an employee to edit.
     * They can be HR or SA or none.
     */
    private String employeeToEditSelectedRole;

    /**
     * Represents a list of employees visible for certain roles and pages, such
     * as Employee Manager, Human Resources, etc.
     */
    private List<Employee> employeeList;

    /**
     * Getter for the currentEmployee.
     * 
     * @return currentEmployee
     */
    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    /**
     * Setter for the currentEmployee.
     * 
     * @param currentEmployee to be set
     */
    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }

    /**
     * Getter for the employeeToEdit.
     * 
     * @return employeeToEdit
     */
    public Employee getEmployeeToEdit() {
        return employeeToEdit;
    }

    /**
     * Setter for the employeeToEdit.
     * 
     * @param employeeToEdit to be set
     */
    public void setEmployeeToEdit(
            Employee employeeToEdit) {
        this.employeeToEdit = employeeToEdit;
    }

    /**
     * Getter for the employeeToEditLabourGrade.
     *
     * @return employeeToEditLabourGrade
     */
    public Employee.LabourGrade getEmployeeToEditLabourGrade() {
        return employeeToEditLabourGrade;
    }

    /**
     * Setter for the employeeToEditLabourGrade.
     *
     * @param employeeToEditLabourGrade to be set
     */
    public void setEmployeeToEditLabourGrade(
            Employee.LabourGrade employeeToEditLabourGrade) {
        this.employeeToEditLabourGrade = employeeToEditLabourGrade;
    }

    /**
     * Getter for employeeToEditSelectedRole.
     * 
     * @return employeeToEditSelectedRole
     */
    public String getEmployeeToEditSelectedRole() {
        return employeeToEditSelectedRole;
    }

    /**
     * Setter for employeeToEditSelectedRole.
     * 
     * @param employeeToEditSelectedRole as a string
     */
    public void setEmployeeToEditSelectedRole(String employeeToEditSelectedRole) {
        this.employeeToEditSelectedRole = employeeToEditSelectedRole;
    }

    /*
     * TODO: this method should refresh list based on your role.
     * ie if you are a PM, employeeList should only show employees associated
     * with the projects you are managing.
     */

    /**
     * Returns all employees required in view based on role.
     * 
     * @return List of Employees
     */
    public List<Employee> getAllEmployees() {
        this.employeeList = employeeEntityManager.getAllEmployees();
        return employeeList;
    }

    /**
     * Edits an Employee
     * 
     * @return a string for navigation
     */
    public String editEmployee() {
        if (employeeToEdit != null) {

            employeeToEdit.setHumanResource(Objects.equals(employeeToEditSelectedRole, "HUMAN_RESOURCES"));
            employeeToEdit.setSystemAdmin(Objects.equals(employeeToEditSelectedRole, "SYSTEM_ADMIN"));

            // TODO: need to fix message for no labour grade selected
            switch (employeeToEditLabourGrade) {
                case JS -> employeeToEdit.setLabourGradeId(1);
                case DS -> employeeToEdit.setLabourGradeId(2);
                case P1 -> employeeToEdit.setLabourGradeId(3);
                case P2 -> employeeToEdit.setLabourGradeId(4);
                case P3 -> employeeToEdit.setLabourGradeId(5);
                case P4 -> employeeToEdit.setLabourGradeId(6);
                case P5 -> employeeToEdit.setLabourGradeId(7);
                case P6 -> employeeToEdit.setLabourGradeId(8);
                case NONE -> {
                    System.out.println("No labour grade selected");
                }
                default -> System.out.println("No labour grade selected");
            }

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
     * 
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
     * 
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

    public void clearEmployeeList() {
        employeeList.clear();
    }
    private boolean passwordsMatch;
    public boolean isPasswordsMatch() {
        return passwordsMatch;
    }
    private transient String confirmPassword;
    public String getConfirmPassword() {
        return confirmPassword;
    }
    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
    public void setPasswordsMatch(boolean passwordsMatch) {
        this.passwordsMatch = passwordsMatch;
    }
    
    public String editOwnUsernameAndPassword(String newUsername, String newPassword) {
        if (currentEmployee != null) {
            // Check if the confirm password matches the new password
            if (!confirmPassword.equals(newPassword)) {
                FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Passwords do not match", null);
                FacesContext.getCurrentInstance().addMessage("dialogs:pwd2", message);
                return null; // Return null to stay on the same page
            }
            // Update username and password
            currentEmployee.setUsername(newUsername);
            currentEmployee.setPassword(newPassword);

            // Merge the updated employee
            employeeEntityManager.merge(currentEmployee);

            // Reset confirm password
            confirmPassword = null;

            // Hide the dialog or perform other necessary actions
            PrimeFaces.current().executeScript("PF('editProfileDialog').hide()");

            return "settings?faces-redirect=true";
        } else {
            return null;
        }
    }





    /**
     * Edits the currently logged-in Employee's username and password.
     *
     * @param newUsername the new username to set
     * @param newPassword the new password to set
     * @return a string for navigation
     */
//    public String editOwnUsernameAndPassword(String newUsername, String newPassword) {
//        if (currentEmployee != null && passwordsMatch) {
//            // Update username and password
//            currentEmployee.setUsername(newUsername);
//            currentEmployee.setPassword(newPassword);
//
//            // Merge the updated employee
//            employeeEntityManager.merge(currentEmployee);
//
//            // Hide the dialog or perform other necessary actions
//            PrimeFaces.current().executeScript("PF('editProfileDialog').hide()");
//            return "success";
//        } else {
//            return null;
//        }
//    }


}

