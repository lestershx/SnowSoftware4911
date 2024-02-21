package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;


/**
 * Handles the navigation process.
 *
 * @author Greg Song
 * @version 1.0
 */
@Named("NavigationBar")
@SessionScoped
public class NavigationBar implements Serializable {
    /**
     * Represents the outcome for the login page.
     */
    public static final String LOGIN_OUTCOME = "login";

    /**
     * Represents the outcome for the timesheet page.
     */
    public static final String TIMESHEET_OUTCOME = "timesheet";

    /**
     * Represents the outcome for the employee list page.
     */
    public static final String EMPLOYEE_OUTCOME = "employeeList";

    /**
     * Represents the outcome for the project list page.
     */
    public static final String PROJECT_OUTCOME = "projectList";

    /**
     * Represents the outcome for the work package list page.
     */
    public static final String WORK_PACKAGE_OUTCOME = "workPackageList";

    /**
     * Represents the outcome for the approve timesheet list page.
     */
    public static final String APPROVE_TIMESHEET_OUTCOME =
            "approveTimesheetList";

    /**
     * Represents the outcome for the weekly report page.
     */
    public static final String WEEKLY_REPORT_OUTCOME = "weeklyReport";

    /**
     * Represents the outcome for the monthly report page.
     */
    public static final String MONTHLY_REPORT_OUTCOME = "monthlyReport";

    /**
     * Represents the outcome for the status report page.
     */
    public static final String STATUS_REPORT_OUTCOME = "statusReport";

    /**
     * Represents the outcome for the settings page.
     */
    public static final String SETTINGS_OUTCOME = "settings";

    /**
     * Represents the outcome for the logout page.
     */
    public static final String LOGOUT_OUTCOME = "logout";

    /**
     * Represents the outcome for the error page.
     */
    public static final String ERROR_OUTCOME = "failure";

    /**
     * Represents the outcome for the access denied page.
     */
    public static final String ACCESS_DENIED_OUTCOME = "accessDenied";

    /**
     * The serial version UID.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents the visibility of the list tab.
     */
    private boolean isListVisible;

    /**
     * Represents the visibility of the employee list tab.
     */
    private boolean isEmployeeListVisible;

    /**
     * Represents the visibility of the project list tab.
     */
    private boolean isProjectListVisible;

    /**
     * Represents the visibility of the work package list tab.
     * FIXME: This is in some of the wireframes, but unused.
     */
    private boolean isWorkPackageListVisible;

    /**
     * Represents the visibility of the approve timesheet list tab.
     */
    private boolean isApproveTimesheetListVisible;

    /**
     * Represents the visibility of the report tab.
     */
    private boolean isReportVisible;

    /**
     * Represents the visibility of the weekly report tab.
     */
    private boolean isWeeklyReportVisible;

    /**
     * Represents the visibility of the monthly report tab.
     */
    private boolean isMonthlyReportVisible;

    /**
     * Represents the visibility of the status report tab.
     */
    private boolean isStatusReportVisible;

    /**
     * Represents the status of the user, logged in or not.
     */
    @Inject
    private Login login;

    @Inject
    private EmployeeData employeeData;

    /**
     * Constructs a new NavigationBar object.
     */
    public NavigationBar() {
    }

    /**
     * Initializes the role to employee.
     */
    @PostConstruct
    public void init() {
        this.isListVisible = false;
        this.isEmployeeListVisible = false;
        this.isProjectListVisible = false;
        this.isWorkPackageListVisible = false;
        this.isApproveTimesheetListVisible = false;
        this.isReportVisible = false;
        this.isWeeklyReportVisible = false;
        this.isMonthlyReportVisible = false;
        this.isStatusReportVisible = false;

        System.out.println("Current employee: " + employeeData.getCurrentEmployee());
        System.out.println("Current employee is system admin: " + employeeData.getCurrentEmployee().isSystemAdmin());

        if (employeeData.getCurrentEmployee() != null) {
            if (employeeData.getCurrentEmployee().isSystemAdmin()) {
                toggleAdminView();
            }
            if (employeeData.getCurrentEmployee().isHumanResource()) {
                toggleHumanResourceView();
            }
        }
        System.out.println(this);
        // TODO: remove below after testing
//        toggleEmployeeManagerView();
//        toggleProjectManagerView();
//        toggleAdminView();
//        toggleHumanResourceView();
//        toggleResponsibleEngineerView();
//        toggleTimesheetApproverView();

        toggleAll();
    }

