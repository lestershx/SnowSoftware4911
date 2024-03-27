package ca.bcit.infosys.snowsoftware.bean.employee;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.html.HtmlForm;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.inject.Inject;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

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
     * Represents the Junior Manager pay grade level.
     */
    public static final int JS = 1;

    /**
     * Represents the Director Manager pay grade level.
     */
    public static final int DS = 2;

    /**
     * Represents the pay grade level 1.
     */
    public static final int P1 = 3;

    /**
     * Represents the pay grade level 2.
     */
    public static final int P2 = 4;

    /**
     * Represents the pay grade level 3.
     */
    public static final int P3 = 5;

    /**
     * Represents the pay grade level 4.
     */
    public static final int P4 = 6;

    /**
     * Represents the pay grade level 5.
     */
    public static final int P5 = 7;

    /**
     * Represents the pay grade level 6.
     */
    public static final int P6 = 8;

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
    private Employee employeeToEdit = new Employee();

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
     * The string value of what a user selects in
     * the supervisor search bar.
     */
    private String searchSupervisorText;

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

    /**
     * Getter for the employeeToEdit.
     * @return employeeToEdit
     */
    public Employee getEmployeeToEdit() {
        return employeeToEdit;
    }

    /**
     * Setter for the employeeToEdit.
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
     * @param labourGrade to be set
     */
    public void setEmployeeToEditLabourGrade(
        Employee.LabourGrade labourGrade) {
        this.employeeToEditLabourGrade = labourGrade;
    }

    /**
     * Getter for employeeToEditSelectedRole.
     * @return employeeToEditSelectedRole
     */
    public String getEmployeeToEditSelectedRole() {
        return employeeToEditSelectedRole;
    }

    /**
     * Setter for employeeToEditSelectedRole.
     * @param employeeToEditSelectedRole as a string
     */
    public void setEmployeeToEditSelectedRole(
        String employeeToEditSelectedRole) {
        this.employeeToEditSelectedRole = employeeToEditSelectedRole;
    }

    /**
     * Getter for searchSupervisorText.
     *
     * @return searchSupervisorText
     */
    public String getSearchSupervisorText() {
        return searchSupervisorText;
    }

    /**
     * Setter for searchSupervisorText.
     *
     * @param searchSupervisorText as a string
     */
    public void setSearchSupervisorText(String searchSupervisorText) {
        this.searchSupervisorText = searchSupervisorText;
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
     * Edits an Employee record in the database.
     * @return a string for navigation
     */
    public String editEmployee() {
        FacesContext context = FacesContext.getCurrentInstance();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
            context.getViewRoot().getLocale());
        checkUsernameAlreadyExists(context, bundle, employeeToEdit.getUsername());
        if (context.isValidationFailed()) {
            return "failure";
        }

        employeeToEdit.setHumanResource(Objects.
            equals(employeeToEditSelectedRole, "HUMAN_RESOURCES"));
        employeeToEdit.setSystemAdmin(Objects.
            equals(employeeToEditSelectedRole, "SYSTEM_ADMIN"));

        // TODO: need to fix message for no labour grade selected
        switch (employeeToEditLabourGrade) {
            case JS -> employeeToEdit.setLabourGradeId(JS);
            case DS -> employeeToEdit.setLabourGradeId(DS);
            case P1 -> employeeToEdit.setLabourGradeId(P1);
            case P2 -> employeeToEdit.setLabourGradeId(P2);
            case P3 -> employeeToEdit.setLabourGradeId(P3);
            case P4 -> employeeToEdit.setLabourGradeId(P4);
            case P5 -> employeeToEdit.setLabourGradeId(P5);
            case P6 -> employeeToEdit.setLabourGradeId(P6);
            default -> System.out.println("No labour grade selected");
        }

        // do a try-catch to handle issues with merging to db
        try {
            employeeEntityManager.merge(employeeToEdit);
        } catch (Exception e) {
            return "failure";
        }
        refreshList();
        PrimeFaces.current().executeScript("PF('manageProductDialog').hide()");
        return "employeeList.xhtml";
    }

    /**
     * Deletes an Employee record from the database.
     * @return a string for navigation
     */
    public String deleteEmployee() {
        if (employeeToEdit != null) {
            // Retrieve the managed entity or reattach it if detached
            Employee managedEmployee = employeeEntityManager.
                find(employeeToEdit.getEmployeeId());
            // Remove the entity
            employeeEntityManager.remove(managedEmployee);
            // Clear the reference to avoid accidental use
            employeeToEdit = null;
            // Refresh or update any necessary data
            refreshList();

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

    /**
     * Clears the list of employees.
     */
    public void clearEmployeeList() {
        if (employeeList == null) {
            return;
        }
        employeeList.clear();
    }

    /**
     * Gets the labour grade enum code from the given labour
     * grade id value.
     * @param labourGrade the integer value representing the
     *                    labour grade.
     * @return the labour grade enum code
     */
    public Employee.LabourGrade getLabourGradeEnum(int labourGrade) {
        return Employee.LabourGrade.values()[labourGrade - 1];
    }
    
    /**
     * Assigns a supervisor to an employee.
     * New supervisor will be set as a timesheet approver.
     * Previous supervisor will be unassigned as timesheet approver.
     * 
     * @param supervisorId id of the supervisor
     * @param employeeId id of the employee being supervised
     */
    public void assignSupervisor(int supervisorId, int employeeId) {
        employeeEntityManager.assignSupervisor(supervisorId, employeeId);
    }
    
    /**
     * Assigns a supervisor to an employee - overloaded method.
     * New supervisor will be set as a timesheet approver.
     * Previous supervisor will be unassigned as timesheet approver.
     * 
     * @param supervisor as an employee object
     * @param employee as an employee object
     */
    public void assignSupervisor(Employee supervisor, Employee employee) {
        employeeEntityManager.assignSupervisor(supervisor.getEmployeeId(), 
            employee.getEmployeeId());
    }
    
    /**
     * Unassigns a supervisor to an employee.
     * Supervisor will be removed as the timesheet approver.
     * Employee will be left with null supervisor.
     * 
     * @param employeeId id of the subject employee
     */
    public void unassignSupervisor(int employeeId) {
        employeeEntityManager.unassignSupervisor(employeeId);
    }
    
    /**
     * Assigns a timesheet approver to an employee.
     * 
     * @param tsAppId id of the ts approver
     * @param employeeId id of the subject employee
     */
    public void assignTimesheetApprover(int tsAppId, int employeeId) {
        employeeEntityManager.assignTimesheetApprover(tsAppId, employeeId);
    }
    
    /**
     * Assigns a timesheet approver to an employee - overloaded method.
     * 
     * @param tsApp timesheet approver as an employee object
     * @param employee as an employee object
     */
    public void assignTimesheetApprover(Employee tsApp, Employee employee) {
        employeeEntityManager.assignSupervisor(tsApp.getEmployeeId(),
            employee.getEmployeeId());
    }
    
    /**
     * Unsssigns a timesheet approver to an employee.
     * It will not allow the supervisor to be unassigned.
     * 
     * @param tsAppId id of the ts approver
     * @param employeeId id of the subject employee
     */
    public void unassignTimesheetApprover(int tsAppId, int employeeId) {
        employeeEntityManager.unassignTimesheetApprover(tsAppId, employeeId);
    }
    
    /**
     * Unsssigns all timesheet approvers to an employee except supervisor.
     * 
     * @param employeeId id of the subject employee
     */
    public void unassignAllTimesheetApprovers(int employeeId) {
        employeeEntityManager.unassignAllTimesheetApprovers(employeeId);
    }

    /**
     * Extracts the user id from the select supervisor dropdown menu.
     *
     * @param input as a string
     * @return the extracted employee id
     */
    public int extractIdFromDropDownString(String input) {
        Pattern pattern = Pattern.compile("(\\d+)\\s+-\\s+\\w+\\s+\\w+");

        Matcher matcher = pattern.matcher(input);

        if (matcher.find()) {
            String idString = matcher.group(1);
            return Integer.parseInt(idString);
        } else {
            throw new IllegalArgumentException(
                "ID not found in the input string."
            );
        }
    }

    /**
     * Gets a list of supervisors for the Supervisor search bar.
     *
     * @param supervisorName as the supervisor they are looking up.
     * @return a supervisor employee
     */
    public List<String> completeSearchSupervisorText(String supervisorName) {
        String queryLowerCase = supervisorName.toLowerCase();
        List<Employee> employees = employeeEntityManager.getAllEmployees();

        // This is to change the output of the list to be:
        // 1 - firstName lastName
        return employees.stream().
            filter(employee -> employee.getFirstName().
                toLowerCase().startsWith(queryLowerCase)).
            map(employee -> String.format(
                "%d - %s %s", employee.getEmployeeId(),
                employee.getFirstName(), employee.getLastName())).
            collect(Collectors.toList());
    }

    /**
     * Concats the employees supervisors firstName and lastName
     * to get the supervisor's full name.
     *
     * @param employee as the employee whose supervisor we want
     * @return the full name of the supervisor
     */
    public String getSupervisorFullName(Employee employee) {
        if (employee != null && employee.getSupervisor() != null) {
            return employee.getSupervisor().getFirstName()
                + " " + employee.getSupervisor().getLastName();
        } else {
            return "no Supervisor";
        }
    }

    /**
     * Changes an employee's supervisor.
     *
     * @return path to page we want to navigate too
     */
    public String changeEmployeeSupervisor() {

        if (employeeToEdit.getSupervisor() != null) {
            employeeEntityManager.unassignSupervisor(
                employeeToEdit.getEmployeeId());
        }

        int supervisorId = extractIdFromDropDownString(searchSupervisorText);
        employeeEntityManager.assignSupervisor(
            supervisorId, employeeToEdit.getEmployeeId());

        searchSupervisorText = "";
        refreshList();

        return "employeeList.xhtml";
    }

    /**
     * Adds error message to context if username already exists.
     *
     * @param context the current context
     * @param bundle the resource bundle
     * @param username the username to check
     */
    public void checkUsernameAlreadyExists(FacesContext context,
                                           ResourceBundle bundle, 
                                           String username) {
        // Get the current component and check if it is the Edit Employee form.
        UIComponent component = UIComponent.getCurrentComponent(context);
        while (component != null && !(component instanceof HtmlForm)) {
            component = component.getParent();
        }
        boolean isEditing = component != null 
            && "editEmployee".equals(component.getId());

        FacesMessage message = new FacesMessage(
            bundle.getString("usernameAlreadyExists"));
        message.setSeverity(FacesMessage.SEVERITY_ERROR);

        // Check if the username exists in the database when adding a new employee.
        if (usernameAlreadyExists(username) && !isEditing) {
            context.addMessage("addEmployeeForm:usernameRegisterInputField", 
                message);
            
            context.validationFailed();
        }
        
        // Check if the username exists in the database when editing an employee.
        if (usernameAlreadyExists(username, employeeToEdit.getEmployeeId()) 
            && isEditing) {
            context.addMessage("editEmployee:usernameEditInputField", message);
            
            context.validationFailed();
        }
    }


    /**
     * Checks if a given username already exists in the employee database.
     *
     * @param inputUsername The username to check.
     * @return true if the username already exists , false otherwise.
     */
    public boolean usernameAlreadyExists(String inputUsername) {
        Employee employee = employeeEntityManager.findByUsername(inputUsername);
        
        return employee != null;
    }

    /**
     * Checks if a given username already exists in the employee database 
     *      and is not the employee being edited. 
     * 
     * @param inputUsername The username to check.
     * @param employeeId The id of the employee being edited.
     * @return true if the username already exists and is not the employee 
     *      being edited, false otherwise.
    */
    public boolean usernameAlreadyExists(String inputUsername, int employeeId) {
        Employee employee = employeeEntityManager.findByUsername(inputUsername);
        
        return employee != null && employee.getEmployeeId() != employeeId;
    }

    /**
     * Attempts to change the username of the current employee.
     * If the current employee is not null, updates the username in the database.
     *
     * @param newUsername The new username to set for the current employee.
     * @return true if the username was successfully changed, false otherwise.
     */
    public boolean changeUsername(String newUsername) {
        if (currentEmployee != null) {
            currentEmployee.setUsername(newUsername);
            employeeEntityManager.merge(currentEmployee);
            return true;
        }
        return false;
    }

    /**
     * Confirm that username changed successful
     */
    private boolean usernameChangedSuccessfully;


    /**
     * Attempts to change the username of the current employee and shows a dialog based on the outcome.
     *
     * @param newUsername The new username to set for the current employee.
     */
    public void changeUsernameAndShowDialog(String newUsername) {
        // Attempt to change the username
        boolean usernameChanged = changeUsername(newUsername);
        // Check if the username change was successful
        if (usernameChanged) {
            // Set flag indicating successful change
            usernameChangedSuccessfully = true;
            // Show success dialog

            PrimeFaces.current().executeScript("PF('successUserNameDialog').show()");
        } else {
            // Display error message if username change failed
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Failed to change username."));
        }
    }

    /**
     * Checks if the username was changed successfully.
     *
     * @return true if the username was changed successfully, false otherwise.
     */
    public boolean isUsernameChangedSuccessfully() {
        return usernameChangedSuccessfully;
    }

    /**
     * Sets the flag indicating whether the username was changed successfully.
     *
     * @param usernameChangedSuccessfully true if the username was changed successfully, false otherwise.
     */
    public void setUsernameChangedSuccessfully(boolean usernameChangedSuccessfully) {
        this.usernameChangedSuccessfully = usernameChangedSuccessfully;
    }

    /**
     * Hides the success dialog when the user clicks on the "OK" button.
     */
    public void hideUsernameSuccessDialog() {
        usernameChangedSuccessfully = false;
    }
}
