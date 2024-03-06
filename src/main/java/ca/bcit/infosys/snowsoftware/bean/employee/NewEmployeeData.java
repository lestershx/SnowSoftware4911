package ca.bcit.infosys.snowsoftware.bean.employee;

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
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.util.*;

/**
 * The RegisterEmployee class represents a new employee being registered.
 *
 * @author Izabelle Datayan, Amedeo Romano
 * @version 1.0
 */
@Named("RegisterEmployee")
@SessionScoped
public class NewEmployeeData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The labour grades that will appear on the front end as a dropdown list.
     */
    private static final Map<String, Employee.LabourGrade> LABOUR_GRADE_ITEMS;

    static {
        LABOUR_GRADE_ITEMS = new LinkedHashMap<>();
        LABOUR_GRADE_ITEMS.put("Select Labour Grade",
                Employee.LabourGrade.NONE);
        LABOUR_GRADE_ITEMS.put("JS", Employee.LabourGrade.JS);
        LABOUR_GRADE_ITEMS.put("DS", Employee.LabourGrade.DS);
        LABOUR_GRADE_ITEMS.put("P1", Employee.LabourGrade.P1);
        LABOUR_GRADE_ITEMS.put("P2", Employee.LabourGrade.P2);
        LABOUR_GRADE_ITEMS.put("P3", Employee.LabourGrade.P3);
        LABOUR_GRADE_ITEMS.put("P4", Employee.LabourGrade.P4);
        LABOUR_GRADE_ITEMS.put("P5", Employee.LabourGrade.P5);
        LABOUR_GRADE_ITEMS.put("P6", Employee.LabourGrade.P6);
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
     * Represents an employee's selected role.
     * They can be HR or SA or none
     */
    private String selectedRole;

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
     *
     * @return isHumanResource
     */
    public boolean isHumanResource() {
        return isHumanResource;
    }

    /**
     * Setter for isHumanResource.
     *
     * @param humanResource boolean
     */
    public void setHumanResource(boolean humanResource) {
        isHumanResource = humanResource;
    }

    /**
     * Getter for isSystemAdmin.
     *
     * @return isSystemAdmin
     */
    public boolean isSystemAdmin() {
        return isSystemAdmin;
    }

    /**
     * Setter for isSystemAdmin.
     *
     * @param systemAdmin boolean
     */
    public void setSystemAdmin(boolean systemAdmin) {
        isSystemAdmin = systemAdmin;
    }

    /**
     * Getter for selectedRole.
     *
     * @return selectedRole
     */
    public String getSelectedRole() {
        return selectedRole;
    }

    /**
     * Setter for selectedRole.
     *
     * @param selectedRole as a string
     */
    public void setSelectedRole(String selectedRole) {
        this.selectedRole = selectedRole;
    }

    /**
     * Adds a new employee to the system.
     *
     * @return A string indicating the outcome of the add operation. Possible
     * values are "success" if the employee was added
     * successfully, and "failure" if the employee's username already
     * exists in the database.
     */
    public String addEmployee() throws NoSuchAlgorithmException {

        //TODO: fix the error messaging for employee username being used and
        // employee labourgrade

        FacesContext context = FacesContext.getCurrentInstance();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                context.getViewRoot().getLocale());

        if (usernameAlreadyExists(username)) {
            FacesMessage message = new FacesMessage(bundle.getString(
                    "usernameAlreadyExists"));
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            context.addMessage("registerForm:usernameRegisterInputField",
                    message);
        }

        isHumanResource = Objects.equals(selectedRole, "HUMAN_RESOURCES");

        isSystemAdmin = Objects.equals(selectedRole, "SYSTEM_ADMIN");

        int labourGradeId = 0;
        System.out.println("Labour grade is: " + labourGrade);
        System.out.println("Labour grade ID is: " + labourGradeId);

        switch (labourGrade) {
            case JS -> labourGradeId = 1;
            case DS -> labourGradeId = 2;
            case P1 -> labourGradeId = 3;
            case P2 -> labourGradeId = 4;
            case P3 -> labourGradeId = 5;
            case P4 -> labourGradeId = 6;
            case P5 -> labourGradeId = 7;
            case P6 -> labourGradeId = 8;
            case NONE -> {
                FacesMessage
                        message = new FacesMessage(bundle.getString(
                        "noLabourGradeSelected"));
                message.setSeverity(FacesMessage.SEVERITY_ERROR);
                context.addMessage("registerForm:labourGradeDropDownField",
                        message);
            }
            default -> System.out.println("No labour grade selected");
        }

        Employee employee = new Employee();
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setUsername(username);
        employee.setPassword(password);
        employee.setLabourGradeId(labourGradeId);
        employee.setHumanResource(isHumanResource);
        employee.setSystemAdmin(isSystemAdmin);

        // PUBLIC-PRIVATE KEY GENERATION

        // Generate key pair
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(4096);
        KeyPair keyPair = keyGen.generateKeyPair();

        // Store public key in Employee object
        String publicKeyString =
                Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());
        employee.setPublicKey(publicKeyString);

        // Convert private key to string
        String privateKeyString =
                Base64.getEncoder().encodeToString(keyPair.getPrivate().getEncoded());

        // TODO: Send privateKeyString to the employee securely
        // The private key will need to be displayed as a message on the page
        // that a new employee is created on. The user who creates the new
        // employee will then need to securely send the private key to the
        // new employee. The private key must not be stored in the database.

        // Display a global message to the user who generated the
        // public-private key pair.
        // When the user closes the growl notification, the private key will
        // no longer be retrievable.
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Info",
                        "Private  key generated. Please send it to the "
                                +
                                "employee securely: " + privateKeyString));

        employeeEntityManager.persist(employee);

        firstName = "";
        lastName = "";
        username = "";
        password = "";
        labourGrade = Employee.LabourGrade.JS;
        isHumanResource = false;
        isSystemAdmin = false;

        employeeEntityManager.getAllEmployees();


        return "employeeList.xhtml";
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
