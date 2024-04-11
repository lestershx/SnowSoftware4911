package ca.bcit.infosys.snowsoftware.bean.report;


import ca.bcit.infosys.snowsoftware.access.report.WorkPackageStatusReportEntityManager;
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
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Optional;
import java.util.HashMap;


/**
 * The backing bean for work package status report page.
 * Handles the data and actions related to work package status report page.
 * Provides methods for submitting and managing work package status reports.
 * Retrieves and updates data from and to the database.
 * Initializes data for the work package status report page.
 * Manages the user interface state and user interactions.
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
    public static final int FIRST_INDEX = 0;

    /**
     * Page size 100.
     */
    public static final int PAGE_SIZE = 100;

    /**
     * One week.
     */
    public static final int ONE_WEEK = 1;

    /**
     * Two weeks.
     */
    public static final int TWO_WEEKS = 2;

    /**
     * Default date for default view.
     */
    public static final LocalDate DEFAULT_DATE = LocalDate.of(0, 1, 1);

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
    private WorkPackageStatusReportEntityManager
            workPackageStatusReportEntityManager;

    /**
     * Used to get the current employee logged in.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * Used to get the current work.
     */
    @Inject
    private WorkPackageData workPackageData;

    /**
     * The LabourGradeRatesData used for accessing labor grade rates data.
     */
    @Inject
    private LabourGradeRatesData labourGradeRatesData;

    /**
     * The PersonDayEntityManager used for managing person day entities.
     */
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
     * The current responsible engineerId.
     */
    private int responsibleEngineerId;

    /**
     * The previous estimation of the work package.
     */
    private PersonDay prevEstimate;

    /**
     * The actual effort of the work package.
     */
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
     * Person Day associated with the report.
     */
    private PersonDay reportPersonDay;

    /**
     * A new Person Day to be persisted.
     */
    private PersonDay newPD;

    /**
     * Indicates if the report week is the current week.
     */
    private boolean currentWeek;

    /**
     * Constructor of WorkPackageStatusReportData object.
     */
    public WorkPackageStatusReportData() {

    }

    /**
     * Initialize the work package status report page.
     */
    @PostConstruct
    public void init() {
        currentWeek = true;
        responsibleEngineer = employeeData.getCurrentEmployee();
        responsibleEngineerId = responsibleEngineer.getEmployeeId();
        //populate the proj - wp map
        initResponsibleProjAndWP();
        projectIdOptions = projectToWp.keySet();

        initOptions();
    }

    /**
     * Resets the drop-down lists.
     */
    public void initOptions() {
        currentWeek = true;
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
        existingReport = false;
        budgetData.load(new PersonDay());
    }


    /**
     * Submits the date and pulls status report from the database if exists.
     */
    public void submitDate() {
        budgetData.load(new PersonDay());
        if (selectedPid == null || selectedPid.equals("Select")
                || selectedWpid == null || selectedWpid.equals("Select")
                || selectedDate == null || selectedDate.equals("Select")) {
            //flag an error
            return;
        }
        //check if this report exist
        //yes, pull info from db and populate
        checkCurrentReport();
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

        LocalDate selectedFri = LocalDate.parse(selectedDate).
                with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        LocalDate currentFri = currentDate.
                with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        //if current date is the same week as the selected report date
        if (selectedFri.equals(currentFri)) {
            currentWeek = true;
            //check if there is a personday for this wp of this week
            for (PersonDay personDay: estimates) {
                LocalDate personDayFri = personDay.getCreatedDate().
                        with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
                //if there is, pull from the db
                if (personDayFri.equals(currentFri)) {
                    reportPersonDay = personDay;
                }
            }
            //if not, then persist a new one
            if (reportPersonDay == null) {
                newPD = new PersonDay(0, 0, 0, 0, 0, 0, 0, 0);
                newPD.setCreatedDate(LocalDate.now());
                budgetData.load(newPD);
                reportPersonDay = newPD;
            }
        } else {
            //else, meaning this is a past report,
            // check if there is a personday for this report
            currentWeek = false;
            for (PersonDay personDay: estimates) {
                LocalDate personDayFri = personDay.getCreatedDate().
                        with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
                LocalDate selectedDateFri = LocalDate.parse(selectedDate).
                        with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
                //if there is, pull from the db
                if (personDayFri.equals(selectedDateFri)) {
                    reportPersonDay = personDay;
                }
            }
            //no, say there isn't any on the UI (reportPD is still null here)
        }
        if (reportPersonDay != newPD && reportPersonDay != null) {
            budgetData.load(personDayEntityManager.
                    find(reportPersonDay.getPersonDayId()));
        }

    }

    /**
     * Check if the current report exist or not
     * and populate the page accordingly.
     */
    private void checkCurrentReport() {
        currentReport = workPackageStatusReportEntityManager.
                findByWorkPackageIdAndDate(selectedWpid,
                        LocalDate.parse(selectedDate));
        if (currentReport != null) {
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
    }

    /**
     * Submits the report form.
     */
    public void submit() {
        if (existingReport) {
            setCurrentReportVal();

            workPackageStatusReportEntityManager.merge(currentReport);
        } else {
            newReport = new WorkPackageStatusReport();
            WorkPackage wp = workPackageEntityManager.find(selectedWpid);
            newReport.setWorkPackage(wp);
            newReport.setWorkPackageId(selectedWpid);
            newReport.setReportStartDate(startDate);
            newReport.setReportEndDate(LocalDate.parse(selectedDate));
            newReport.setResponsibleEngineer(String.
                            valueOf(responsibleEngineerId));
            newReport.setWorkAccomplishedDescription(workAccomplished);
            newReport.setWorkPlannedDescription(workPlanned);
            newReport.setCurrentProblemDescription(currentProblems);
            newReport.setFutureProblemDescription(anticipatedProblems);

            workPackageStatusReportEntityManager.persist(newReport);
        }
        //persisting or merging the currentPD
        PersonDay currPD = budgetData.getCurrentPersonDay();
        boolean existingEst = Optional.ofNullable(personDayEntityManager.
                find(currPD.getPersonDayId())).isPresent();
        WorkPackage wp = workPackageEntityManager.find(selectedWpid);
        List<PersonDay> list = wp.getEstimates();

        if (!existingEst) {
            personDayEntityManager.persist(currPD);
            list.add(currPD);
        } else {
            personDayEntityManager.merge(currPD);
            for (PersonDay pd : list) {
                if (pd.getPersonDayId() == currPD.getPersonDayId()) {
                    pd.setAll(currPD);
                }
            }
        }

        wp.setEstimates(list);
        workPackageEntityManager.merge(wp);

        initOptions();
    }

    private void setCurrentReportVal() {
        currentReport.setWorkAccomplishedDescription(workAccomplished);
        currentReport.setWorkPlannedDescription(workPlanned);
        currentReport.setCurrentProblemDescription(currentProblems);
        currentReport.setFutureProblemDescription(anticipatedProblems);
    }

    /**
     * Find the current work package's description.
     * @return the current work package's description
     */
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
        List<WorkPackage> wpList = workPackageEntityManager.
                getWorkPackagesByEmployeeId(respEngId, FIRST_INDEX, PAGE_SIZE);
        for (WorkPackage wp: wpList) {
            //check if wp has this emp as the responsible eng
            int wpResEngId = workPackageEntityManager.
                    getResponsibleEngineerId(wp.getWorkPackageId());
            //if the res eng id is this employee
            if (wpResEngId == respEngId) {
                List<WorkPackage> currWpList = getProjInMap(wp);
                currWpList.add(wp);
                //put this wp in the map with proj as key
                this.projectToWp.put(wp.getProjectId(), currWpList);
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

    /**
     * Getter for projectIdOptions.
     * @return projectIdOptions
     */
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
            wpIdOptions = new ArrayList<>();
            reportDateList =  new ArrayList<>();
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

        //dates are the week starting from
        // the created date till the week of the current date
        WorkPackage wp = workPackageEntityManager.find(selectedWpid);
        LocalDate createdDate = wp.getCreatedDate();
        LocalDate createdFri = createdDate.
                with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
        LocalDate currentFri = currentDate.
                with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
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

    /**
     * Calculates the previous estimate and actual effort.
     */
    public void getPrevEstimateAndActualEffort() {
        WorkPackage wp = workPackageEntityManager.find(this.selectedWpid);
        List<PersonDay> estimateList = wp.getEstimates();
        if (estimateList.isEmpty()) {
            return;
        } else {
            LocalDate prevStartDate = LocalDate.parse(selectedDate).
                    minusWeeks(TWO_WEEKS);
            LocalDate prevEndDate = LocalDate.parse(selectedDate).
                    minusWeeks(ONE_WEEK);
            //find the estimate that has a createdDate made in the previous week
            for (PersonDay estimate : estimateList) {
                if (estimate.getCreatedDate().isBefore(prevEndDate)
                        && estimate.getCreatedDate().isAfter(prevStartDate)) {
                    this.prevEstimate = estimate;
                }
            }

            this.actualEffort = workPackageData.
                    calculateExpense(wp, LocalDate.parse(selectedDate));
        }
    }

    /**
     * Displays the previous estimate.
     * @return previous estimate value
     */
    public String displayPrevEstimatePD() {
        if (prevEstimate == null) {
            return "No previous estimate";
        }
        return "" + getTotalPD(prevEstimate);
    }

    /**
     * Displays the previous estimate dollar amount.
     * @return string of the dollar amount
     */
    public String displayPrevEstimateDL() {
        if (prevEstimate == null) {
            return "";
        }
        return labourGradeRatesData.getDollarAmountString(prevEstimate);
    }

    /**
     * Displays the actual effort of the current report.
     * @return the actual effort
     */
    public String displayActualEffortPD() {
        if (actualEffort == null) {
            return "0";
        }
        return "" + getTotalPD(actualEffort);
    }

    /**
     * Displays the actual effort dollar amount.
     * @return string of the dollar amount
     */
    public String displayActualEffortDL() {
        if (actualEffort == null) {
            return "0";
        }
        return labourGradeRatesData.getDollarAmountString(actualEffort);
    }

    /**
     * Calculate and return the total person days.
     * @param pd person day
     * @return total person days in float
     */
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

    /**
     * Get the list of report dates.
     *
     * @return a list of report dates
     */
    public List<String> getReportDateList() {
        return reportDateList;
    }

    /**
     * Get the selected project ID.
     *
     * @return the selected project ID
     */
    public String getSelectedPid() {
        return selectedPid;
    }

    /**
     * Set the selected project ID.
     *
     * @param selectedPid the selected project ID
     */
    public void setSelectedPid(String selectedPid) {
        this.selectedPid = selectedPid;
    }

    /**
     * Get the selected work package ID.
     *
     * @return the selected work package ID
     */
    public String getSelectedWpid() {
        return selectedWpid;
    }

    /**
     * Set the selected work package ID.
     *
     * @param selectedWpid the selected work package ID
     */
    public void setSelectedWpid(String selectedWpid) {
        this.selectedWpid = selectedWpid;
    }

    /**
     * Get the selected date.
     *
     * @return the selected date
     */
    public String getSelectedDate() {
        return selectedDate;
    }

    /**
     * Set the selected date.
     *
     * @param selectedDate the selected date
     */
    public void setSelectedDate(String selectedDate) {
        this.selectedDate = selectedDate;
    }

    /**
     * Get the current date.
     *
     * @return the current date
     */
    public LocalDate getCurrentDate() {
        return currentDate;
    }

    /**
     * Set the current date.
     *
     * @param currentDate the current date
     */
    public void setCurrentDate(LocalDate currentDate) {
        this.currentDate = currentDate;
    }

    /**
     * Get the start date.
     *
     * @return the start date
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Set the start date.
     *
     * @param startDate the start date
     */
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    /**
     * Get the work package description.
     *
     * @return the work package description
     */
    public String getWorkPackageDesc() {
        return workPackageDesc;
    }

    /**
     * Set the work package description.
     *
     * @param workPackageDesc the work package description
     */
    public void setWorkPackageDesc(String workPackageDesc) {
        this.workPackageDesc = workPackageDesc;
    }

    /**
     * Get the work accomplished.
     *
     * @return the work accomplished
     */
    public String getWorkAccomplished() {
        return workAccomplished;
    }

    /**
     * Set the work accomplished.
     *
     * @param workAccomplished the work accomplished
     */
    public void setWorkAccomplished(String workAccomplished) {
        this.workAccomplished = workAccomplished;
    }

    /**
     * Get the work planned.
     *
     * @return the work planned
     */
    public String getWorkPlanned() {
        return workPlanned;
    }

    /**
     * Set the work planned.
     *
     * @param workPlanned the work planned
     */
    public void setWorkPlanned(String workPlanned) {
        this.workPlanned = workPlanned;
    }

    /**
     * Get the current problems.
     *
     * @return the current problems
     */
    public String getCurrentProblems() {
        return currentProblems;
    }

    /**
     * Set the current problems.
     *
     * @param currentProblems the current problems
     */
    public void setCurrentProblems(String currentProblems) {
        this.currentProblems = currentProblems;
    }

    /**
     * Get the anticipated problems.
     *
     * @return the anticipated problems
     */
    public String getAnticipatedProblems() {
        return anticipatedProblems;
    }

    /**
     * Set the anticipated problems.
     *
     * @param anticipatedProblems the anticipated problems
     */
    public void setAnticipatedProblems(String anticipatedProblems) {
        this.anticipatedProblems = anticipatedProblems;
    }

    /**
     * Get the responsible engineer.
     *
     * @return the responsible engineer
     */
    public Employee getResponsibleEngineer() {
        return responsibleEngineer;
    }

    /**
     * Set the responsible engineer.
     *
     * @param responsibleEngineer the responsible engineer
     */
    public void setResponsibleEngineer(Employee responsibleEngineer) {
        this.responsibleEngineer = responsibleEngineer;
    }

    /**
     * Get the budget data.
     *
     * @return the budget data
     */
    public BudgetData getBudgetData() {
        return budgetData;
    }

    /**
     * Set the budget data.
     *
     * @param budgetData the budget data
     */
    public void setBudgetData(BudgetData budgetData) {
        this.budgetData = budgetData;
    }

    /**
     * Get the report person day.
     *
     * @return the report person day
     */
    public PersonDay getReportPersonDay() {
        return reportPersonDay;
    }

    /**
     * Check if the report week is the current week.
     * @return boolean
     */
    public boolean isCurrentWeek() {
        return currentWeek;
    }

    /**
     * Set the current week.
     * @param currentWeek the week
     */
    public void setCurrentWeek(boolean currentWeek) {
        this.currentWeek = currentWeek;
    }


}
