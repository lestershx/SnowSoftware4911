package ca.bcit.infosys.timesheet;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;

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
    private LocalDate endDate;

    /**
     * Enumerated type for a Timesheet's ApprovalStatus.
     */
    enum ApprovalStatus {
        TENTATIVE,
        APPROVED,
        DENIED
    }

    /**
     * The approvalStatus for a Timesheet.
     */
    @Column(name = "approvalStatus")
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
    private LocalDate createdDate;

    /**
     * The date that the Timesheet was last modified.
     */
    @Column(name = "modifiedDate")
    private LocalDate modifiedDate;


    /**
     * The default approvalStatus for a newly created Timesheet is TENTATIVE.
     */
    @PostConstruct
    public void init() {
        approvalStatus = ApprovalStatus.TENTATIVE;
    }
}
