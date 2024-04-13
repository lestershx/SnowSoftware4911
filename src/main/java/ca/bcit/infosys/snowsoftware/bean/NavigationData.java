package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.bean.employee.LoginData;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.ConfigurableNavigationHandler;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Handles the navigation process.
 *
 * @author Greg Song
 * @version 1.0
 */
@Named("NavigationBar")
@SessionScoped
public class NavigationData implements Serializable {

        /**
     * Represents the outcome for the login page.
     */
    public static final String LOGIN_OUTCOME = "login";

    /**
     * Represents the outcome for the timesheet page.
     */
    public static final String TIMESHEET_OUTCOME = "timesheetList";

    /**
     * Represents the outcome for the employee list page.
     */
    public static final String EMPLOYEE_OUTCOME = "employeeList";

    /**
     * Represents the outcome for the project list page.
     */
    public static final String PROJECT_OUTCOME = "projectList";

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
     * Represents the outcome for the error page.
     */
    public static final String ERROR_OUTCOME = "failure";

    /**
     * Represents the outcome for the access denied page.
     */
    public static final String ACCESS_DENIED_OUTCOME = "accessDenied";

    /**
     * Logger for debugging jpa.
     */
    protected static final Logger LOGGER = LogManager.getLogger();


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
    private LoginData login;

    /**
     * Represents the employee data. Used to get the current employee.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * Constructs a new NavigationBar object.
     */
    public NavigationData() {
    }

    /**
     * Initializes the links based on the current user's role.
     */
    @PostConstruct
    public void init() {
        this.isListVisible = true;
        this.isEmployeeListVisible = false;
        this.isProjectListVisible = true;
        this.isApproveTimesheetListVisible = false;
        this.isReportVisible = false;
        this.isWeeklyReportVisible = false;
        this.isMonthlyReportVisible = false;
        this.isStatusReportVisible = false;
    }

    /**
     * Updates the nav menu links based on the current user's role.
     */
    private void toggleMenuLinks() {
        isListVisible = true;
        isProjectListVisible = true;
        if (employeeData.getCurrentEmployee() != null) {
            if (employeeData.getCurrentEmployee().isSystemAdmin()) {
                toggleAdminView();
            }
            else if (employeeData.getCurrentEmployee().isHumanResource()) {
                toggleHumanResourceView();
            }
            else {
                // Overlapping responsibilities and views
                //Check if project manager
                if (employeeData.isCurrentEmployeeProjectManager()) {
                    toggleProjectManagerView();
                }
                // Check if supervisor or timesheet approver
                if (employeeData.isCurrentEmployeeSupervisor() 
                    || employeeData.isCurrentEmployeeTimesheetApprover()) {
                    toggleTimesheetApproverView();
                }
                // Check if responsible engineer
                if (employeeData.isCurrentEmployeeResponsibleEngineer()) {
                    toggleResponsibleEngineerView();
                }
            }
        }
    }

    /**
     * Redirects to the login page if the user is not logged in and
     * checks the user's role and denies access to specific pages.
     */
    public void loginCheck() {
        FacesContext context = FacesContext.getCurrentInstance();
        ConfigurableNavigationHandler handler =
            (ConfigurableNavigationHandler) context.getApplication().
            getNavigationHandler();
        if (employeeData == null | !login.loginCheck().equals(LOGIN_OUTCOME)) {
            handler.performNavigation(LOGIN_OUTCOME);
        } else {
            toggleMenuLinks();
            // Deny access to specific pages based on role
            humanResourceAccess();
            projectManagerAccess();
            timesheetApproverAccess();
            responsibleEngineerAccess();
        }
    }

    /**
     * Redirect to access denied page if the user is not human resource
     * or system admin and tries to access HR only pages.
     * 
     * In this case, the HR-only pages are the employee list page.
     */
    private void humanResourceAccess() {
        // Deny access to HR only pages
        FacesContext context = FacesContext.getCurrentInstance();
        String currentPage = context.getViewRoot().getViewId();
        ConfigurableNavigationHandler handler = 
            (ConfigurableNavigationHandler) context.getApplication().
            getNavigationHandler();
        if (currentPage.contains(EMPLOYEE_OUTCOME) 
            && (!employeeData.getCurrentEmployee().isHumanResource()
                        && !employeeData.getCurrentEmployee().
                        isSystemAdmin())) {
            handler.performNavigation(accessDeniedAction());
        }
    }

    /**
     * Redirect to access denied page if the user is not a project manager,
     * supervisor, timesheet approver, responsible engineer, or system admin
     * and tries to access PM only pages.
     * 
     * In this case, the PM-only pages are the weekly and monthly report pages.
     */
    private void projectManagerAccess() {
        // Deny access to PM only pages
        FacesContext context = FacesContext.getCurrentInstance();
        String currentPage = context.getViewRoot().getViewId();
        ConfigurableNavigationHandler handler = 
            (ConfigurableNavigationHandler) context.getApplication().
            getNavigationHandler();
        if ((currentPage.contains(MONTHLY_REPORT_OUTCOME) 
                || currentPage.contains(WEEKLY_REPORT_OUTCOME))
                && !employeeData.getCurrentEmployee().isSystemAdmin()
                && !employeeData.isCurrentEmployeeProjectManager()) {
            handler.performNavigation(accessDeniedAction());
        }
    }

