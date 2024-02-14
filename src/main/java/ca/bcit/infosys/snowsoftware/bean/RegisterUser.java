package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The RegisterUser class represents a new employee being registered.
 *
 * @author Izabelle Datayan
 * @version 1.0
 */
@Named
@SessionScoped
public class RegisterUser implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * An injected instance of the EmployeeEntityManager to query the database.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * Represents the new employee's first name
     */
    private String firstName;

    /**
     * Represents the new employee's last name
     */
    private String lastName;

    /**
     * Represents the new employee's username
     */
    private String username;

    /**
     * Represents the new employee's password
     */
    private String password;

    /*
        TODO: The value of the labour grades may be subject to change so be sure to change both
        the enum and the LabourGradeItems as well
     */

    /**
     * The values of different labour grades
     */
    public enum LabourGrade { P1, P2, P3, P4, P5, P6, JS, DS };

    private LabourGrade labourGrade;

    /**
     * The labour grades that will appear on the front end as a dropdown list
     */
    private static Map<String, LabourGrade> labourGradeItems;
    static {
        labourGradeItems = new LinkedHashMap<String, LabourGrade>();
        labourGradeItems.put("P1", LabourGrade.P1); // label, value
        labourGradeItems.put("P2", LabourGrade.P2);
        labourGradeItems.put("P3", LabourGrade.P3);
        labourGradeItems.put("P4", LabourGrade.P4);
        labourGradeItems.put("P5", LabourGrade.P5);
        labourGradeItems.put("P6", LabourGrade.P6);
        labourGradeItems.put("JS", LabourGrade.JS);
        labourGradeItems.put("DS", LabourGrade.DS);
    };

    /**
     * Getter for the firstName.
     * @return firstName
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Setter for the firstName.
     * @param firstName to be set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Getter for the lastName.
     * @return lastName
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Setter for the lastName.
     * @param lastName to be set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Getter for the username.
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Setter for the username.
     * @param username to be set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Getter for the password.
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Setter for the password.
     * @param password to be set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Getter for the labourGrade.
     * @return labourGrade
     */
    public LabourGrade getLabourGrade() {
        return labourGrade;
    }

    /**
     * Setter for the labourGrade.
     * @param labourGrade to be set
     */
    public void setLabourGrade(
        LabourGrade labourGrade) {
        this.labourGrade = labourGrade;
    }

    /**
     * Getter for the labourGradeItems.
     * @return labourGradeItems
     */
    public Map<String, LabourGrade> getLabourGradeItems() { return labourGradeItems; }

    /**
     * Adds a new employee and adds it to the database.
     */
    public void addEmployee() {
        //TODO: not sure which employee to use, right now its using the one from model/employee/Employee
        Employee employee = new Employee();
        employeeEntityManager.persist(employee);
    }


}
