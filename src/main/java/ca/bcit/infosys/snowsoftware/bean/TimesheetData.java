package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.model.timesheet.EditableTimesheetRow;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 * The TimesheetData class represents the data related to Timesheets.
 * It provides methods to manage timesheet data, such as adding, editing,
 * and saving Timesheets.
 *
 * @author Amedeo Romano
 * @author Stanley Chow
 * @version 2.0
 */
@Named("TimesheetData")
@SessionScoped
public class TimesheetData implements Serializable {

    /**
     * The timesheetEntityManager variable is an instance of the
     * TimesheetEntityManager class. It is used to manage timesheet data,
     * such as adding, editing, deleting, and saving Timesheets.
     */
    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    /**
     * The timesheetRowEntityManager variable is an instance of the
     * TimesheetRowEntityManager class. It is used to manage timesheetRow data,
     * such as adding, editing, deleting, and saving TimesheetRows.
     */
    @Inject
    private TimesheetRowEntityManager timesheetRowEntityManager;

    /**
     * The timesheetList variable holds instances of the Timesheet class.
     */
    private List<Timesheet> timesheetList;

    /**
     * The currentTimesheet variable represents the currently selected
     * Timesheet.
     */
    private Timesheet currentTimesheet;

    /**
     * TimesheetRows belonging to the currentTimesheet that are in the process
     * of being edited by the employee.
     */
    private List<EditableTimesheetRow> editableTimesheetRows;

    /**
     * Adds a timesheet to the timesheet data.
     *
     * @param timesheet The timesheet to be added.
     * @return A string indicating the result of the operation.
     */
    public String addTimesheet(Timesheet timesheet) {
        return null;
    }

    /**
     * Edits the given timesheet.
     *
     * @param timesheet The timesheet to be edited.
     * @return A string indicating the result of the operation.
     */
    public String editTimesheet(Timesheet timesheet) {
        return null;
    }

    /**
     * Saves the given timesheet.
     *
     * @param timesheet The timesheet to be saved.
     * @return A string indicating the result of the save operation.
     */
    public String save(Timesheet timesheet) {
        return null;
    }

    /**
     * Submits the current timesheet.
     *
     * @return A string indicating the result of the submission.
     */
    public String submit() {
        return null;
    }

    /**
     * Refreshes the list of Timesheets.
     *
     * The refreshList method updates the timesheetList field by retrieving
     * the latest Timesheets from the TimesheetEntityManager. It is called when
     * the list of Timesheets needs to be refreshed, such as after adding or
     * editing a timesheet.
     */
    public void refreshList() {

    }

    /**
     * Retrieves the list of timesheets.
     *
     * @return The list of timesheets
     */
    public List<Timesheet> getTimesheetList() {
        return timesheetList;
    }

    /**
     * Sets the list of timesheets.
     *
     * @param timesheetList The new list of timesheets
     */
    public void setTimesheetList(List<Timesheet> timesheetList) {
        this.timesheetList = timesheetList;
    }

    /**
     * Retrieves the currently selected timesheet.
     *
     * @return The currently selected timesheet.
     */
    public Timesheet getCurrentTimesheet() {
        return currentTimesheet;
    }

    /**
     * Set the current timesheet.
     *
     * This method sets the currently selected timesheet to the provided
     * Timesheet.
     *
     * @param currentTimesheet The new current timesheet
     */
    public void setCurrentTimesheet(Timesheet currentTimesheet) {
        this.currentTimesheet = currentTimesheet;
    }

    /**
     * Get the editableTimesheetRows belonging to the current Timesheet.
     *
     * @return editableTimesheetRows
     */
    public List<EditableTimesheetRow> getEditableTimesheetRows() {
        return editableTimesheetRows;
    }

    /**
     * Set the editableTimesheetRows belonging to the current Timesheet.
     *
     * @param editableTimesheetRows to set
     */
    public void setEditableTimesheetRows(
        List<EditableTimesheetRow> editableTimesheetRows) {
        this.editableTimesheetRows = editableTimesheetRows;
    }
}
