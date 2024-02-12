package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 * The ApplicationState class represents the state of the application.
 * It holds references to various data classes and the current login session.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("ApplicationState")
@SessionScoped
public class ApplicationState implements Serializable {

    /**
     * The EmployeeData class represents the data related to employees.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * The TimesheetData class represents the data related to timesheets.
     * It provides methods to manage timesheet data, such as adding, editing, and deleting timesheets.
     */
    @Inject
    private TimesheetData timesheetData;

    /**
     * The WorkPackageData class represents the data related to work packages.
     * It provides methods to manage work package data, such as adding, editing, and deleting work packages.
     */
    @Inject
    private WorkPackageData workPackageData;

    /**
     * The ProjectData class represents the data related to projects.
     * It provides methods to manage project data, such as adding, editing, and deleting projects.
     */
    @Inject
    private ProjectData projectData;

    /**
     * The Login class represents the login information for a user.
     * It is used to authenticate users and track their authentication status.
     */
    @Inject
    private Login login;

    @PostConstruct
    public void init() {}
}
