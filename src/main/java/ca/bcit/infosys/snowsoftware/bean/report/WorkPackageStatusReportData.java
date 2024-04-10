package ca.bcit.infosys.snowsoftware.bean.report;


import ca.bcit.infosys.snowsoftware.access.WorkPackageStatusReportEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.PersonDayEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.bean.project.BudgetData;
import ca.bcit.infosys.snowsoftware.bean.project.WorkPackageData;
import ca.bcit.infosys.snowsoftware.bean.project.LabourGradeRatesData;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.report.WorkPackageStatusReport;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackageEstimate;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

/**
 * The backing bean for work package status report page.
 *
 * @author Caroline Lin
 * @version 1.0
 */
@Named("WorkPackageStatusReportData")
@SessionScoped
public class WorkPackageStatusReportData implements Serializable {

    /**
     * List index starting with 0.
     */
    final int FIRST_INDEX = 0;

    /**
     * Page size 100.
     */
    final int PAGE_SIZE = 100;

    /**
     * One week.
     */
    final int ONE_WEEK = 1;

    final int TWO_WEEKS = 2;

    /**
     * Default date for default view.
     */
    final LocalDate DEFAULT_DATE = LocalDate.of(0, 1, 1);

    /**
     * The WorkPackageEntityManager to access work package table.
     */
    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /**
     * The WorkPackageStatusReportEntityManager to access
     *     work package status report table and work package estimate table.
     */
    @Inject
    private WorkPackageStatusReportEntityManager workPackageStatusReportEntityManager;

    /**
     * Used to get the current employee logged in.
     */
    @Inject
    private EmployeeData employeeData;

    @Inject
    private WorkPackageData workPackageData;

    @Inject
    private LabourGradeRatesData labourGradeRatesData;

    @Inject
    private PersonDayEntityManager personDayEntityManager;

    /**
     * Used to populate the estimation table.
     */
    @Inject
    private BudgetData budgetData;

    /**
     * The current responsible engineer.
     */
    private Employee responsibleEngineer;

    /**
     * The current responsible engineerId
     */
    private int responsibleEngineerId;

    private PersonDay prevEstimate;

    private PersonDay actualEffort;

    /**
     * Keeps track of the projects and the associated work package
     *     of the current user.
     */
    private Map<String, List<WorkPackage>> projectToWp;

    /**
     * Option list of the project menu.
     */
    private Set<String> projectIdOptions;

    /**
     * The selected project id.
     */
    private String selectedPid;

    /**
     * Option list of the work package menu.
     */
    private List<String> wpIdOptions;

    /**
     * The selected work package id.
     */
    private String selectedWpid;

    /**
     * Option list of the dates menu.
     */
    private List<String> reportDateList;

    /**
     * The selected date.
     */
    private String selectedDate;

    /**
     * The current date.
     */
    private LocalDate currentDate;

    /**
     * The start date of the report.
     */
    private LocalDate startDate;

    /**
     * The work package description of the report.
     */
    private String workPackageDesc;

    /**
     * The work accomplished of the report.
     */
    private String workAccomplished;

    /**
     * The work planned of the report.
     */
    private String workPlanned;

    /**
     * The current problems of the report.
     */
    private String currentProblems;

    /**
     * The anticipated problems of the report.
     */
    private String anticipatedProblems;

    /**
     * If the report exists in the database.
     */
    private boolean existingReport;

    /**
     * This current report.
     */
    private WorkPackageStatusReport currentReport;

    /**
     * A new report.
     */
    private WorkPackageStatusReport newReport;

    /**
     * Indicate success submission or not.
     */
    private boolean showSuccessMessage;

    /**
     * Person Day associated with the report.
     */
    private PersonDay reportPersonDay;

    /**
     * A new Person Day to be persisted.
     */
    PersonDay newPD;

    public WorkPackageStatusReportData() {

    }


    @PostConstruct
    public void init() {
        responsibleEngineer = employeeData.getCurrentEmployee();
        responsibleEngineerId = responsibleEngineer.getEmployeeId();
        //populate the proj - wp map
        initResponsibleProjAndWP();
        projectIdOptions = projectToWp.keySet();

        initOptions();
    }

    public void initOptions() {
        wpIdOptions = new ArrayList<>();
        reportDateList = new ArrayList<>();
        currentDate = LocalDate.now();
        startDate = DEFAULT_DATE;
        selectedDate = DEFAULT_DATE.toString();
        selectedPid = "";
        selectedWpid = "";
        workPackageDesc = "";
        workAccomplished = "";
        workPlanned = "";
        currentProblems = "";
        anticipatedProblems = "";
        showSuccessMessage = false;
        existingReport = false;
    }


