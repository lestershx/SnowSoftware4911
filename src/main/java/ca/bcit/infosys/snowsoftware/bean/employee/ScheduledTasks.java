package ca.bcit.infosys.snowsoftware.bean.employee;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Stateless;
import jakarta.ejb.Schedule;
import jakarta.inject.Inject;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;

/**
 * The ScheduledTasks class handles scheduled methods for the Employee model.
 *
 * @author Brandon Chan
 * @version 1.0
 */
@Stateless
public class ScheduledTasks {

    /**
     * The number of hours in a day.
     */
    public static final float HOURSINDAY = 24F;

    /**
     * The number of vacation hours accrued in a month.
     */
    public static final float VACATIONHOURSACCRUED = 28F;

    /**
     * The employeeEntityManager variable is an instance of the
     * EmployeeEntityManager class.
     * It handles CRUD functionality for the Employee entity.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * This method updates each employee's accrued vacation time at 12:00:00 AM
     * on the first of each month. Note this method uses the @Schedule
     * annotation, and therefore does not need to be called anywhere.
     */
    @Schedule(dayOfMonth = "1")
    public void accrueVacationTime() {
        // employees get 2 weeks per year -> 28 hours per month.
        float daysToAdd = VACATIONHOURSACCRUED / HOURSINDAY;

        List<Employee> employees = employeeEntityManager.getAllActiveEmployees();

        for (Employee emp : employees) {
            float existingDays = emp.getVacationDays();
            emp.setVacationDays(existingDays + daysToAdd);
            employeeEntityManager.merge(emp);
        }
    }
}
