package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Handles the navigation process.
 *
 * @author Greg Song
 * @version 1.0
 */
@Named("nav")
@SessionScoped
public class NavigationBar implements Serializable {
    /**
     * The serial version UID.
     */
    private static final long serialVersionUID = 1L;
    public static final String LOGIN_OUTCOME = "login";
    public static final String TIMESHEET_OUTCOME = "timesheet";
    public static final String EMPLOYEE_OUTCOME = "employeeList";
    public static final String PROJECT_OUTCOME = "project";
    public static final String WORK_PACKAGE_OUTCOME = "workPackage";
    public static final String APPROVE_TIMESHEET_OUTCOME = "approveTimesheet";
    public static final String WEEKLY_REPORT_OUTCOME = "weeklyReport";
    public static final String MONTHLY_REPORT_OUTCOME = "monthlyReport";
    public static final String STATUS_REPORT_OUTCOME = "statusReport";
    public static final String SETTINGS_OUTCOME = "settings";
    public static final String LOGOUT_OUTCOME = "logout";
    public static final String FAILURE_OUTCOME = "failure";
    public static final String ACCESS_DENIED_OUTCOME = "accessDenied";

    // TODO: should this be in a separate class? like a user class with role?
    private boolean loggedIn;
    public boolean isLoggedIn() {
        return loggedIn;
    }
    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    private Set<Role> roles;
    public Set<Role> getRoles() {
        return roles;
    }
    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public enum Role {
        SYS_ADMIN, EMP_MANAGER, EMPLOYEE, PROJECT_MANAGER, HR_MANAGER, TIMESHEET_APPROVER, RESPONSIBLE_ENGINEER
    }

//    public class User {
//        private boolean loggedIn;
//        private String role;
//        public boolean isLoggedIn;
//    }

    // TODO: refactor above

    /**
     * Initializes the role to employee.
     */
    @PostConstruct
    public void init() {
        // FIXME
        roles = new HashSet<Role>();
        roles.add(Role.EMPLOYEE);
        loggedIn = true;
    }

    /**
     * Constructs a new NavigationBar object.
     */
    public NavigationBar() {
    }

    /**
     * Navigates to the timesheet page.
     *
     * @return String outcome
     */
    public String timesheetListAction() {
        if (isLoggedIn()) {
            return TIMESHEET_OUTCOME;
        }
        return LOGIN_OUTCOME;
    }

    /**
     * Navigates to the employees list page.
     *
     * @return String outcome
     */
    public String employeeListAction() {
        // NOTE: if single view with rendered attribute
        if (roles.contains(Role.SYS_ADMIN) || roles.contains(Role.HR_MANAGER) || roles.contains(Role.EMP_MANAGER) || roles.contains(Role.PROJECT_MANAGER)) {
            return EMPLOYEE_OUTCOME;
        }
        return ACCESS_DENIED_OUTCOME;
    }

    /**
     * Navigate to the projects page.
     *
     * @return String outcome
     */
    public String projectListAction() {
        if (roles.contains(Role.PROJECT_MANAGER) || roles.contains(Role.SYS_ADMIN) || roles.contains(Role.HR_MANAGER) || roles.contains(Role.EMP_MANAGER)) {
            return PROJECT_OUTCOME;
        }
        return ACCESS_DENIED_OUTCOME;
    }

    /**
     * Navigate to the work package list page.
     *
     * @return String outcome
     */
    public String workPackageListAction() {
        if (roles.contains(Role.PROJECT_MANAGER) || roles.contains(Role.SYS_ADMIN) || roles.contains(Role.HR_MANAGER) || roles.contains(Role.EMP_MANAGER)){
            return WORK_PACKAGE_OUTCOME;
        }
        return ACCESS_DENIED_OUTCOME;
    }

    /**
     * Navigates to the timesheet approval page.
     *
     * @return String outcome
     */
    public String approveTimesheetListAction() {
        // NOTE: check timesheet approver and admin?
        if (roles.contains(Role.TIMESHEET_APPROVER) || roles.contains(Role.SYS_ADMIN)){
            return APPROVE_TIMESHEET_OUTCOME;
        }
        return ACCESS_DENIED_OUTCOME;
    }

    /**
     * Navigates to the weekly reports page.
     *
     * @return String outcome
     */
    public String weeklyReportAction() {
        if (roles.contains(Role.PROJECT_MANAGER)) {
            return WEEKLY_REPORT_OUTCOME;
        }
        return ACCESS_DENIED_OUTCOME;
    }

    /**
     * Navigates to the monthly reports page.
     *
     * @return String outcome
     */
    public String monthlyReportAction() {
        if (roles.contains(Role.PROJECT_MANAGER)) {
            return MONTHLY_REPORT_OUTCOME;
        }
        return ACCESS_DENIED_OUTCOME;
    }

    /**
     * Navigates to the WP Status Reports page.
     *
     * @return String outcome
     */
    public String statusReportAction() {
        if (roles.contains(Role.RESPONSIBLE_ENGINEER)) {
            return STATUS_REPORT_OUTCOME;
        }
        return ACCESS_DENIED_OUTCOME;
    }

    /**
     * Navigates to the user settings page. Accessible to all users.
     *
     * @return String outcome
     */
    public String settingsAction() {
        if (isLoggedIn()) {
            return SETTINGS_OUTCOME;
        }
        return "";
    }

    /**
     * Logs out the user.
     *
     * @return String outcome
     */
    public String logoutAction() {
        if (isLoggedIn()) {
            setLoggedIn(false);
            return LOGOUT_OUTCOME;
        }
        return "";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NavigationBar that = (NavigationBar) o;
        return isLoggedIn() == that.isLoggedIn() && Objects.equals(roles, that.roles);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isLoggedIn(), roles);
    }

    @Override
    public String toString() {
        return "NavigationBar{" +
                "isLoggedIn=" + isLoggedIn() +
                ", roles=" + roles +
                '}';
    }
}
