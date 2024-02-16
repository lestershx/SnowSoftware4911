package ca.bcit.infosys.snowsoftware.model.employee;

import jakarta.enterprise.context.Dependent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serial;
import java.io.Serializable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

/**
 * This class represents an Employee in the Snow Software Solutions
 * enterprise system.
 * It has the following children classes: EmployeeManager,ProjectManager,
 * SystemAdmin, HumanResource, ResponsibleEngineer to indicate a role hierarchy.
 *
 * @author Brandon Chan, Betty Nguyen
 * @version 1.0
 */
@Dependent
@Entity
@Table(name = "Employee")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "role",
        columnDefinition =
            "ENUM('EMPLOYEE_MANAGER', 'PROJECT_MANAGER', 'SYSTEM_ADMIN', 'HUMAN_RESOURCE', 'RESPONSIBLE_ENGINEER')",
        discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("Employee")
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
     * Role represents the Employee's role.
     */
    public enum Role {

        /**
         * Employee Manager role.
         */
        EMPLOYEE_MANAGER,

        /**
         * Project Manager role.
         */
        PROJECT_MANAGER,

        /**
         * System Administrator role.
         */
        SYSTEM_ADMIN,

        /**
         * Human Resource role.
         */
        HUMAN_RESOURCE,

        /**
         * Responsible Engineer role.
         */
        RESPONSIBLE_ENGINEER
    }

    /**
     * The role of the Employee.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "role", insertable=false, updatable=false)
    private Role role;

    /**
     * labourGrade represents an Employee's labour grade.
     * NOTE: the names of the grades are temporary.
     * Should be reviewed and changed later.
     */
    public enum LabourGrade {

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
        P6,

        /**
         * Pay grade Junior Manager.
         */
        JS,

        /**
         * Pay grade Director Manager.
         */
        DS
    }

    /**
     * The labour grade of the Employee.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "labourGrade")
    private LabourGrade labourGrade;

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
     * Getter for the role.
     *
     * @return role
     */
    public Role getRole() {
        return role;
    }

    /**
     * Setter for the role.
     * @param role to set
     */
    public void setRole(Role role) {
        this.role = role;
    }

    /**
     * Getter for the labour grade.
     *
     * @return labourGrade
     */
    public LabourGrade getLabourGrade() {
        return labourGrade;
    }

    /**
     * Setter for the labour grade.
     *
     * @param labourGrade to set
     */
    public void setLabourGrade(LabourGrade labourGrade) {
        this.labourGrade = labourGrade;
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
}
