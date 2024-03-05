package ca.bcit.infosys.snowsoftware.model.workPackage;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


import java.io.Serializable;
import java.util.Objects;

/**
 * The WorkPackageEmployee class represents the association table
 * between the WorkPackage and Employee entities. It stores the relationship
 * between a work package and an employee, along with the associated type.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Entity
@Table(name = "WorkPackageEmployee")
@IdClass(WorkPackageEmployeeId.class)
public class WorkPackageEmployee implements Serializable {

    /**
     * The workPackageId field represents the identifier of a work package.
     * It is used as a primary key in the WorkPackageEmployee class and as a
     * foreign key in the WorkPackage class.
     */
    @Id
    @Column(name = "workPackageId")
    private String workPackageId;

    /**
     * The employeeId field represents the identifier of an employee.
     */
    @Id
    @Column(name = "employeeId")
    private int employeeId;

    /**
     * This variable represents the associated type of a work package employee.
     * It is used to store the type of association between a work package and
     * an employee.
     */
    @Column(name = "associatedType")
    private String associatedType;

    /**
     * The workPackage variable represents the associated work package of a
     * WorkPackageEmployee instance.
     */
    @ManyToOne
    @JoinColumn(name = "workPackageId", insertable = false, updatable = false)
    private WorkPackage workPackage;

    /**
     * The employee variable represents the associated employee of a
     * WorkPackageEmployee instance.
     * It is used to store the employee entity associated with a work package
     * and an employee.
     */
    @ManyToOne
    @JoinColumn(name = "employeeId", insertable = false, updatable = false)
    private Employee employee;

    /**
     * Retrieves the work package ID associated with this WorkPackageEmployee
     * instance.
     *
     * @return a String representing the work package ID
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Sets the work package ID for the WorkPackageEmployee instance.
     *
     * @param workPackageId the new work package ID to set
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Retrieves the employee ID associated with this WorkPackageEmployee
     * instance.
     *
     * @return an int representing the employee ID
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the employee ID for this WorkPackageEmployee instance.
     *
     * @param employeeId the new employee ID to set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Retrieves the associated type of this WorkPackageEmployee instance.
     *
     * @return a String representing the associated type
     */
    public String getAssociatedType() {
        return associatedType;
    }

    /**
     * Sets the associated type of this WorkPackageEmployee instance.
     *
     * @param associatedType the new associated type to set for this
     *                       WorkPackageEmployee instance
     */
    public void setAssociatedType(String associatedType) {
        this.associatedType = associatedType;
    }

    /**
     * Retrieves the work package associated with this WorkPackageEmployee
     * instance.
     *
     * @return the WorkPackage associated with this WorkPackageEmployee
     */
    public WorkPackage getWorkPackage() {
        return workPackage;
    }

    /**
     * Sets the WorkPackage for this instance of the WorkPackageEmployee
     * class.
     *
     * @param workPackage the new WorkPackage to set
     */
    public void setWorkPackage(WorkPackage workPackage) {
        this.workPackage = workPackage;
    }

    /**
     * Retrieves the Employee associated with this WorkPackageEmployee instance.
     *
     * @return the Employee associated with this WorkPackageEmployee
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Sets the Employee for this WorkPackageEmployee instance.
     *
     * @param employee the Employee to set
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}

/**
 * The WorkPackageEmployeeId class represents the composite key of the
 * WorkPackageEmployee class.
 * It consists of the workPackageId and employeeId fields.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
class WorkPackageEmployeeId implements Serializable {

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

    @Override
    public String toString() {
        return "WorkPackageEmployeeId{"
                + "workPackageId='" + workPackageId + '\''
                + ", employeeId=" + employeeId + '}';
    }
}
