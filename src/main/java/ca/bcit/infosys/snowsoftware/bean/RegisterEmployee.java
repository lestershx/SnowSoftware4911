package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ResourceBundle;

/**
 * The RegisterEmployee class represents a new employee being registered.
 *
 * @author Izabelle Datayan
 * @version 1.0
 */
@Named("RegisterEmployee")
@SessionScoped
public class RegisterEmployee implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The labour grades that will appear on the front end as a dropdown list.
     */
    private static final Map<String, Employee.LabourGrade> LABOUR_GRADE_ITEMS;

    static {
        LABOUR_GRADE_ITEMS = new LinkedHashMap<>();
        LABOUR_GRADE_ITEMS.put("P1", Employee.LabourGrade.P1);
        LABOUR_GRADE_ITEMS.put("P2", Employee.LabourGrade.P2);
        LABOUR_GRADE_ITEMS.put("P3", Employee.LabourGrade.P3);
        LABOUR_GRADE_ITEMS.put("P4", Employee.LabourGrade.P4);
        LABOUR_GRADE_ITEMS.put("P5", Employee.LabourGrade.P5);
        LABOUR_GRADE_ITEMS.put("P6", Employee.LabourGrade.P6);
        LABOUR_GRADE_ITEMS.put("JS", Employee.LabourGrade.JS);
        LABOUR_GRADE_ITEMS.put("DS", Employee.LabourGrade.DS);
    }

    /**
     * An injected instance of the EmployeeEntityManager to query the database.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * Represents the new employee's first name.
     */
    @NotBlank(message = fieldRequired)
    private String firstName;

    /**
     * Represents the new employee's last name.
     */
    @NotBlank(message = fieldRequired)
    private String lastName;

    /**
     * Represents the new employee's username.
     */
    @NotBlank(message = fieldRequired)
    private String username;

    /**
     * Represents the new employee's password.
     */
    @NotBlank(message = fieldRequired)
    private String password;

    /**
     * Represents an employee's labour grade.
     */
    @NotNull
    private Employee.LabourGrade labourGrade;

    /**
     * Represents an employee is HR or not.
     */
    @NotNull
    private boolean isHumanResource;

    /**
     * Represents an employee is System Admin or not.
     */
    @NotNull
    private boolean isSystemAdmin;

    /**
     * A string used for input validation.
     */
    private final String fieldRequired = "This field is required";

    /**
     * Getter for the firstName.
     *
     * @return firstName
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Setter for the firstName.
     *
     * @param firstName to be set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Getter for the lastName.
     *
     * @return lastName
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Setter for the lastName.
     *
     * @param lastName to be set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Getter for the username.
     *
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Setter for the username.
     *
     * @param username to be set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Getter for the password.
     *
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Setter for the password.
     *
     * @param password to be set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Getter for the labourGrade.
     *
     * @return labourGrade
     */
    public Employee.LabourGrade getLabourGrade() {
        return labourGrade;
    }

    /**
     * Setter for the labourGrade.
     *
     * @param labourGrade to be set
     */
    public void setLabourGrade(
        Employee.LabourGrade labourGrade) {
        this.labourGrade = labourGrade;
    }

    /**
     * Getter for the labourGradeItems.
     *
     * @return labourGradeItems
     */
    public Map<String, Employee.LabourGrade> getLabourGradeItems() {
        return LABOUR_GRADE_ITEMS;
    }

    /**
     * Getter for isHumanResource.
     * @return isHumanResource
     */
    public boolean isHumanResource() {
        return isHumanResource;
    }

    /**
     * Setter for isHumanResource.
     * @param humanResource boolean
     */
    public void setHumanResource(boolean humanResource) {
        isHumanResource = humanResource;
    }

    /**
     * Getter for isSystemAdmin.
     * @return isSystemAdmin
     */
    public boolean isSystemAdmin() {
        return isSystemAdmin;
    }

    /**
     * Setter for isSystemAdmin.
     * @param systemAdmin boolean
     */
    public void setSystemAdmin(boolean systemAdmin) {
        isSystemAdmin = systemAdmin;
    }

    /**
     * Adds a new employee to the system.
     *
     * @return A string indicating the outcome of the add operation. Possible
     *      values are "success" if the employee was added
     *      successfully, and "failure" if the employee's username already
     *      exists in the database.
     */
    public String addEmployee() {
        FacesContext context = FacesContext.getCurrentInstance();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                context.getViewRoot().getLocale());

        if (usernameAlreadyExists(username)) {
            FacesMessage message = new FacesMessage(bundle.getString(
                    "usernameAlreadyExists"));
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            context.addMessage("registerForm:usernameRegisterInputField",
                    message);
            return "failure";
        }

        Employee employee = new Employee();
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setUsername(username);
        employee.setPassword(password);
        employee.setLabourGrade(labourGrade);
        employee.setHumanResources(isHumanResource);
        employee.setSystemAdmin(isSystemAdmin);

        employeeEntityManager.persist(employee);

        return "success";
    }

    /**
     * Checks if a given username already exists in the employee database.
     *
     * @param inputUsername The username to check.
     * @return true if the username already exists, false otherwise.
     */
    public boolean usernameAlreadyExists(String inputUsername) {
        Employee employee = employeeEntityManager.findByUsername(inputUsername);
        return employee != null;
    }
}
