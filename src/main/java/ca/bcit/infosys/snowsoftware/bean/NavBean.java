package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.timesheet.Timesheet;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * Handles the navigation process.
 *
 * @author Greg Song
 * @version 1.0
 */
@Named("nav")
@SessionScoped
public class NavBean implements Serializable {
    /**
     * The serial version UID.
     */
    private static final long serialVersionUID = 1L;
    // TODO: for timesheets, add a method to navigate to the timesheet page

    /**
     * The timesheet service.
     */
//    @Inject
//    private TimesheetService timesheetService;

    /**
     * The list of timesheets.
      */
    private List<Timesheet> timesheets;

    @PostConstruct
    public void init() {
        // Assuming can return a list of timesheets for the user
//        timesheets = timesheetService.getTimesheets(5);
    }




    /**
     * Navigates to the user settings page.
     *
     * @return String outcome
     */
    public String settingsAction() {
        return "settings";
    }

    /**
     * Logs out the user.
     *
     * @return String outcome
     */
    public String logoutAction() {
        return "logout";
    }
}
