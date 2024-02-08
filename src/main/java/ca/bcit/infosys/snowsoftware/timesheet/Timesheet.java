package ca.bcit.infosys.snowsoftware.timesheet;

import ca.bcit.infosys.timesheet.TimesheetRow;
import ca.bcit.infosys.employee.Employee;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * This class represents a Timesheet in the Snow Software Solutions
 * enterprise system.
 *
 * @author Stanley Chow
 * @version 1.0
 */

@Dependent
@Entity
@Table(name = "Timesheet")
public class Timesheet implements Serializable {


    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The id of the timesheet.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timesheetId")
    private int timesheetId;

    @Column(name = "versionId")
    private int versionId;

    /** The employeeId of the associated employee. */
    @Column(name = "employeeId", insertable = false, updatable = false)
    private int employeeId;

    /**
     * The employee that owns the timesheet.
     */
    @ManyToOne
    @JoinColumn(name = "employeeId")
    private Employee employee;

    /** The date of Friday for the week of the timesheet. */
    @Column(name = "endDate", unique = true)
    @Temporal(TemporalType.DATE)
    private LocalDate endDate;

    /**
     * The approvalStatus for a Timesheet.
     */
    @Column(name = "approvalStatus")
    @Enumerated(EnumType.STRING)
    private ApprovalStatus approvalStatus;

    /**
     * Overtime hours logged in a Timesheet.
     */
    @Column(name = "overtime")
    private float overtime;

    /**
     * Flextime hours logged in a Timesheet.
     */
    @Column(name = "flextime")
    private float flextime;

    /**
     * Total hours logged in a Timesheet.
     */
    @Column(name = "totalHours")
    private float totalHours;

    /** The List of all details (i.e. rows) that the form contains. */
    @OneToMany(cascade = CascadeType.MERGE, mappedBy = "timesheet",
            fetch = FetchType.EAGER)
    private List<TimesheetRow> timesheetRows;

    /**
     * The date that the Timesheet was created.
     */
    @Column(name = "createdDate")
    @Temporal(TemporalType.DATE)
    private LocalDate createdDate;

    /**
     * The date that the Timesheet was last modified.
     */
    @Column(name = "modifiedDate")
    @Temporal(TemporalType.DATE)
    private LocalDate modifiedDate;


    /**
     * Enumerated type for a Timesheet's ApprovalStatus.
     */
    public enum ApprovalStatus {
        TENTATIVE,
        APPROVED,
        DENIED
    }

    /**
     * Zero argument constructor for a Timesheet.
     */
    public Timesheet(){}

    // TODO: parameterized constructors

    /**
     * The default approvalStatus for a newly created Timesheet is TENTATIVE.
     */
    @PostConstruct
    public void init() {
        approvalStatus = ApprovalStatus.TENTATIVE;
    }

    public int getTimesheetId() {
        return timesheetId;
    }

    public void setTimesheetId(int timesheetId) {
        this.timesheetId = timesheetId;
    }

    public int getVersionId() {
        return versionId;
    }

    public void setVersionId(int versionId) {
        this.versionId = versionId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public float getOvertime() {
        return overtime;
    }

    public void setOvertime(float overtime) {
        this.overtime = overtime;
    }

    public float getFlextime() {
        return flextime;
    }

    public void setFlextime(float flextime) {
        this.flextime = flextime;
    }

    public float getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(float totalHours) {
        this.totalHours = totalHours;
    }

    public List<TimesheetRow> getTimesheetRows() {
        return timesheetRows;
    }

    public void setTimesheetRows(List<TimesheetRow> timesheetRows) {
        this.timesheetRows = timesheetRows;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
    }
}
