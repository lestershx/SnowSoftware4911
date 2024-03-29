package ca.bcit.infosys.snowsoftware.bean.timesheet;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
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
import java.util.*;
import java.util.stream.Collectors;

@Named("TimesheetApprovalData")
@SessionScoped
public class TimesheetApprovalData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    @Inject
    private EmployeeData employeeData;

    private Employee currentEmployee;

    private List<Timesheet> timesheetsToApprove;

    @PostConstruct
    public void init() {
        timesheetsToApprove = new ArrayList<>();
        currentEmployee = employeeData.getCurrentEmployee();
    }

    public List<Timesheet> getTimesheetsToApprove() {
        timesheetsToApprove.clear();
        Set<Employee> employeesToApprove = currentEmployee.getEmployeesToApproveTimesheetsFor();

        for (Employee emp : employeesToApprove) {
            timesheetsToApprove = Arrays.stream(timesheetEntityManager.getAll(emp.getEmployeeId())).toList();
        }

        return timesheetsToApprove;
    }

    public void setTimesheetsToApprove(List<Timesheet> timesheetsToApprove) {
        this.timesheetsToApprove = timesheetsToApprove;
    }
}
