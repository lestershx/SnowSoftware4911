package ca.bcit.infosys.snowsoftware.bean.timesheet;

import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.Arrays;

/**
 * The TimesheetApprovalData class handles data CRUD operations
 * and provides methods for approving Employees' timesheets.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Named("TimesheetApprovalData")
@SessionScoped
public class TimesheetApprovalData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The timesheetEntityManager variable is an instance of the
     * TimesheetEntityManager class. It is used to get timesheet
     * data and edit timesheet approval status.
     */
    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    /**
     * EmployeeData used to get the Employees assigned
     * to the current employee who is logged into the system.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * The list of timesheets for the approver to review.
     */
    private List<Timesheet> timesheetsToApprove;


    /**
     * The timesheet to approve or reject.
     */
    private Timesheet approveOrRejectTimesheet;

    private List<Employee> subordinates;

    private boolean showPicklist;

    /**
     * Initializes the list of timesheets to approve.
     */
    @PostConstruct
    public void init() {
        timesheetsToApprove = new ArrayList<>();
        subordinates = employeeData.getCurrentEmployee().getSubordinates();
    }

    public boolean isShowPicklist() {
        return showPicklist;
    }

    public void setShowPicklist(boolean showPicklist) {
        this.showPicklist = showPicklist;
    }

    public void renderPicklist() {
        showPicklist = true;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    /**
     * Gets the timesheets of Employees' assigned to
     * the approver for review.
     *
     * @return a list of timesheets that need approval
     */
    public List<Timesheet> getTimesheetsToApprove() {
        timesheetsToApprove.clear();
        Set<Employee> employeesToApprove = employeeData.
            getEmployeesAssignedToApprover();

        for (Employee emp : employeesToApprove) {
            for (Timesheet ts : Arrays.stream(timesheetEntityManager.
                filterTentativeTimesheets(emp.getEmployeeId())).toList()) {
                timesheetsToApprove.add(ts);
            }
        }

        return timesheetsToApprove;
    }

    /**
     * Sets the list of timesheets to approve.
     *
     * @param timesheetsToApprove the timesheets to be set to approve
     */
    public void setTimesheetsToApprove(List<Timesheet> timesheetsToApprove) {
        this.timesheetsToApprove = timesheetsToApprove;
    }

    /**
     * Get the timesheet that will be approved or rejected.
     *
     * @return approveOrRejectTimesheet timesheet
     */
    public Timesheet getApproveOrRejectTimesheet() {
        return approveOrRejectTimesheet;
    }

    /**
     * Set the timesheet that will be approved or rejected.
     *
     * @param approveOrRejectTimesheet as the timesheet
     *                                 to be approved or rejected
     */
    public void setApproveOrRejectTimesheet(
        Timesheet approveOrRejectTimesheet) {
        this.approveOrRejectTimesheet = approveOrRejectTimesheet;
    }

    /**
     * Approves a Timesheet in the database.
     * @return a string for navigation
     */
    public String approveTimesheet() {
        if (approveOrRejectTimesheet != null) {
            /*
                TODO: write function that will change
                 this timesheet status to APPROVED
                then refresh the list of timesheets to be approved
             */

            return "success";
        } else {
            return null;
        }
    }

    /**
     * Rejects a Timesheet in the database.
     * @return a string for navigation
     */
    public String rejectTimesheet() {
        if (approveOrRejectTimesheet != null) {
            /*
                TODO: write function that will change
                 this timesheet status to DENIED
                then refresh the list of timesheets to be approved
             */

            return "success";
        } else {
            return null;
        }
    }
}
