package ca.bcit.infosys.snowsoftware.state;

import jakarta.inject.Inject;

public class ApplicationState {
    @Inject
    private EmployeeData employeeData;

    @Inject
    private TimesheetData timesheetData;

    @Inject
    private WorkPackageData workPackageData;

    @Inject
    private ProjectData projectData;

    @Inject
    private Login login;
}
