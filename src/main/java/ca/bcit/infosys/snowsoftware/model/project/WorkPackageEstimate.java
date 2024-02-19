package ca.bcit.infosys.snowsoftware.model.project;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "WorkPackageEstimate")
public class WorkPackageEstimate implements Serializable {

    @Id
    @Column(name = "workPackageId")
    private String workPackageId;

    @OneToOne
    @JoinColumn(name = "workPackageId", referencedColumnName = "workPackageId")
    private WorkPackage workPackage;

    @Column(name = "budgetId")
    private int budgetId;

    public String getWorkPackageId() {
        return workPackageId;
    }

    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    public WorkPackage getWorkPackage() {
        return workPackage;
    }

    public void setWorkPackage(WorkPackage workPackage) {
        this.workPackage = workPackage;
    }

    public int getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(int budgetId) {
        this.budgetId = budgetId;
    }
}
