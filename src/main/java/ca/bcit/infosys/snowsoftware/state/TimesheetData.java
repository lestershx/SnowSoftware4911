package ca.bcit.infosys.snowsoftware.models;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("TimesheetData")
@SessionScoped
public class TimesheetData implements Serializable {

    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    private List<Timesheet> timesheetList;

    private Timesheet currentTimesheet;

    public String addTimesheet(Timesheet timesheet) {

    }

    public String editTimesheet(Timesheet timesheet) {

    }

    public String save(Timesheet timesheet) {

    }

    public String submit() {

    }

    public void refreshList() {

    }

    public List<Timesheet> getTimesheetList() {
        return timesheetList;
    }

    public void setTimesheetList(List<Timesheet> timesheetList) {
        this.timesheetList = timesheetList;
    }

    public Timesheet getCurrentTimesheet() {
        return currentTimesheet;
    }

    public void setCurrentTimesheet(Timesheet currentTimesheet) {
        this.currentTimesheet = currentTimesheet;
    }
}
