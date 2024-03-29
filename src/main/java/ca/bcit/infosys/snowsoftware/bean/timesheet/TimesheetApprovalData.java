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

@Named("TimesheetApprovalData")
@SessionScoped
public class TimesheetApprovalData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    @Inject
    private EmployeeData employeeData;

    private List<Timesheet> timesheetsToApprove;

    @PostConstruct
    public void init() {
        timesheetsToApprove = new ArrayList<>();
    }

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

    public void setTimesheetsToApprove(List<Timesheet> timesheetsToApprove) {
        this.timesheetsToApprove = timesheetsToApprove;
    }

    public String viewTimesheet(Timesheet timesheet) {
//        currentTimesheet = timesheet;
        return "timesheet?faces-redirect=true";
    }

}
