package ca.bcit.infosys.snowsoftware.model.timesheet;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import java.io.Serial;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
     * The maximum amount of regular hours worked in a Timesheet/week.
     */
    public static final float MAX_REGULAR_HOURS = 40.0f;

    /** Week fields of week ending on Friday. */
    public static final WeekFields FRIDAY_END
        = WeekFields.of(DayOfWeek.SATURDAY, 1);

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * The id of the Timesheet.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timesheetId")
    private int timesheetId;

    /**
     * The version of the Timesheet.
     */
    @Column(name = "versionId")
    private int versionId;

    /**
     * The employeeId of the associated employee.
     */
    @Column(name = "employeeId", insertable = false, updatable = false)
    private int employeeId;

    /**
     * The employee that owns the timesheet.
     */
    @ManyToOne
    @JoinColumn(name = "employeeId")
    private Employee employee;

    /**
     * The date of Friday for the week of the timesheet.
     */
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
     * Flextime hours accrued in a Timesheet.
     */
    @Column(name = "flextime")
    private float flextime;

    /**
     * Total hours logged in a Timesheet.
     */
    @Column(name = "totalHours")
    private float totalHours;

    /**
     * The List of all TimesheetRows that the Timesheet contains.
     */
    @OneToMany(
            cascade = CascadeType.ALL,
            mappedBy = "timesheet",
            fetch = FetchType.EAGER,
            orphanRemoval = true)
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
     * The encrypted hash of the Timesheet.
     */
    @Column(name = "electronicSignature")
    private String electronicSignature;

    /**
     * Enumerated type for a Timesheet's ApprovalStatus.
     */
    public enum ApprovalStatus {

        /**
         * Default status prior to review.
         */
        TENTATIVE,

        /**
         * Status if approved by Timesheet reviewer.
         */
        APPROVED,

        /**
         * Status if denied by Timesheet reviewer.
         */
        DENIED
    }

    /**
     * Constructor for Timesheet.
     * Initialize a Timesheet with 5 rows, no employee and
     * to the current date.
     */
    public Timesheet() {
        timesheetRows = new ArrayList<TimesheetRow>();
        endDate = LocalDate.now().
                with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));

        //for (int i = 0; i < INITIAL_ROWS; i++) {
        //    addRow();
        //}

        approvalStatus = ApprovalStatus.TENTATIVE;
        versionId = 1;
        createdDate = LocalDate.now();

    }

    /**
     * Creates new timesheet initialized with 5 rows.  Date is adjusted
     * to Friday.
     *
     * @param employee owner of timesheet
     * @param endDate  date in timesheet week
     */
    public Timesheet(Employee employee, LocalDate endDate) {
        timesheetRows = new ArrayList<TimesheetRow>();
        this.employee = employee;
        this.endDate = endDate.
                with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));


        approvalStatus = ApprovalStatus.TENTATIVE;
        versionId = 1;
        createdDate = LocalDate.now();
    }

    /**
     * Creates a Timesheet object with all fields set.
     * Date is adjusted to Friday.
     *
     * @param user    The owner of the timesheet
     * @param endDate The date of the end of the week for this
     *                timesheet (Friday)
     * @param details The TimesheetRows associated with this Timesheet.
     */
    public Timesheet(
            final Employee user,
            final LocalDate endDate,
            final List<TimesheetRow> details) {
        employee = user;
        this.endDate = endDate.
                with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        this.timesheetRows = details;


        approvalStatus = ApprovalStatus.TENTATIVE;
        versionId = 1;
        createdDate = LocalDate.now();
    }

    /**
     * Calculate the week number of the timesheet.
     *
     * @return the calculated week number
     */
    public int getWeekNumber() {
        return endDate.get(FRIDAY_END.weekOfWeekBasedYear());
    }

    /**
     * Sets the end of week based on the week number.
     *
     * @param weekNo   the week number of the timesheet week
     * @param weekYear the year of the timesheet
     */
    public void setWeekNumber(final int weekNo, final int weekYear) {
        final LocalDate weekByNumber =
            LocalDate.of(weekYear, 1, 1).
                with(FRIDAY_END.weekOfWeekBasedYear(), weekNo);

        final TemporalAdjuster adjuster =
            TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY);
    }

    /**
     * Getter for the timesheetId.
     *
     * @return timesheetId
     */
    public int getTimesheetId() {
        return timesheetId;
    }

    /**
     * Setter for the timesheetId.
     *
     * @param timesheetId to set
     */
    public void setTimesheetId(int timesheetId) {
        this.timesheetId = timesheetId;
    }

    /**
     * Getter for the versionId.
     *
     * @return versionId
     */
    public int getVersionId() {
        return versionId;
    }

    /**
     * Setter for the versionId.
     *
     * @param versionId to set
     */
    public void setVersionId(int versionId) {
        this.versionId = versionId;
    }

    /**
     * Getter for the Timesheet employeeId.
     *
     * @return employeeId
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Setter for the Timesheet employeeId.
     *
     * @param employeeId to set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Getter for the Timesheet employee.
     *
     * @return employee
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Setter for the Timesheet employee.
     *
     * @param employee to set
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    /**
     * Getter for the endDate.
     *
     * @return endDate
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Setter for the endDate.
     *
     * @param endDate to set
     */
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    /**
     * Getter for the approvalStatus.
     *
     * @return approvalStatus
     */
    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }

    /**
     * Setter for the approvalStatus.
     *
     * @param approvalStatus to set
     */
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    /**
     * Getter for overtime.
     *
     * @return overtime
     */
    public float getOvertime() {
        return overtime;
    }

    /**
     * Setter for overtime.
     *
     * @param overtime to set in hours
     */
    public void setOvertime(float overtime) {
        this.overtime = overtime;
    }

    /**
     * Getter for flextime.
     *
     * @return flextime in hours
     */
    public float getFlextime() {
        return flextime;
    }

    /**
     * Setter for flextime.
     *
     * @param flextime in hours
     */
    public void setFlextime(float flextime) {
        this.flextime = flextime;
    }

    /**
     * Getter for totalHours.
     *
     * @return totalHours
     */
    public float getTotalHours() {
        return totalHours;
    }

    /**
     * Setter for totalHours.
     *
     * @param totalHours to set
     */
    public void setTotalHours(float totalHours) {
        this.totalHours = totalHours;
    }

    /**
     * Getter for timesheetRows.
     *
     * @return timesheetRows
     */
    public List<TimesheetRow> getTimesheetRows() {
        return timesheetRows;
    }

    /**
     * Setter for timesheetRows.
     *
     * @param timesheetRows to set
     */
    public void setTimesheetRows(List<TimesheetRow> timesheetRows) {
        this.timesheetRows = timesheetRows;
    }

    /**
     * Getter for createdDate.
     *
     * @return createdDate
     */
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Setter for createdDate.
     *
     * @param createdDate to set
     */
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Getter for modifiedDate.
     *
     * @return modifiedDate
     */
    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Setter for modifiedDate.
     *
     * @param modifiedDate to set
     */
    public void setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    /**
     * Deletes the specified row from the timesheet.
     *
     * @param rowToRemove the row to remove from the timesheet.
     */
    public void deleteRow(final TimesheetRow rowToRemove) {

        if (timesheetRows.size() > 1) {
            timesheetRows.remove(rowToRemove);
        } else {
            FacesContext context = FacesContext.getCurrentInstance();
            context.addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Timesheet must have at least one row",
                            null
                    )
            );
        }
    }

    /**
     * Getter for electronicSignature.
     *
     * @return electronicSignature
     */
    public String getElectronicSignature() {
        return electronicSignature;
    }

    /**
     * Setter for electronicSignature.
     *
     * @param electronicSignature to set
     */
    public void setElectronicSignature(String electronicSignature) {
        this.electronicSignature = electronicSignature;
    }

    /**
     * Add an empty row to the end of the Timesheet.
     */
    public void addRow() {
        TimesheetRow row = new TimesheetRow(this);
        //row.setTimesheetId(timesheetId);

        timesheetRows.add(row);
    }

    /**
     * Calculates the total hours worked in this Timesheet.
     *
     * @return total worked hours as a float
     */
    public float calculateTotalHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.calculateRowTotalHours();
        }
        return sum;
    }

    /**
     * Calculates the total hours worked on Monday in this Timesheet.
     *
     * @return total hours worked on Monday as a float
     */
    public float calculateMonHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.getMonHours();
        }
        return sum;
    }

    /**
     * Calculates the total hours worked on Tuesday in this Timesheet.
     *
     * @return total hours worked on Tuesday as a float
     */
    public float calculateTueHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.getTueHours();
        }
        return sum;
    }

    /**
     * Calculates the total hours worked on Wednesday in this Timesheet.
     *
     * @return total hours worked on Wednesday as a float
     */
    public float calculateWedHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.getWedHours();
        }
        return sum;
    }

    /**
     * Calculates the total hours worked on Thursday in this Timesheet.
     *
     * @return total hours worked on Thursday as a float
     */
    public float calculateThuHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.getThuHours();
        }
        return sum;
    }

    /**
     * Calculates the total hours worked on Friday in this Timesheet.
     *
     * @return total hours worked on Friday as a float
     */
    public float calculateFriHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.getFriHours();
        }
        return sum;
    }

    /**
     * Calculates the total hours worked on Saturday in this Timesheet.
     *
     * @return total hours worked on Saturday as a float
     */
    public float calculateSatHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.getSatHours();
        }
        return sum;
    }

    /**
     * Calculates the total hours worked on Sunday in this Timesheet.
     *
     * @return total hours worked on Sunday as a float
     */
    public float calculateSunHours() {
        float sum = 0;

        for (TimesheetRow row : timesheetRows) {
            sum += row.getSunHours();
        }
        return sum;
    }

    /**
     * Calculates the flex hours added for this Timesheet as a function
     * of the number of hours worked over 40 subtracted by OT hours logged.
     *
     * @param hours is total Timesheet hours in the currentTimesheet derived
     *              from the editableRows rather than Timesheet.totalHours which
     *              at this point of execution has not passed validation and
     *              been updated
     * @return calculated flexHours
     */
    public float calculateFlexHours(float hours) {
        //float total = calculateTotalHours();

        float flex = 0;
        if (hours >= MAX_REGULAR_HOURS) {
            flex = hours - MAX_REGULAR_HOURS - overtime;
        }

        if (flex >= 0) {
            return flex;
        } else {
            return 0;
        }
    }

    /**
     * Checks if this Timesheet object is equal to another object.
     * Two Timesheet objects are considered equal
     * if they have the same timesheetId, employeeId,
     * employee, createdDate, and modifiedDate.
     *
     * @param o the object to compare with this Timesheet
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
        Timesheet timesheet = (Timesheet) o;
        return timesheetId == timesheet.timesheetId;
    }

    /**
     * Generates a hash code for this Timesheet object.
     * The hash code is based on timesheetId, employeeId,
     * employee, createdDate, and modifiedDate.
     *
     * @return a hash code value for this Timesheet object
     */
    @Override
    public int hashCode() {
        return Objects.hash(timesheetId, employeeId,
                employee, createdDate, modifiedDate);
    }


    /**
     * Returns a string representation of this Timesheet object.
     * The string contains the values of timesheetId,
     * versionId, employeeId, employee,
     * endDate, createdDate, and modifiedDate.
     *
     * @return a string representation of this Timesheet object
     */
    @Override
    public String toString() {
        return "Timesheet{" + "timesheetId=" + timesheetId
                + ", versionId=" + versionId
                + ", employeeId=" + employeeId
                + ", employee=" + employee
                + ", endDate=" + endDate
                + ", createdDate=" + createdDate
                + ", modifiedDate=" + modifiedDate + '}';
    }
}
