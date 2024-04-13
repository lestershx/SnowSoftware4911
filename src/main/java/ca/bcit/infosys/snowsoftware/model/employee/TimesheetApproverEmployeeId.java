package ca.bcit.infosys.snowsoftware.model.employee;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

/**
 * This class represents the composite key for the TimesheetApproverEmployee.
 * The composite key is made up of the employeeId of the approver and the
 * employeeId of the employee that needs approval.
 * 
 * @author Betty Nguyen
 * @version 1.0
 */
@Embeddable
public class TimesheetApproverEmployeeId implements Serializable {
    /**
     * The timesheetApproverEmployeeId represents the employeeId of the
     * approver.
     */
    private int timesheetApproverEmployeeId;

    /**
     * The employeeId represents the employee id of the employee that is
     * needing approval.
     */
    private int employeeId;

    /**
     * Returns the TimesheetApproverEmployeeId.
     *
     * @return timesheetApproverEmployeeId as an int
     */
    public int getTimesheetApproverEmployeeId() {
        return timesheetApproverEmployeeId;
    }

    /**
     * Sets the timesheetApproverEmployeeId.
     *
     * @param timesheetApproverEmployeeId as an int.
     */
    public void setTimesheetApproverEmployeeId(
        int timesheetApproverEmployeeId) {
        this.timesheetApproverEmployeeId = timesheetApproverEmployeeId;
    }

    /**
     * Gets the EmployeeId.
     *
     * @return employeeId as an int.
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the EmployeeId.
     *
     * @param employeeId as an int.
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Comapres this TimesheetApproverEmployeeId object with the specific object
     * for equality.
     *
     * @param o the object to be compared for equality
     * @return true if the specified object is equal to this
     *      TimesheetApproverEmployeeId object, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TimesheetApproverEmployeeId that = (TimesheetApproverEmployeeId) o;
        return employeeId == that.employeeId
            && timesheetApproverEmployeeId == that.timesheetApproverEmployeeId;
    }

    /**
     * Computes the hash code value for this TimesheetApproverEmployeeId object.
     * The hash code is computed using the projectId and employeeId fields of
     * the object.
     *
     * @return the hash code value for this ProjectEmployeeId object
     */
    @Override
    public int hashCode() {
        return Objects.hash(timesheetApproverEmployeeId, employeeId);
    }
}
