package ca.bcit.infosys.snowsoftware.model.workPackage;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Objects;

/**
 * The WorkPackageEstimate class represents the estimate for a work package.
 * It is associated with a specific work package and budget.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Entity
@Table(name = "WorkPackageEstimate")
public class WorkPackageEstimatedBudget implements Serializable {

    /**
     * The workPackageId variable represents the identifier of a work package.
     * It is a unique string that identifies a specific work package.
     */
    @Id
    @Column(name = "workPackageId")
    private String workPackageId;

    /**
     * The workPackage variable represents a work package associated with a
     * WorkPackageEstimate.
     */
    @OneToOne
    @JoinColumn(name = "workPackageId", referencedColumnName = "workPackageId")
    private WorkPackage workPackage;

    /**
     * The personDayId variable represents the identifier of a personDay.
     */
    @Column(name = "personDayId")
    private int personDayId;

    /**
     * Retrieves the identifier of the work package.
     *
     * @return The identifier of the work package.
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Sets the identifier of the work package.
     *
     * @param workPackageId The identifier of the work package.
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Retrieves the WorkPackage associated with this WorkPackageEstimate.
     *
     * @return The WorkPackage associated with this WorkPackageEstimate.
     */
    public WorkPackage getWorkPackage() {
        return workPackage;
    }

    /**
     * Sets the WorkPackage associated with this WorkPackageEstimate.
     *
     * @param workPackage The WorkPackage to be set.
     */
    public void setWorkPackage(WorkPackage workPackage) {
        this.workPackage = workPackage;
    }

    /**
     * Retrieves the identifier of the personDay associated with this
     * WorkPackageEstimate.
     *
     * @return The identifier of the personDay.
     */
    public int getPersonDayId() {
        return personDayId;
    }

    /**
     * Sets the personDay identifier for the WorkPackageEstimate.
     *
     * @param personDayId The identifier of the budget.
     */
    public void setPersonDayId(int personDayId) {
        this.personDayId = personDayId;
    }

    /**
     * Compares this WorkPackageEstimatedBudget object
     * with another object for equality.
     * Two WorkPackageEstimatedBudget objects are considered equal
     * if they have the same personDayId, workPackageId, and workPackage.
     *
     * @param o the object to compare with this WorkPackageEstimatedBudget
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkPackageEstimatedBudget that = (WorkPackageEstimatedBudget) o;
        return personDayId == that.personDayId
                && Objects.equals(workPackageId, that.workPackageId)
                && Objects.equals(workPackage, that.workPackage);
    }

    /**
     * Generates a hash code for this WorkPackageEstimatedBudget object.
     * The hash code is based on workPackageId, workPackage, and personDayId.
     *
     * @return a hash code value for this WorkPackageEstimatedBudget object
     */
    @Override
    public int hashCode() {
        return Objects.hash(workPackageId, workPackage, personDayId);
    }

    /**
     * Returns a string representation of this
     * WorkPackageEstimatedBudget object.
     * The string contains the values of
     * workPackageId, workPackage, and personDayId.
     *
     * @return a string representation of this WorkPackageEstimatedBudget object
     */
    @Override
    public String toString() {
        return "WorkPackageEstimatedBudget{"
                + "workPackageId='" + workPackageId + '\''
                + ", workPackage=" + workPackage
                + ", personDayId=" + personDayId + '}';
    }
}