    /**
     * Submits the date and pulls status report from the database if exists.
     */
    public void submitDate() {
        if (selectedPid == null || selectedPid.equals("Select") || selectedWpid == null || selectedWpid.equals("Select") || selectedDate == null || selectedDate.equals("Select")) {
            //flag an error
            return;
        }
        //check if this report exist
        //yes, pull info from db and populate
        currentReport = workPackageStatusReportEntityManager.
                findByWorkPackageIdAndDate(selectedWpid, LocalDate.parse(selectedDate));

        if(currentReport != null) {
            existingReport = true;
            workPackageDesc = currentReport.getWorkPlannedDescription();
            workAccomplished = currentReport.getWorkAccomplishedDescription();
            workPlanned = currentReport.getWorkPlannedDescription();
            currentProblems = currentReport.getCurrentProblemDescription();
            anticipatedProblems = currentReport.getFutureProblemDescription();
        } else {
            existingReport = false;
            workPackageDesc = "";
            workAccomplished = "";
            workPlanned = "";
            currentProblems = "";
            anticipatedProblems = "";
        }
        //setup the rest of the fields
        this.currentDate = LocalDate.now();
        this.startDate = LocalDate.parse(selectedDate).minusWeeks(ONE_WEEK);
        this.workPackageDesc = findWpDesc();

        //bsin retrieve the previous estimate and actual effort
        this.getPrevEstimateAndActualEffort();
        //load the estimated budget table
        WorkPackage wp = workPackageEntityManager.find(selectedWpid);
        List<PersonDay> estimates = wp.getEstimates();
        reportPersonDay = null;

        LocalDate selectedFri = LocalDate.parse(selectedDate).with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        LocalDate currentFri = currentDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        //if current date is the same week as the selected report date
        if (selectedFri.equals(currentFri)) {
            //check if there is a personday for this wp of this week
            for (PersonDay personDay: estimates) {
                LocalDate personDayFri = personDay.getCreatedDate().with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
                if (personDayFri.equals(currentFri)) {//if there is, pull from the db
                    reportPersonDay = personDay;
                }
            }
            if(reportPersonDay == null) {//if not, then persist a new one
                newPD = new PersonDay(0, 0, 0, 0, 0, 0, 0,0);
                newPD.setCreatedDate(LocalDate.now());
                budgetData.load(newPD);
                reportPersonDay = newPD;
            }
        } else {//else, meaning this is a past report, check if there is a personday for this report
            for (PersonDay personDay: estimates) {
                LocalDate personDayFri = personDay.getCreatedDate().with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
                LocalDate selectedDateFri = LocalDate.parse(selectedDate).with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
                if (personDayFri.equals(selectedDateFri)) {//if there is, pull from the db
                    reportPersonDay = personDay;
                }
            }
            //no, say there isn't any on the UI (reportPD is still null here)
        }
        if (reportPersonDay != null && !selectedFri.equals(currentFri)) {
            budgetData.load(personDayEntityManager.find(reportPersonDay.getPersonDayId()));
        }

    }

    public void submit() {
        if(existingReport) {
            currentReport.setWorkAccomplishedDescription(workAccomplished);
            currentReport.setWorkPlannedDescription(workPlanned);
            currentReport.setCurrentProblemDescription(currentProblems);
            currentReport.setFutureProblemDescription(anticipatedProblems);

            workPackageStatusReportEntityManager.merge(currentReport);
        } else {
            newReport = new WorkPackageStatusReport();
            WorkPackage wp = workPackageEntityManager.find(selectedWpid);
            newReport.setWorkPackage(wp);
            newReport.setWorkPackageId(selectedWpid);
            newReport.setReportStartDate(startDate);
            newReport.setReportEndDate(LocalDate.parse(selectedDate));
            newReport.setResponsibleEngineer(String.valueOf(responsibleEngineerId));
            newReport.setWorkAccomplishedDescription(workAccomplished);
            newReport.setWorkPlannedDescription(workPlanned);
            newReport.setCurrentProblemDescription(currentProblems);
            newReport.setFutureProblemDescription(anticipatedProblems);

            workPackageStatusReportEntityManager.persist(newReport);
        }
        PersonDay currPD = budgetData.getCurrentPersonDay();
        boolean existingEst = Optional.ofNullable(personDayEntityManager.find(currPD.getPersonDayId()))
                .isPresent();
        if(!existingEst) {
            personDayEntityManager.persist(currPD);
        } else {
            personDayEntityManager.merge(currPD);
        }


        WorkPackage wp = workPackageEntityManager.find(selectedWpid);
        List<PersonDay> list = wp.getEstimates();
        list.add(currPD);
        wp.setEstimates(list);
        workPackageEntityManager.merge(wp);

        showSuccessMessage = true;
        initOptions();
    }

