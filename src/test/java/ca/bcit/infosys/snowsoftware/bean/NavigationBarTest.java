package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import ca.bcit.infosys.snowsoftware.bean.NavigationBar;

class NavigationBarTest {

    private NavigationBar navigationBar;

    @BeforeEach
    void setUp() {
        navigationBar = new NavigationBar();
        navigationBar.setLoggedIn(true);
    }

    @Test
    void init() {
        navigationBar.init();
        assertTrue(navigationBar.isLoggedIn());
        assertNotNull(navigationBar.getRoles());
    }

    @Test
    void testConstants() {
        assertEquals("login", NavigationBar.LOGIN_OUTCOME);
        assertEquals("timesheet", NavigationBar.TIMESHEET_OUTCOME);
        assertEquals("employeeList", NavigationBar.EMPLOYEE_OUTCOME);
        assertEquals("project", NavigationBar.PROJECT_OUTCOME);
        assertEquals("workPackage", NavigationBar.WORK_PACKAGE_OUTCOME);
        assertEquals("approveTimesheet", NavigationBar.APPROVE_TIMESHEET_OUTCOME);
        assertEquals("weeklyReport", NavigationBar.WEEKLY_REPORT_OUTCOME);
        assertEquals("monthlyReport", NavigationBar.MONTHLY_REPORT_OUTCOME);
        assertEquals("statusReport", NavigationBar.STATUS_REPORT_OUTCOME);
        assertEquals("settings", NavigationBar.SETTINGS_OUTCOME);
        assertEquals("logout", NavigationBar.LOGOUT_OUTCOME);
        assertEquals("failure", NavigationBar.FAILURE_OUTCOME);
        assertEquals("accessDenied", NavigationBar.ACCESS_DENIED_OUTCOME);
    }

    @Test
    void testRoleEnum() {
        assertEquals("SYS_ADMIN", NavigationBar.Role.SYS_ADMIN.name());
        assertEquals("EMP_MANAGER", NavigationBar.Role.EMP_MANAGER.name());
        assertEquals("EMPLOYEE", NavigationBar.Role.EMPLOYEE.name());
        assertEquals("PROJECT_MANAGER", NavigationBar.Role.PROJECT_MANAGER.name());
        assertEquals("HR_MANAGER", NavigationBar.Role.HR_MANAGER.name());
        assertEquals("TIMESHEET_APPROVER", NavigationBar.Role.TIMESHEET_APPROVER.name());
        assertEquals("RESPONSIBLE_ENGINEER", NavigationBar.Role.RESPONSIBLE_ENGINEER.name());
    }

    @Test
    void testTimesheetListAction() {
        assertEquals(NavigationBar.TIMESHEET_OUTCOME, navigationBar.timesheetListAction());
    }

    @Test
    void testEmployeeListAction() {
        navigationBar.getRoles().add(NavigationBar.Role.EMP_MANAGER);
        assertEquals(NavigationBar.EMPLOYEE_OUTCOME, navigationBar.employeeListAction());
    }
}
