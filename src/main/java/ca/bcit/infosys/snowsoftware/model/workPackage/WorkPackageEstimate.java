package ca.bcit.infosys.snowsoftware.model.workPackage;

import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 * The WorkPackageEstimate class represents the estimate for a work package.
 * It is associated with a specific work package and budget.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Entity
@Table(name = "WorkPackageEstimate")
public class WorkPackageEstimate implements Serializable {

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
     * The budgetId variable represents the identifier of a budget.
     */
    @Column(name = "budgetId")
    private int budgetId;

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
     * Retrieves the identifier of the budget associated with this
     * WorkPackageEstimate.
     *
     * @return The identifier of the budget.
     */
    public int getBudgetId() {
        return budgetId;
    }

    /**
     * Sets the budget identifier for the WorkPackageEstimate.
     *
     * @param budgetId The identifier of the budget.
     */
    public void setBudgetId(int budgetId) {
        this.budgetId = budgetId;
    }
}
