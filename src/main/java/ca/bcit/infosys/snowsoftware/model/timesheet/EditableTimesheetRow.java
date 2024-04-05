package ca.bcit.infosys.snowsoftware.model.timesheet;

import java.util.Objects;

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

    /**
     * Compares other object to the current EditableTimesheetRow object.
     * @param o other object
     * @return true if the objects are the same, vice versa
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EditableTimesheetRow that = (EditableTimesheetRow) o;
        return Objects.equals(timesheetRow, that.timesheetRow);
    }

    /**
     * Returns the hash code for this EditableTimesheetRow object.
     * @return hash code for this EditableTimesheetRow object
     */
    @Override
    public int hashCode() {
        return Objects.hash(timesheetRow);
    }

    /**
     * Outputs EditableTimesheetRow info as a string.
     * @return EditableTimesheetRow string
     */
    @Override
    public String toString() {
        return "EditableTimesheetRow{"
                + "timesheetRow=" + timesheetRow + '}';
    }
}
