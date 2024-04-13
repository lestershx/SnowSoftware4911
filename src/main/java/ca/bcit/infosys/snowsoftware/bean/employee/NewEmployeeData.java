package ca.bcit.infosys.snowsoftware.bean.employee;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.util.Message;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.ResourceBundle;

import org.mindrot.jbcrypt.BCrypt;

/**
 * The RegisterEmployee class represents a new employee being registered.
 *
 * @author Izabelle Datayan, Amedeo Romano
 * @version 1.0
 */
@Named("RegisterEmployee")
@RequestScoped
public class NewEmployeeData implements Serializable {

    /**
     * The labour grades that will appear on the front end as a dropdown list.
     */
    private static final Map<String, Employee.LabourGrade> LABOUR_GRADE_ITEMS;

    static {
        LABOUR_GRADE_ITEMS = new LinkedHashMap<>();
        LABOUR_GRADE_ITEMS.put("JS", Employee.LabourGrade.JS);
        LABOUR_GRADE_ITEMS.put("DS", Employee.LabourGrade.DS);
        LABOUR_GRADE_ITEMS.put("P1", Employee.LabourGrade.P1);
        LABOUR_GRADE_ITEMS.put("P2", Employee.LabourGrade.P2);
        LABOUR_GRADE_ITEMS.put("P3", Employee.LabourGrade.P3);
        LABOUR_GRADE_ITEMS.put("P4", Employee.LabourGrade.P4);
        LABOUR_GRADE_ITEMS.put("P5", Employee.LabourGrade.P5);
        LABOUR_GRADE_ITEMS.put("P6", Employee.LabourGrade.P6);
    }

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The EmployeeData class that holds data to be accessed
     * by the EmployeeEntityManager to perform CRUD operations.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * An injected instance of the EmployeeEntityManager to query the database.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * Represents the new employee's employee ID.
     */
    @NotNull
    private Integer employeeID;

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
     * Represents an employee's labour grade. Initialized to
     * the default, the lowest level labour grade P1.
     */
    @NotNull
    private Employee.LabourGrade labourGrade = Employee.LabourGrade.P1;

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
     * The text value of what a user puts into the
     * supervisor search bar.
     */
    private String searchSupervisorText;

    /**
     * A string used for input validation.
     */
    private final String fieldRequired = "This field is required";

    /**
     * Getter for the employeeID.
     *
     * @return the id of the employee
     */
    public Integer getEmployeeID() {
        return employeeID;
    }

    /**
     * Setter for the employeeID.
     *
     * @param employeeID to be set
     */
    public void setEmployeeID(Integer employeeID) {
        this.employeeID = employeeID;
    }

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
        employeeData.checkUsernameAlreadyExists(context, bundle, username);
        if (context.isValidationFailed()) {
            return "failure";
        }

        isHumanResource = Objects.equals(selectedRole, "HUMAN_RESOURCES");

        isSystemAdmin = Objects.equals(selectedRole, "SYSTEM_ADMIN");

        int labourGradeId = EmployeeData.P1;

        switch (labourGrade) {
            case JS -> {
                labourGradeId = EmployeeData.JS;
            }
            case DS -> {
                labourGradeId = EmployeeData.DS;
            }
            case P1 -> {
                labourGradeId = EmployeeData.P1;
            }
            case P2 -> {
                labourGradeId = EmployeeData.P2;
            }
            case P3 -> {
                labourGradeId = EmployeeData.P3;
            }
            case P4 -> {
                labourGradeId = EmployeeData.P4;
            }
            case P5 -> {
                labourGradeId = EmployeeData.P5;
            }
            case P6 -> {
                labourGradeId = EmployeeData.P6;
            }
            default -> {
                FacesMessage
                    message = new FacesMessage(bundle.getString(
                    "noLabourGradeSelected"));
                message.setSeverity(FacesMessage.SEVERITY_ERROR);
                context.addMessage("registerForm:labourGradeDropDownField",
                    message);
            }
        }
        
        int supervisorId = employeeData.
            extractIdFromDropDownString(searchSupervisorText);
        if (supervisorId == -1) {
            Message.getMessage("addEmployeeForm:supervisorTextSearchDropDown",
                "messages", "supervisorNotExist", null);
            context.validationFailed();
            return "failure";
        }

        if (employeeData.checkEmployeeIDUnique(employeeID)) {
            Employee employee = new Employee();
            employee.setEmployeeId(employeeID);
            employee.setFirstName(firstName);
            employee.setLastName(lastName);
            employee.setUsername(username);
            employee.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
            employee.setLabourGradeId(labourGradeId);
            employee.setHumanResource(isHumanResource);
            employee.setSystemAdmin(isSystemAdmin);
            employee.setIsArchived(false);

            employeeEntityManager.persist(employee);

            employeeEntityManager.
                assignSupervisor(supervisorId, employee.getEmployeeId());

            resetEmployeeFields();
        } else {
            Message.getMessage("addEmployeeForm:employeeIDRegisterInputField",
                "messages", "employeeIDError", null);
            context.validationFailed();
            if (context.isValidationFailed()) {
                return "failure";
            }
        }

        employeeData.refreshList();
        employeeData.changeEmployeeList(false, 0);
        return "";
    }

    /**
     * Resets the fields for the Employee.
     */
    public void resetEmployeeFields() {
        employeeID = null;
        firstName = "";
        lastName = "";
        username = "";
        password = "";
        labourGrade = Employee.LabourGrade.P1;
        isHumanResource = false;
        isSystemAdmin = false;
    }

    /**
     * Validates the employee ID.
     * @param context the FacesContext instance for the current request
     * @param component the UIComponent being validated
     * @param value the value of the component being validated
     */
    public void validateEmployeeId(
        FacesContext context, UIComponent component, Object value) {
        try {
            if (value instanceof Integer) {
                Integer id = (Integer) value;
                if (id < 0) {
                    FacesMessage message = Message.getMessage(
                        "messages", "employeeIdFormat", null);
                    message.setSeverity(FacesMessage.SEVERITY_ERROR);
                    throw new ValidatorException(message);
                }
            } else if (value instanceof String) {
                FacesMessage message = Message.getMessage(
                    "messages", "employeeIdFormat", null);
                message.setSeverity(FacesMessage.SEVERITY_ERROR);
                throw new ValidatorException(message);
            }
        } catch (NumberFormatException e) {
            FacesMessage message = Message.getMessage(
                "messages", "employeeIdFormat", null);
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            throw new ValidatorException(message);
        }
    }
}
