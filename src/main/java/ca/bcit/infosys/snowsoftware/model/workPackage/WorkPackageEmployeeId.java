package ca.bcit.infosys.snowsoftware.model.workPackage;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

/**
 * The WorkPackageEmployeeId class represents the composite key of the
 * WorkPackageEmployee class.
 * It consists of the workPackageId and employeeId fields.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Embeddable
public class WorkPackageEmployeeId implements Serializable {

    /**
     * The workPackageId variable represents the identifier of a work package.
     */
    private String workPackageId;

    /**
     * The employeeId variable represents the identifier of an employee.
     */
    private int employeeId;

    /**
     * Retrieves the work package ID associated with this
     * WorkPackageEmployeeId instance.
     *
     * @return a String representing the work package ID
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Sets the work package ID for this instance of the
     * WorkPackageEmployeeId class.
     *
     * @param workPackageId a String representing the new work package ID to set
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Retrieves the employee ID associated with this WorkPackageEmployeeId
     * instance.
     *
     * @return an int representing the employee ID
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the employee ID for this instance of the WorkPackageEmployeeId
     * class.
     *
     * @param employeeId the new employee ID to set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Compares this WorkPackageEmployeeId instance with the specified object
     * for equality.
     *
     * @param o the object to compare with
     * @return true if the specified object is equal to this
     *      WorkPackageEmployeeId instance, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkPackageEmployeeId that = (WorkPackageEmployeeId) o;
        return employeeId == that.employeeId && Objects.equals(workPackageId,
                that.workPackageId);
    }

    /**
     * Generates a hash code value for the WorkPackageEmployeeId instance.
     *
     * The hash code is computed by combining the hash codes of the
     * workPackageId and employeeId
     * fields using the Objects.hash() method.
     *
     * @return the hash code value for the WorkPackageEmployeeId instance
     */
    @Override
    public int hashCode() {
        return Objects.hash(workPackageId, employeeId);
    }
}