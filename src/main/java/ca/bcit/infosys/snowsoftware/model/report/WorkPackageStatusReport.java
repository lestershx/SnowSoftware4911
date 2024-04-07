package ca.bcit.infosys.snowsoftware.model.report;


import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "WorkPackageStatusReport")
public class WorkPackageStatusReport implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workPackageStatusReportId")
    private String workPackageStatusReportId;

    @ManyToOne
    @JoinColumn(name = "workPackageId", referencedColumnName = "workPackageId")
    private WorkPackage workPackage;

    @Column(name = "reportStartDate")
    private LocalDate reportStartDate;

    @Column(name = "reportEndDate")
    private LocalDate reportEndDate;

    @Column(name = "responsibleEngineer")
    private String responsibleEngineer;//be employeeId instead??

    @Column(name = "workAccomplishedDescription")
    private String workAccomplishedDescription;

    @Column(name = "workPlannedDescription")
    private String workPlannedDescription;

    @Column(name = "currentProblemDescription")
    private String currentProblemDescription;

    @Column(name = "futureProblemDescription")
    private String futureProblemDescription;

    public String getWorkPackageStatusReportId() {
        return workPackageStatusReportId;
    }

    public void setWorkPackageStatusReportId(String workPackageStatusReportId) {
        this.workPackageStatusReportId = workPackageStatusReportId;
    }

    public WorkPackage getWorkPackage() {
        return workPackage;
    }

    public void setWorkPackage(WorkPackage workPackage) {
        this.workPackage = workPackage;
    }

    public LocalDate getReportStartDate() {
        return reportStartDate;
    }

    public void setReportStartDate(LocalDate reportStartDate) {
        this.reportStartDate = reportStartDate;
    }

    public LocalDate getReportEndDate() {
        return reportEndDate;
    }

    public void setReportEndDate(LocalDate reportEndDate) {
        this.reportEndDate = reportEndDate;
    }

    public String getResponsibleEngineer() {
        return responsibleEngineer;
    }

    public void setResponsibleEngineer(String responsibleEngineer) {
        this.responsibleEngineer = responsibleEngineer;
    }

    public String getWorkAccomplishedDescription() {
        return workAccomplishedDescription;
    }

    public void setWorkAccomplishedDescription(String workAccomplishedDescription) {
        this.workAccomplishedDescription = workAccomplishedDescription;
    }

    public String getWorkPlannedDescription() {
        return workPlannedDescription;
    }

    public void setWorkPlannedDescription(String workPlannedDescription) {
        this.workPlannedDescription = workPlannedDescription;
    }

    public String getCurrentProblemDescription() {
        return currentProblemDescription;
    }

    public void setCurrentProblemDescription(String currentProblemDescription) {
        this.currentProblemDescription = currentProblemDescription;
    }

    public String getFutureProblemDescription() {
        return futureProblemDescription;
    }

    public void setFutureProblemDescription(String futureProblemDescription) {
        this.futureProblemDescription = futureProblemDescription;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WorkPackageStatusReport that = (WorkPackageStatusReport) o;
        return Objects.equals(workPackageStatusReportId, that.workPackageStatusReportId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(workPackageStatusReportId);
    }

    @Override
    public String toString() {
        return "WorkPackageStatusReport{" +
                "workPackageStatusReportId='" + workPackageStatusReportId + '\'' +
                ", workPackage=" + workPackage +
                ", reportStartDate=" + reportStartDate +
                ", reportEndDate=" + reportEndDate +
                ", responsibleEngineer='" + responsibleEngineer + '\'' +
                '}';
    }
}
