package ca.bcit.infosys.snowsoftware.bean;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NavigationDataTest {

    /**
     * The navigationBar variable is an instance of the NavigationData class.
     */
    private NavigationData navigationBar;

    @BeforeEach
    void setUp() {
        navigationBar = new NavigationData();
    }

    @Test
    void init() {
    }

    @Test
    void testConstants() {
        assertEquals("login", NavigationData.LOGIN_OUTCOME);
        assertEquals("timesheetList", NavigationData.TIMESHEET_OUTCOME);
        assertEquals("employeeList", NavigationData.EMPLOYEE_OUTCOME);
        assertEquals("projectList", NavigationData.PROJECT_OUTCOME);
        assertEquals("approveTimesheetList", NavigationData.APPROVE_TIMESHEET_OUTCOME);
        assertEquals("weeklyReport", NavigationData.WEEKLY_REPORT_OUTCOME);
        assertEquals("monthlyReport", NavigationData.MONTHLY_REPORT_OUTCOME);
        assertEquals("statusReport", NavigationData.STATUS_REPORT_OUTCOME);
        assertEquals("settings", NavigationData.SETTINGS_OUTCOME);
        assertEquals("accessDenied", NavigationData.ACCESS_DENIED_OUTCOME);
    }
}
