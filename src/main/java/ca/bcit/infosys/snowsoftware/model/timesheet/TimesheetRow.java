package ca.bcit.infosys.snowsoftware.model.timesheet;

import jakarta.enterprise.context.Dependent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.Objects;


/**
 * A class representing a single row of a Timesheet.
 *
 * @author Stanley Chow
 * @version 1.0
 *
 */
@Dependent
@Entity
@Table(name = "TimesheetRow")
public class TimesheetRow implements Serializable {

    /**
     * Timesheet that the row belongs to.
     */
    @ManyToOne
    @JoinColumn(name = "timesheetId")
    private Timesheet timesheet;

    /**
     * The Id of the Timesheet that owns this TimesheetRow.
     */
    @Column(name = "timesheetId", insertable = false, updatable = false)
    private int timesheetId;

    /**
     * The Id of the TimesheetRow.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timesheetRowId")
    private int timesheetRowId;


    /** The projectId. */
    @Column(name = "projectId")
    private String projectId;

    /** The WorkPackageId. Must be a unique for a given projectId. */
    @Column(name = "workPackageId")
    private String workPackageId;

    /**
     * Hours worked on Monday.
     */
    @Column(name = "monHours")
    private float monHours;

    /**
     * Hours worked on Tuesday.
     */
    @Column(name = "tueHours")
    private float tueHours;

    /**
     * Hours worked on Wednesday.
     */
    @Column(name = "wedHours")
    private float wedHours;

    /**
     * Hours worked on Thursday.
     */
    @Column(name = "thuHours")
    private float thuHours;

    /**
     * Hours worked on Friday.
     */
    @Column(name = "friHours")
    private float friHours;

    /**
     * Hours worked on Saturday.
     */
    @Column(name = "satHours")
    private float satHours;

    /**
     * Hours worked on Sunday.
     */
    @Column(name = "sunHours")
    private float sunHours;

    /** Any notes added to the TimesheetRow. */
    @Column(name = "notes")
    private String notes;

    /**
     * No argument constructor for TimesheetRow.
     */
    public TimesheetRow() {

    }

    /**
     * Constructor for a TimesheetRow.
     * @param timesheet that this belongs to
     */
    public TimesheetRow(Timesheet timesheet) {
        this.timesheet = timesheet;

        timesheetId = timesheet.getTimesheetId();
    }

    /**
     * Getter for the Timesheet that this row belongs to.
     * @return timesheet
     */
    public Timesheet getTimesheet() {
        return timesheet;
    }

    /**
     * Setter for the Timesheet that this row belongs to.
     * @param timesheet to set
     */
    public void setTimesheet(Timesheet timesheet) {
        this.timesheet = timesheet;
    }

    /**
     * Getter for timesheetRowId.
     * @return timesheetRowId
     */
    public int getTimesheetRowId() {
        return timesheetRowId;
    }

    /**
     * Setter for timesheetRowId.
     * @param timesheetRowId to set
     */
    public void setTimesheetRowId(int timesheetRowId) {
        this.timesheetRowId = timesheetRowId;
    }

    /**
     * Getter for projectId.
     * @return projectId
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Setter for projectId.
     * @param projectId to set
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Getter for workPackageId.
     * @return workPackageId
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Setter for workPackageId.
     * @param workPackageId to set
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Getter for monHours.
     * @return monHours
     */
    public float getMonHours() {
        return monHours;
    }

    /**
     * Setter for monHours.
     * @param monHours to set
     */
    public void setMonHours(float monHours) {
        this.monHours = monHours;
    }

    /**
     * Getter for tueHours.
     * @return tueHours
     */
    public float getTueHours() {
        return tueHours;
    }

    /**
     * Setter for tueHours.
     * @param tueHours to set
     */
    public void setTueHours(float tueHours) {
        this.tueHours = tueHours;
    }

    /**
     * Getter for wedHours.
     * @return wedHours
     */
    public float getWedHours() {
        return wedHours;
    }

    /**
     * Setter for wedHours.
     * @param wedHours to set
     */
    public void setWedHours(float wedHours) {
        this.wedHours = wedHours;
    }

    /**
     * Getter for thuHours.
     * @return thuHours
     */
    public float getThuHours() {
        return thuHours;
    }

    /**
     * Setter for thuHours.
     * @param thuHours to set
     */
    public void setThuHours(float thuHours) {
        this.thuHours = thuHours;
    }

    /**
     * Getter for friHours.
     * @return friHours
     */
    public float getFriHours() {
        return friHours;
    }

    /**
     * Setter for friHours.
     * @param friHours to set
     */
    public void setFriHours(float friHours) {
        this.friHours = friHours;
    }

    /**
     * Getter for satHours.
     * @return satHours
     */
    public float getSatHours() {
        return satHours;
    }

    /**
     * Setter for satHours.
     * @param satHours to set
     */
    public void setSatHours(float satHours) {
        this.satHours = satHours;
    }

    /**
     * Getter for sunHours.
     * @return to set
     */
    public float getSunHours() {
        return sunHours;
    }

    /**
     * Setter for sunHours.
     * @param sunHours to set
     */
    public void setSunHours(float sunHours) {
        this.sunHours = sunHours;
    }

    /**
     * Getter for notes.
     * @return notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Setter for notes.
     * @param notes to set
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Getter for timesheetId.
     * @return timesheetId
     */
    public int getTimesheetId() {
        return timesheetId;
    }

    /**
     * Setter for timesheetId.
     * @param timesheetId to set
     */
    public void setTimesheetId(int timesheetId) {
        this.timesheetId = timesheetId;
    }

    /**
     * Calculates the total number of hours in this row.
     * @return total hours worked as a float
     */
    public float calculateRowTotalHours() {
        return (monHours + tueHours + wedHours + thuHours + friHours + satHours
            + sunHours);
    }


    /**
     * Override equality comparison.
     * @param obj to compare
     * @return true if timesheetRowId are equal
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TimesheetRow other = (TimesheetRow) obj;
        return Objects.equals(this.timesheetRowId, other.getTimesheetRowId());
    }

    /**
     * Generates a hash code for this TimesheetRow object.
     * The hash code is based on timesheetId, timesheetRowId,
     * projectId, and workPackageId.
     *
     * @return a hash code value for this TimesheetRow object
     */
    @Override
    public int hashCode() {
        return Objects.hash(timesheetId, timesheetRowId,
                projectId, workPackageId);
    }

    @Override
    public String toString() {
        return "TimesheetRow{"
                + "timesheet=" + timesheet
                + ", timesheetId=" + timesheetId
                + ", timesheetRowId=" + timesheetRowId
                + ", projectId='" + projectId + '\''
                + ", workPackageId='" + workPackageId + '\'' + '}';
    }
}