    private void toggleAll() {
        this.isListVisible = true;
        this.isEmployeeListVisible = true;
        this.isProjectListVisible = true;
        this.isWorkPackageListVisible = true;
        this.isApproveTimesheetListVisible = true;
        this.isReportVisible = true;
        this.isWeeklyReportVisible = true;
        this.isMonthlyReportVisible = true;
        this.isStatusReportVisible = true;
    }

    /**
     * Toggles the Navigation Bar settings for the employee manager.
     */
    private void toggleEmployeeManagerView() {
        this.isListVisible = true;
        this.isEmployeeListVisible = true;
        this.isProjectListVisible = true;
    }

    /**
     * Toggles the Navigation Bar settings for the project manager.
     */
    private void toggleProjectManagerView() {
        this.isReportVisible = true;
        this.isWeeklyReportVisible = true;
        this.isMonthlyReportVisible = true;
        this.isListVisible = true;
        this.isProjectListVisible = true;
        this.isEmployeeListVisible = true;
    }

    /**
     * Toggles the Navigation Bar settings for the admin.
     */
    private void toggleAdminView() {
        this.isListVisible = true;
        this.isApproveTimesheetListVisible = true;
        this.isEmployeeListVisible = true;
        this.isProjectListVisible = true;
    }

    /**
     * Toggles the Navigation Bar settings for the human resource.
     */
    private void toggleHumanResourceView() {
        this.isListVisible = true;
        this.isProjectListVisible = true;
    }

    /**
     * Toggles the Navigation Bar settings for the responsible engineer.
     */
    private void toggleResponsibleEngineerView() {
        this.isReportVisible = true;
        this.isStatusReportVisible = true;
        this.isListVisible = true;
        this.isProjectListVisible = true;
    }

    /**
     * Toggles the Navigation Bar settings for the timesheet approver.
     */
    private void toggleTimesheetApproverView() {
        this.isListVisible = true;
        this.isApproveTimesheetListVisible = true;
        this.isProjectListVisible = true;
    }

    /**
     * Returns the visibility of the list tab.
     * @return boolean
     */
    public boolean isListVisible() {
        return isListVisible;
    }

    /**
     * Returns the visibility of the report tab.
     * @return boolean
     */
    public boolean isReportVisible() {
        return isReportVisible;
    }

    /**
     * Returns the visibility of the employee list tab.
     * @return boolean
     */
    public boolean isEmployeeListVisible() {
        return isEmployeeListVisible;
    }

    /**
     * Returns the visibility of the project list tab.
     * @return boolean
     */
    public boolean isProjectListVisible() {
        return isProjectListVisible;
    }

    /**
     * Returns the visibility of the work package list tab.
     * @return boolean
     */
    public boolean isWorkPackageListVisible() {
        return isWorkPackageListVisible;
    }

    /**
     * Returns the visibility of the approve timesheet list tab.
     * @return boolean
     */
    public boolean isApproveTimesheetListVisible() {
        return isApproveTimesheetListVisible;
    }

    /**
     * Returns the visibility of the weekly report tab.
     * @return boolean
     */
    public boolean isWeeklyReportVisible() {
        return isWeeklyReportVisible;
    }

    /**
     * Returns the visibility of the monthly report tab.
     * @return boolean
     */
    public boolean isMonthlyReportVisible() {
        return isMonthlyReportVisible;
    }