    private String findWpDesc() {
        List<WorkPackage> wpList = projectToWp.get(selectedPid);
        for (WorkPackage wp: wpList) {
            if (wp.getWorkPackageId().equals(selectedWpid)) {
                return wp.getWorkPackageDescription();
            }
        }

        return "No Description";
    }

    /**
     * Initialize the responsible engineer's project to work package map.
     */
    private void initResponsibleProjAndWP() {
        int respEngId = responsibleEngineer.getEmployeeId();
        projectToWp = new HashMap<>();
        //all wp under this employee (is or isn't resp eng)
        List<WorkPackage> wpList = workPackageEntityManager.getWorkPackagesByEmployeeId(respEngId, FIRST_INDEX, PAGE_SIZE);
        for (WorkPackage wp: wpList) {
            //check if wp has this emp as the responsible eng
            int wpResEngId = workPackageEntityManager.getResponsibleEngineerId(wp.getWorkPackageId());
            if (wpResEngId == respEngId) {//if the res eng id is this employee
                List<WorkPackage> currWpList = getProjInMap(wp);
                currWpList.add(wp);
                this.projectToWp.put(wp.getProjectId(), currWpList);//put this wp in the map with proj as key
            }
        }
    }

    /**
     * Helper method to find the work package list under the project key
     * in the projectToWp map that belongs to the param work package.
     *
     * @param wp the param work package
     * @return a list related to that work package's project
     *     or an empty list if not found
     */
    private List<WorkPackage> getProjInMap(WorkPackage wp) {
        String currPid = wp.getProjectId();
        if (projectToWp.isEmpty()) {
            return new ArrayList<>();
        }
        boolean isInMap = !projectToWp.get(currPid).isEmpty();
        if (isInMap) {
            return projectToWp.get(currPid);
        } else {
            return new ArrayList<>();
        }
    }

    public Set<String> getProjectIdOptions() {
        return projectIdOptions;
    }

    /**
     * Updated the wpIdOptions attribute on project selection.
     */
    public void onProjectSelected() {
        selectedWpid = null;
        List<String> temp = new ArrayList<>();
        if (selectedPid == null || selectedPid.equals("Select")) {
            wpIdOptions = new ArrayList<>();;
            reportDateList =  new ArrayList<>();;
            return;
        }
        List<WorkPackage> wpList = projectToWp.get(selectedPid);
        for (WorkPackage wp: wpList) {
            temp.add(wp.getWorkPackageId());
            this.wpIdOptions = temp;
        }
    }

    /**
     * Updated the reportDateList attribute on work package selection.
     */
    public void onWPSelected() {
        reportDateList = new ArrayList<>();
        selectedDate = null;
        if (selectedWpid == null || selectedWpid.equals("Selected")) {
            return;
        }

        List<LocalDate> temp = new ArrayList<>();

        //dates are the week starting from the created date till the week of the current date
        WorkPackage wp = workPackageEntityManager.find(selectedWpid);
        LocalDate createdDate = wp.getCreatedDate();
        LocalDate createdFri = createdDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        LocalDate currentFri = currentDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        LocalDate tempFri = createdFri;

        temp.add(createdDate);
        while (!tempFri.isEqual(currentFri)) {
            tempFri = tempFri.plusWeeks(ONE_WEEK);
            temp.add(tempFri);
        }

        //converting localdate to string (display purpose)
        List<String> strTemp = new ArrayList<>();
        for (LocalDate date: temp) {
            strTemp.add(date.toString());
        }
        this.reportDateList = strTemp;

    }

