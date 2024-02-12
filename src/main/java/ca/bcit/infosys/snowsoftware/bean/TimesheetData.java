package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * The TimesheetData class represents the data related to timesheets.
 * It provides methods to manage timesheet data, such as adding, editing, and saving timesheets.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("TimesheetData")
@SessionScoped
public class TimesheetData implements Serializable {

    /**
     * The timesheetEntityManager variable is an instance of the TimesheetEntityManager class.
     * It is used to manage timesheet data, such as adding, editing, and saving timesheets.
     */
    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    /**
     * The timesheetList variable holds instances of the Timesheet class.
     */
    private List<Timesheet> timesheetList;

    /**
     * The currentTimesheet variable represents the currently selected timesheet.
     */
    private Timesheet currentTimesheet;

    @PostConstruct
    public void init() {}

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
     * Refreshes the list of timesheets.
     *
     * The refreshList method updates the timesheetList field by retrieving the latest
     * timesheets from the TimesheetEntityManager. It is called when the list of timesheets
     * needs to be refreshed, such as after adding or editing a timesheet.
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
     * This method sets the currently selected timesheet to the provided timesheet.
     *
     * @param currentTimesheet The new current timesheet
     */
    public void setCurrentTimesheet(Timesheet currentTimesheet) {
        this.currentTimesheet = currentTimesheet;
    }
}
