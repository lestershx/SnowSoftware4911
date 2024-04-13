package ca.bcit.infosys.snowsoftware.model.employee;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 * This class represents the relationship between an employee 
 * and their approver.
 * 
 * @author Betty Nguyen
 * @version 1.0
 */
@Entity
@Table(name = "TimesheetApproverEmployee")
public class TimesheetApproverEmployee implements Serializable {
    /**
     * The composite key for the TimesheetApproverEmployee.
     */
    @EmbeddedId
    private TimesheetApproverEmployeeId compositeId;

    /**
     * The employee who is the timesheet approver.
     */
    @ManyToOne
    @JoinColumn(name = "timesheetApproverEmployeeId", insertable = false, 
        updatable = false)
    private Employee approver;

    /**
     * The employee who needs a timesheet approver.
     */
    @ManyToOne
    @JoinColumn(name = "employeeId", insertable = false, updatable = false)
    private Employee employee;

    /**
     * The no argument constructor for TimesheetApproverEmployee.
     */
    public TimesheetApproverEmployee() {

    }

    /**
     * The constructor for TimesheetApproverEmployee.
     * 
     * @param compKey the composite key for the TimesheetApproverEmployee
     */
    public TimesheetApproverEmployee(TimesheetApproverEmployeeId compKey) {
        compositeId = compKey;
    }

    /**
     * Gets the composite key for the TimesheetApproverEmployee.
     * 
     * @return the composite key as an int
     */
    public int getTimesheetApproverEmployeeId() {
        return compositeId.getTimesheetApproverEmployeeId();
    }

    /**
     * Sets the composite key for the TimesheetApproverEmployee.
     * 
     * @param timesheetApproverEmployeeId the new composite key
     */
    public void setTimesheetApproverEmployeeId(
        int timesheetApproverEmployeeId) {
        compositeId.setTimesheetApproverEmployeeId(timesheetApproverEmployeeId);
    }

    /**
     * Getter for employee ID.
     * 
     * @return the employee ID as an int
     */
    public int getEmployeeId() {
        return compositeId.getEmployeeId();
    }

    /**
     * Setter for employee ID.
     * 
     * @param timesheetApproverEmployeeId the new employee ID
     */
    public void setEmployeeId(int timesheetApproverEmployeeId) {
        compositeId.setEmployeeId(timesheetApproverEmployeeId);
    }

    /**
     * Getter for the timesheet approver.
     * 
     * @return the timesheet approver
     */
    public Employee getApprover() {
        return approver;
    }

    /**
     * Setter for the timesheet approver.
     * 
     * @param approver the new timesheet approver
     */
    public void setApprover(Employee approver) {
        this.approver = approver;
    }

    /**
     * Getter for the employee.
     * 
     * @return the employee
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Setter for the employee.
     * 
     * @param employee the new employee
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
