package ca.bcit.infosys.snowsoftware.model.employee;

import jakarta.enterprise.context.Dependent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/**
 * This class represents an Employee in the Snow Software Solutions
 * enterprise system.
 * It has the following children classes: EmployeeManager,ProjectManager,
 * SystemAdmin, HumanResource, ResponsibleEngineer to indicate a role hierarchy.
 *
 * @author Brandon Chan, Betty Nguyen, Amedeo Romano
 * @version 1.0
 */
@Dependent
@Entity
@Table(name = "Employee")
public class Employee implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The id of the Employee.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employeeId")
    private int employeeId;

    /**
     * The first name of the Employee.
     */
    @Column(name = "firstName")
    private String firstName;

    /**
     * The last name of the Employee.
     */
    @Column(name = "lastName")
    private String lastName;

    /**
     * The username of the Employee.
     */
    @Column(name = "username")
    private String username;

    /**
     * The password of the Employee.
     */
    @Column(name = "password")
    private String password;

    /**
     * labourGrade represents an Employee's labour grade.
     * NOTE: the names of the grades are temporary.
     * Should be reviewed and changed later.
     */
    public enum LabourGrade {
        /**
         * Pay grade Junior Manager.
         */
        JS,

        /**
         * Pay grade Director Manager.
         */
        DS,

        /**
         * Pay grade level 1.
         */
        P1,

        /**
         * Pay grade level 2.
         */
        P2,

        /**
         * Pay grade level 3.
         */
        P3,

        /**
         * Pay grade level 4.
         */
        P4,

        /**
         * Pay grade level 5.
         */
        P5,

        /**
         * Pay grade level 6.
         */
        P6
    }

    /**
     * Represents the encrypted private key of an Employee.
     */
    @Column(name = "EncryptedPrivateKey")
    private String encryptedPrivateKey;

    /**
     * Represents the salt of an Employee.
     *
     * The salt is a random value added to the password before hashing it.
     * This adds a layer of security by preventing precomputed hash attacks.
     */
    @Column(name = "Salt")
    private String salt;

    /**
     * The labour grade id of the Employee.
     */
    @Column(name = "labourGradeId")
    private int labourGradeId;

    /**
     * The number of sick days the Employee has taken.
     * Increases by 1 for each sick day the employee has taken.
     */
    @Column(name = "sickDays")
    private int sickDaysTaken;

    /**
     * The number of flex days the Employee has.
     */
    @Column(name = "flexDays")
    private float flexDays;

    /**
     * The number of vacation days the Employee has earned.
     */
    @Column(name = "vacationDays")
    private float vacationDays;


    /**
     * Boolean represents if employee is Human Resources staff.
     */
    @Column(name = "isHumanResource")
    private boolean isHumanResource;

    /**
     * Boolean represents if employee is System Administrator.
     */
    @Column(name = "isSystemAdmin")
    private boolean isSystemAdmin;

    /**
     * This employee's supervisor.
     */
    @ManyToOne
    @JoinColumn(name = "supervisorId")
    private Employee supervisor;

    /**
     * The list of employees an individual employee manages.
     */
    @OneToMany(mappedBy = "supervisor")
    private List<Employee> subordinates = new ArrayList<>();

    /**
     * Represents the set of employees that can approve this employee's
     * timesheets. A set is used here since an employee should only appear
     * once in the collection.
     */
    @ManyToMany
    @JoinTable(name = "TimesheetApproverEmployee",
        joinColumns = @JoinColumn(name = "timesheetApproverEmployeeId"),
        inverseJoinColumns = @JoinColumn(name = "employeeId"))
    private Set<Employee> timesheetApprovers = new HashSet<>();

    /**
     * Represents the set of employees that this employee can
     * approve timesheets for. A set is used here since an employee
     * should only appear once in the collection.
     */
    @ManyToMany(mappedBy = "timesheetApprovers")
    private Set<Employee> employeesToApproveTimesheetsFor = new HashSet<>();

    /**
     * The no argument constructor for an Employee.
     * Used to create new employees from within the application.
     */
    public Employee() {
    }

    /**
     * Getter for the employeeId.
     *
     * @return employeeId.
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Setter for the employeeId.
     *
     * @param employeeId to set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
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
     * @param firstName to set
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
     * @param lastName to set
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
     * @param username to set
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
     * @param password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Getter for the labour grade id.
     *
     * @return labourGradeId
     */
    public int getLabourGradeId() {
        return labourGradeId;
    }

    /**
     * Setter for the labour grade id.
     *
     * @param labourGradeId to set
     */
    public void setLabourGradeId(int labourGradeId) {
        this.labourGradeId = labourGradeId;
    }

    /**
     * Getter for the sickDaysTaken.
     *
     * @return sickDaysTaken
     */
    public int getSickDaysTaken() {
        return sickDaysTaken;
    }

    /**
     * Increments the number of sick days taken.
     */
    public void incrementSickDaysTaken() {
        sickDaysTaken++;
    }

    /**
     * Getter for flexDays.
     *
     * @return flexDays
     */
    public float getFlexDays() {
        return flexDays;
    }

    /**
     * Setter for flexDays.
     *
     * @param flexDays to set
     */
    public void setFlexDays(float flexDays) {
        this.flexDays = flexDays;
    }

    /**
     * Getter for vacationDays.
     *
     * @return vacationDays
     */
    public float getVacationDays() {
        return vacationDays;
    }

    /**
     * Setter for vacationDays.
     *
     * @param vacationDays to set
     */
    public void setVacationDays(float vacationDays) {
        this.vacationDays = vacationDays;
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
     * @param humanResource to be set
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
     * @param systemAdmin to be set
     */
    public void setSystemAdmin(boolean systemAdmin) {
        isSystemAdmin = systemAdmin;
    }

    /**
     * Retrieves the encrypted private encrypted key of the employee.
     *
     * @return The encrypted private encrypted key of the employee as a string.
     */
    public String getEncryptedPrivateKey() {
        return encryptedPrivateKey;
    }

    /**
     * Sets the private encrypted key of the employee.
     *
     * @param encryptedPrivateKey The encrypted private key to set.
     */
    public void setEncryptedPrivateKey(String encryptedPrivateKey) {
        this.encryptedPrivateKey = encryptedPrivateKey;
    }

    /**
     * Retrieves the salt value associated with the Employee object.
     *
     * @return The salt value as an integer.
     */
    public String getSalt() {
        return salt;
    }

    /**
     * Sets the salt value associated with the Employee object.
     *
     * @param salt The salt value to set.
     */
    public void setSalt(String salt) {
        this.salt = salt;
    }

    /**
     * Getter for the supervisor.
     * @return supervisor
     */
    public Employee getSupervisor() {
        return supervisor;
    }

    /**
     * Setter for the supervisor.
     * @param supervisor to be set
     */
    public void setSupervisor(Employee supervisor) {
        this.supervisor = supervisor;
    }

    /**
     * Getter for subordinates.
     * @return subordinates
     */
    public List<Employee> getSubordinates() {
        return subordinates;
    }

    /**
     * Setter for subordinates.
     * @param subordinates to be set
     */
    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    /**
     * Getter for timesheetApprovers.
     * @return timesheetApprovers
     */
    public Set<Employee> getTimesheetApprovers() {
        return timesheetApprovers;
    }


    /**
     * Setter for timesheetApprovers.
     * @param timesheetApprovers to be set.
     */
    public void setTimesheetApprovers(Set<Employee> timesheetApprovers) {
        this.timesheetApprovers = timesheetApprovers;
    }

    /**
     * Gets all employees that have been delegated to this employee
     * for them to approve those employees' timesheets.
     *
     * @return employeesToApproveTimesheetsFor
     */
    public Set<Employee> getEmployeesToApproveTimesheetsFor() {
        return employeesToApproveTimesheetsFor;
    }

    /**
     * Sets the employees that have been delegated to this employee
     * for them to approve those employees' timesheets.
     * @param toApprove the employee(s) to be set
     */
    public void setEmployeesToApproveTimesheetsFor(Set<Employee> toApprove) {
        this.employeesToApproveTimesheetsFor = toApprove;
    }

    /**
     * Returns the employee info as a string.
     * Returns the hash code for this employee object.
     * @return hash code for this employee object
     */
    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }

    /**
     * Compares other object to the current Employee object.
     * @param obj other object
     * @return true if the objects are the same, vice versa
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        Employee otherEmp = (Employee) obj;
        return this.employeeId == otherEmp.employeeId
                && this.firstName.equals(otherEmp.firstName)
                && this.lastName.equals(otherEmp.lastName);
    }

    /**
     * Returns the employee info as a string.
     * @return employee info as a string
     */
    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", username='" + username + '\'' +
                '}';
    }
}
