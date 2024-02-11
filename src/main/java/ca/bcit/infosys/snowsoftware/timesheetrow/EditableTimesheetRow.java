package ca.bcit.infosys.snowsoftware.timesheetrow;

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
     * @param row to edit
     */
    public EditableTimesheetRow(TimesheetRow row) {
        timesheetRow = row;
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
     * @param row to be set
     */
    public void setTimesheetRow(TimesheetRow row) {
        this.timesheetRow = row;
    }
}
