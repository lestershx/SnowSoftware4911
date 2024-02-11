package ca.bcit.infosys.snowsoftware.model.timesheet;

/**
 * Wrapper class for a Timesheet row in the process of being edited.
 *
 * @author Stanley Chow
 * @version 1.0
 *
 */
public class EditableTimesheetRow {

    /**
     * The row to edit.
     */
    private TimesheetRow timesheetRow;

    /**
     * Constructor for EditableTimesheetRow.
     * @param timesheetRow to edit
     */
    public EditableTimesheetRow(TimesheetRow timesheetRow) {
        this.timesheetRow = timesheetRow;
    }

    /**
     * Getter for the timesheetRow.
     * @return timesheetRow
     */
    public TimesheetRow getTimesheetRow() {
        return timesheetRow;
    }

    /**
     * Setter for timesheetRow.
     * @param timesheetRow to be set
     */
    public void setTimesheetRow(TimesheetRow timesheetRow) {
        this.timesheetRow = timesheetRow;
    }
}
