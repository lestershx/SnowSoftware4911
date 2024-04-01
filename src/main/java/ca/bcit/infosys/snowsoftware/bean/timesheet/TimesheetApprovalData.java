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
     * Initializes the list of timesheets to approve.
     */
    @PostConstruct
    public void init() {
        timesheetsToApprove = new ArrayList<>();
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
     * Renders the view of the details of timesheet selected.
     *
     * @param timesheet the selected timesheet
     * @return the timesheet view that shows details of that timesheet
     */
    public String viewTimesheet(Timesheet timesheet) {
        //currentTimesheet = timesheet;
        return "timesheet?faces-redirect=true";
    }

}
