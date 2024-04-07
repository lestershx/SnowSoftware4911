package ca.bcit.infosys.snowsoftware.bean.report;


import ca.bcit.infosys.snowsoftware.access.WorkPackageStatusReportEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.bean.project.ProjectData;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.report.WorkPackageStatusReport;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Named("WorkPackageStatusReportData")
@SessionScoped
public class WorkPackageStatusReportData implements Serializable {

    @Inject
    private ProjectData projectData;//use employeeProject for first dropdown to get list of pj

    @Inject
    private WorkPackageEntityManager workPackageEntityManager;//get resp eng and wp by pid

    @Inject
    private WorkPackageStatusReportEntityManager workPackageStatusReportEntityManager;

    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    @Inject
    private TimesheetRowEntityManager timesheetRowEntityManager;

    private WorkPackageStatusReport workPackageStatusReport;

    private Employee responsibleEngineer;

    private PersonDay prevEstimate;

    private PersonDay actualEffort;

    private List<String> projectIdOptions;

    private List<String> wpIdOptions;

    private List<LocalDate> reportDateList;

    public WorkPackageStatusReportData() {

    }

    @PostConstruct
    public void init() {

    }

    public void submit() {

    }

    public void initOptions() {

    }


}
