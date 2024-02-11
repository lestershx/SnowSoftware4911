package ca.bcit.infosys.snowsoftware.model.timesheet;


//import ca.bcit.infosys.snowsoftware.timesheet.Timesheet;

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
    @JoinColumn(name = "timesheetId", updatable = false, insertable = false)
    private Timesheet timesheet;


    /**
     * The Id of the TimesheetRow.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timesheetRowId")
    private int timesheetRowId;

    /** The projectId. */
    @Column(name = "projectId")
    private int projectId;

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

    

}