    /**
     * Returns the visibility of the status report tab.
     * @return boolean
     */
    public boolean isStatusReportVisible() {
        return isStatusReportVisible;
    }

    /**
     * Navigates to the timesheet page. All users can access this page.
     * @return String outcome
     */
    public String timesheetAction() {
        return TIMESHEET_OUTCOME;
    }

    /**
     * Navigates to the employees list page.
     * @return String outcome
     */
    public String employeeListAction() {
        return EMPLOYEE_OUTCOME;
    }

    /**
     * Navigate to the projects page.
     * @return String outcome
     */
    public String projectListAction() {
        return PROJECT_OUTCOME;
    }

    /**
     * Navigate to the work package list page.
     * @return String outcome
     */
    public String workPackageListAction() {
        return WORK_PACKAGE_OUTCOME;
    }

    /**
     * Navigates to the timesheet approval page.
     * @return String outcome
     */
    public String approveTimesheetListAction() {
        return APPROVE_TIMESHEET_OUTCOME;
    }

    /**
     * Navigates to the weekly reports page.
     * @return String outcome
     */
    public String weeklyReportAction() {
        return WEEKLY_REPORT_OUTCOME;
    }

    /**
     * Navigates to the monthly reports page.
     * @return String outcome
     */
    public String monthlyReportAction() {
        return MONTHLY_REPORT_OUTCOME;
    }

    /**
     * Navigates to the WP Status Reports page.
     * @return String outcome
     */
    public String statusReportAction() {
        return STATUS_REPORT_OUTCOME;
    }

    /**
     * Navigates to the user settings page.
     * @return String outcome
     */
    public String settingsAction() {
        return "settings";
    }

    /**
     * Logs out the user.
     * @return String outcome
     */
    public String logoutAction() {
        return LOGOUT_OUTCOME;
    }

    /**
     * Navigates to the error page.
     * @return String outcome
     */
    public String errorAction() {
        return ERROR_OUTCOME;
    }

    /**
     * Navigates to the access denied page.
     * @return String outcome
     */
    public String accessDeniedAction() {
        return ACCESS_DENIED_OUTCOME;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NavigationBar that = (NavigationBar) o;
        return isListVisible == that.isListVisible && isEmployeeListVisible == that.isEmployeeListVisible && isProjectListVisible == that.isProjectListVisible && isWorkPackageListVisible == that.isWorkPackageListVisible && isApproveTimesheetListVisible == that.isApproveTimesheetListVisible && isReportVisible == that.isReportVisible && isWeeklyReportVisible == that.isWeeklyReportVisible && isMonthlyReportVisible == that.isMonthlyReportVisible && isStatusReportVisible == that.isStatusReportVisible && Objects.equals(login, that.login) && Objects.equals(employeeData, that.employeeData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isListVisible, isEmployeeListVisible, isProjectListVisible, isWorkPackageListVisible, isApproveTimesheetListVisible, isReportVisible, isWeeklyReportVisible, isMonthlyReportVisible, isStatusReportVisible, login, employeeData);
    }

    @Override
    public String toString() {
        return "NavigationBar{" +
                "isListVisible=" + isListVisible +
                ", isEmployeeListVisible=" + isEmployeeListVisible +
                ", isProjectListVisible=" + isProjectListVisible +
                ", isWorkPackageListVisible=" + isWorkPackageListVisible +
                ", isApproveTimesheetListVisible=" + isApproveTimesheetListVisible +
                ", isReportVisible=" + isReportVisible +
                ", isWeeklyReportVisible=" + isWeeklyReportVisible +
                ", isMonthlyReportVisible=" + isMonthlyReportVisible +
                ", isStatusReportVisible=" + isStatusReportVisible +
                ", login=" + login +
                ", employeeData=" + employeeData +
                '}';
    }
}
