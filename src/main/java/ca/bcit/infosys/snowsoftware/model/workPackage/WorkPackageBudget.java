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
 * The WorkPackageBudget class represents the budget assigned to a specific
 * work package.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Entity
@Table(name = "WorkPackageBudget")
public class WorkPackageBudget implements Serializable {

    /**
     * The workPackageId variable represents the identifier of a work package.
     */
    @Id
    @Column(name = "workPackageId")
    private String workPackageId;

    /**
     * The workPackage variable represents the work package associated with a
     * WorkPackageBudget object.
     */
    @OneToOne
    @JoinColumn(name = "workPackageId", referencedColumnName = "workPackageId")
    private WorkPackage workPackage;

    /**
     * The budgetId variable represents the identifier of a budget assigned
     * to a Work Package.
     */
    @Column(name = "budgetId")
    private int budgetId;

    /**
     * Retrieves the identifier of a work package.
     *
     * @return The identifier of the work package.
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Sets the work package identifier for this WorkPackageBudget object.
     *
     * @param workPackageId The identifier of the work package.
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Retrieves the work package associated with this WorkPackageBudget object.
     *
     * @return The work package associated with this WorkPackageBudget object.
     */
    public WorkPackage getWorkPackage() {
        return workPackage;
    }

    /**
     * Sets the work package associated with this WorkPackageBudget object.
     *
     * @param workPackage The work package to be set.
     */
    public void setWorkPackage(WorkPackage workPackage) {
        this.workPackage = workPackage;
    }

    /**
     * Retrieves the identifier of the budget assigned to a work package.
     *
     * @return The identifier of the budget assigned to a work package.
     */
    public int getBudgetId() {
        return budgetId;
    }

    /**
     * Sets the identifier of the budget assigned to a work package.
     *
     * @param budgetId The identifier of the budget assigned to a work package.
     */
    public void setBudgetId(int budgetId) {
        this.budgetId = budgetId;
    }

    /**
     * Compares this WorkPackageBudget object with another object for equality.
     * Two WorkPackageBudget objects are considered equal
     * if they have the same budgetId,
     * workPackageId, and workPackage.
     *
     * @param o the object to compare with this WorkPackageBudget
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
        WorkPackageBudget that = (WorkPackageBudget) o;
        return budgetId == that.budgetId
                && Objects.equals(workPackageId, that.workPackageId)
                && Objects.equals(workPackage, that.workPackage);
    }

    /**
     * Generates a hash code for this WorkPackageBudget object.
     * The hash code is based on workPackageId, workPackage, and budgetId.
     *
     * @return a hash code value for this WorkPackageBudget object
     */
    @Override
    public int hashCode() {
        return Objects.hash(workPackageId, workPackage, budgetId);
    }

    /**
     * Returns a string representation of this WorkPackageBudget object.
     * The string contains the values of workPackageId,
     * workPackage, and budgetId.
     *
     * @return a string representation of this WorkPackageBudget object
     */
    @Override
    public String toString() {
        return "WorkPackageBudget{"
                + "workPackageId='" + workPackageId + '\''
                + ", workPackage=" + workPackage
                + ", budgetId=" + budgetId + '}';
    }
}
