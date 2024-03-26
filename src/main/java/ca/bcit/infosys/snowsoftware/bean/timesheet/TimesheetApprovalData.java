package ca.bcit.infosys.snowsoftware.bean.timesheet;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

@Named("TimesheetData")
@SessionScoped
public class TimesheetApprovalData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    @Inject
    private EmployeeData employeeData;

    private Employee currentEmployee = employeeData.getCurrentEmployee();

    public List<Timesheet> getTimesheetsToApprove() {
        List<Timesheet> timesheetsToApprove = new ArrayList<>();
        Set<Employee> employeesToApprove = currentEmployee.getEmployeesToApproveTimesheetsFor();

        for (Employee emp : employeesToApprove) {
            timesheetsToApprove = Arrays.stream(timesheetEntityManager.getAll(emp.getEmployeeId())).toList();
        }

        return timesheetsToApprove;
    }
}
