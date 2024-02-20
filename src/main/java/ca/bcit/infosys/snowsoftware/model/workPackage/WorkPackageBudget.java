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
}