    /**
     * Redirect to access denied page if the user is not a timesheet approver,
     * supervisor, or system admin and tries to access TA only pages.
     * 
     * In this case, the TA-only pages are the timesheet approval page.
     */
    private void timesheetApproverAccess() {
        // Deny access to TA only pages
        FacesContext context = FacesContext.getCurrentInstance();
        String currentPage = context.getViewRoot().getViewId();
        ConfigurableNavigationHandler handler = 
            (ConfigurableNavigationHandler) context.getApplication().
            getNavigationHandler();
        if (currentPage.contains(APPROVE_TIMESHEET_OUTCOME)
                && !employeeData.isCurrentEmployeeSupervisor()
                && !employeeData.isCurrentEmployeeTimesheetApprover()
                && !employeeData.getCurrentEmployee().isSystemAdmin()) {
            handler.performNavigation(accessDeniedAction());
        }
    }

    /**
     * Redirect to access denied page if the user is not a responsible engineer,
     * or system admin and tries to access RE only pages.
     * 
     * In this case, the RE-only pages are the WP Status Reports page.
     */
    private void responsibleEngineerAccess() {
        // Deny access to RE only pages
        FacesContext context = FacesContext.getCurrentInstance();
        String currentPage = context.getViewRoot().getViewId();
        ConfigurableNavigationHandler handler = 
            (ConfigurableNavigationHandler) context.getApplication().
            getNavigationHandler();
        if (currentPage.contains(STATUS_REPORT_OUTCOME) 
                && !employeeData.isCurrentEmployeeResponsibleEngineer()
                && !employeeData.getCurrentEmployee().isSystemAdmin()) {
            handler.performNavigation(accessDeniedAction());
        }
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
        LOGGER.info("PM view toggled");
    }

    /**
     * Toggles the Navigation Bar settings for the admin.
     */
    private void toggleAdminView() {
        this.isListVisible = true;
        this.isEmployeeListVisible = true;
        this.isProjectListVisible = true;
        this.isApproveTimesheetListVisible = true;
        this.isReportVisible = true;
        this.isWeeklyReportVisible = true;
        this.isMonthlyReportVisible = true;
        this.isStatusReportVisible = true;
        LOGGER.info("Admin view toggled");
    }

    /**
     * Toggles the Navigation Bar settings for the human resource.
     */
    private void toggleHumanResourceView() {
        this.isListVisible = true;
        this.isEmployeeListVisible = true;
        LOGGER.info("HR view toggled");
    }

    /**
     * Toggles the Navigation Bar settings for the responsible engineer.
     */
    private void toggleResponsibleEngineerView() {
        this.isReportVisible = true;
        this.isStatusReportVisible = true;
        this.isListVisible = true;
        this.isProjectListVisible = true;
        LOGGER.info("RE view toggled");
    }

    /**
     * Toggles the Navigation Bar settings for the timesheet approver.
     */
    private void toggleTimesheetApproverView() {
        this.isListVisible = true;
        this.isApproveTimesheetListVisible = true;
        this.isProjectListVisible = true;
        LOGGER.info("TA view toggled");
    }

    /**
     * Returns the visibility of the list tab.
     *
     * @return boolean
     */
    public boolean isListVisible() {
        return isListVisible;
    }

    /**
     * Returns the visibility of the report tab.
     *
     * @return boolean
     */
    public boolean isReportVisible() {
        return isReportVisible;
    }

    /**
     * Returns the visibility of the employee list tab.
     *
     * @return boolean
     */
    public boolean isEmployeeListVisible() {
        return isEmployeeListVisible;
    }

    /**
     * Returns the visibility of the project list tab.
     *
     * @return boolean
     */
    public boolean isProjectListVisible() {
        return isProjectListVisible;
    }

    /**
     * Returns the visibility of the approve timesheet list tab.
     *
     * @return boolean
     */
    public boolean isApproveTimesheetListVisible() {
        return isApproveTimesheetListVisible;
    }

    /**
     * Returns the visibility of the weekly report tab.
     *
     * @return boolean
     */
    public boolean isWeeklyReportVisible() {
        return isWeeklyReportVisible;
    }

    /**
     * Returns the visibility of the monthly report tab.
     *
     * @return boolean
     */
    public boolean isMonthlyReportVisible() {
        return isMonthlyReportVisible;
    }

    /**
     * Returns the visibility of the status report tab.
     *
     * @return boolean
     */
    public boolean isStatusReportVisible() {
        return isStatusReportVisible;
    }

    /**
     * Navigates to the timesheet page. All users can access this page.
     *
     * @return String outcome
     */
    public String timesheetAction() {
        return TIMESHEET_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the employees list page.
     *
     * @return String outcome
     */
    public String employeeListAction() {
        return EMPLOYEE_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigate to the projects page.
     *
     * @return String outcome
     */
    public String projectListAction() {
        return PROJECT_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the timesheet approval page.
     *
     * @return String outcome
     */
    public String approveTimesheetListAction() {
        return APPROVE_TIMESHEET_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the weekly reports page.
     *
     * @return String outcome
     */
    public String weeklyReportAction() {
        return WEEKLY_REPORT_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the monthly reports page.
     *
     * @return String outcome
     */
    public String monthlyReportAction() {
        return MONTHLY_REPORT_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the WP Status Reports page.
     *
     * @return String outcome
     */
    public String statusReportAction() {
        return STATUS_REPORT_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the user settings page.
     *
     * @return String outcome
     */
    public String settingsAction() {
        return SETTINGS_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the error page.
     *
     * @return String outcome
     */
    public String errorAction() {
        return ERROR_OUTCOME + "?faces-redirect=true";
    }

    /**
     * Navigates to the access denied page.
     *
     * @return String outcome
     */
    public String accessDeniedAction() {
        return ACCESS_DENIED_OUTCOME + "?faces-redirect=true";
    }

}