    public void getPrevEstimateAndActualEffort() {
        WorkPackage wp = workPackageEntityManager.find(this.selectedWpid);
        List<PersonDay> estimateList = wp.getEstimates();
        if (estimateList.isEmpty()) {
            return;
        } else {
            LocalDate prevStartDate = LocalDate.parse(selectedDate).minusWeeks(TWO_WEEKS);
            LocalDate prevEndDate = LocalDate.parse(selectedDate).minusWeeks(ONE_WEEK);
            //find the estimate that has a createdDate made in the previous week
            for(PersonDay estimate : estimateList) {
                if (estimate.getCreatedDate().isBefore(prevEndDate) && estimate.getCreatedDate().isAfter(prevStartDate)) {
                    this.prevEstimate = estimate;
                }
            }

            this.actualEffort = workPackageData.calculateExpense(wp);
        }
    }

    public String displayPrevEstimatePD() {
        if (prevEstimate == null) {
            return "No previous estimate";
        }
        return "" + getTotalPD(prevEstimate);
    }

    public String displayPrevEstimateDL() {
        if (prevEstimate == null) {
            return "";
        }
        return labourGradeRatesData.getDollarAmountString(prevEstimate);
    }

    public String displayActualEffortPD() {
        if (actualEffort == null) {
            return "0";
        }
        return "" + getTotalPD(actualEffort);
    }

    public String displayActualEffortDL() {
        if (actualEffort == null) {
            return "0";
        }
        return labourGradeRatesData.getDollarAmountString(actualEffort);
    }

    public float getTotalPD(PersonDay pd) {
        float total = 0;
        total += pd.getJSPersonDays();
        total += pd.getDSPersonDays();
        total += pd.getP6PersonDays();
        total += pd.getP5PersonDays();
        total += pd.getP4PersonDays();
        total += pd.getP3PersonDays();
        total += pd.getP2PersonDays();
        total += pd.getP1PersonDays();
        return total;
    }



    /**
     * Get the list of work package id based on the selected pid.
     *
     * @return a string list of wpid
     */
    public List<String> getWpIdOptions() {
        return wpIdOptions;
    }

    public List<String> getReportDateList() {
        return reportDateList;
    }

    public String getSelectedPid() {
        return selectedPid;
    }

    public void setSelectedPid(String selectedPid) {
        this.selectedPid = selectedPid;
    }

    public String getSelectedWpid() {
        return selectedWpid;
    }

    public void setSelectedWpid(String selectedWpid) {
        this.selectedWpid = selectedWpid;
    }

    public String getSelectedDate() {
        return selectedDate;
    }

    public void setSelectedDate(String selectedDate) {
        this.selectedDate = selectedDate;
    }

    public LocalDate getCurrentDate() {
        return currentDate;
    }

    public void setCurrentDate(LocalDate currentDate) {
        this.currentDate = currentDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public String getWorkPackageDesc() {
        return workPackageDesc;
    }

    public void setWorkPackageDesc(String workPackageDesc) {
        this.workPackageDesc = workPackageDesc;
    }

    public String getWorkAccomplished() {
        return workAccomplished;
    }

    public void setWorkAccomplished(String workAccomplished) {
        this.workAccomplished = workAccomplished;
    }

    public String getWorkPlanned() {
        return workPlanned;
    }

    public void setWorkPlanned(String workPlanned) {
        this.workPlanned = workPlanned;
    }

    public String getCurrentProblems() {
        return currentProblems;
    }

    public void setCurrentProblems(String currentProblems) {
        this.currentProblems = currentProblems;
    }

    public String getAnticipatedProblems() {
        return anticipatedProblems;
    }

    public void setAnticipatedProblems(String anticipatedProblems) {
        this.anticipatedProblems = anticipatedProblems;
    }

    public Employee getResponsibleEngineer() {
        return responsibleEngineer;
    }

    public void setResponsibleEngineer(Employee responsibleEngineer) {
        this.responsibleEngineer = responsibleEngineer;
    }

    public int getResponsibleEngineerId() {
        return responsibleEngineerId;
    }

    public void setResponsibleEngineerId(int responsibleEngineerId) {
        this.responsibleEngineerId = responsibleEngineerId;
    }

    public boolean isShowSuccessMessage() {
        return showSuccessMessage;
    }

    public void setShowSuccessMessage(boolean showSuccessMessage) {
        this.showSuccessMessage = showSuccessMessage;
    }

    public BudgetData getBudgetData() {
        return budgetData;
    }

    public void setBudgetData(BudgetData budgetData) {
        this.budgetData = budgetData;
    }

    public PersonDay getReportPersonDay() {
        return reportPersonDay;
    }

    public void setReportPersonDay(PersonDay reportPersonDay) {
        this.reportPersonDay = reportPersonDay;
    }

}
