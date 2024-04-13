package ca.bcit.infosys.snowsoftware.bean.report;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serial;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.bean.project.LabourGradeRatesData;
import ca.bcit.infosys.snowsoftware.bean.project.WorkPackageData;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;

/**
 * MonthlyReport backing bean to perform operations on the monthly report.
 *
 * @author Anh Nguyen, Buck Sin
 * @version 1.0
 */
@Named("MonthlyReport")
@SessionScoped
public class MonthlyReport implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    
    /** Constant for the number 4.    */
    private static final int FOUR = 4;
    
    /** Constant for the number 5.    */
    private static final int FIVE = 5;
    
    /** Constant for the number 7.    */
    private static final int SEVEN = 7;
    
    /** Constant for the number 8.    */
    private static final int EIGHT = 8;
    
    /** Constant for the number 10.    */
    private static final int TEN = 10;
    
    /** Constant for the number 3.    */
    private static final int THREE = 3;

    /** Constant for the number 14.    */
    private static final int ONEHUNDRED = 100;

    /**
     * ArrayList of LocalDates representing the periods for the report.
    */
    private List<LocalDate> reportPeriods = new ArrayList<>();
    
    /**
     * Date time format.
     */
    private DateTimeFormatter dateFormatter;
    
    /** The selected project ID in the report form. */
    private String selectedProjectId;
    
    /** The selected reporting period in the report form. */
    private String selectedEndDate;
    
    /** Entity manager to retrieve timesheets rows. */
    @Inject
    private TimesheetRowEntityManager tsrEntityManager;
    
    /** Entity manager to retrieve projects. */
    @Inject
    private ProjectEntityManager projectEntityManager;
    
    /** Entity manager to retrieve work packages. */
    @Inject
    private WorkPackageEntityManager workPackageEntityManager;
    
    /** WorkPackage data class utility. */
    @Inject
    private WorkPackageData wpData;
    
    /** LaboutGradeRatesData data class utility. */
    @Inject
    private LabourGradeRatesData lgrData;
    
    /** Stores the data in the header.   */
    private Map<String, String> headerData;
    
    /** Stores the data in the table.   */
    private ArrayList<Map<String, String>> tableData;

    
    /**
     * Retrieves the list of valid timesheet end dates associated with 
     * the selected project. Dates become options for user to select.
     */
    public void onProjectSelection() {
        
        reportPeriods = new ArrayList<>();
        
        if (selectedProjectId == null) {
            return;
        }
        
        Project selectedProject = projectEntityManager.find(selectedProjectId);
        
        LocalDate currentDate = LocalDate.now();
        LocalDate startDate = selectedProject.getCreatedDate().minusMonths(1);
        LocalDate endDate = currentDate.plusMonths(1);
        
        LocalDate lastFridayOfMonth = startDate.
                with(TemporalAdjusters.lastInMonth(DayOfWeek.FRIDAY));
        while (lastFridayOfMonth.isBefore(endDate) 
                || lastFridayOfMonth.isEqual(endDate)) {
            reportPeriods.add(lastFridayOfMonth);
            lastFridayOfMonth = lastFridayOfMonth.plusMonths(1).
                  with(TemporalAdjusters.lastInMonth(DayOfWeek.FRIDAY));      
        }
        Collections.reverse(reportPeriods);
        
        try {
            this.refreshPage();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Generates the monthly report data.
     */
    public void generateReport() {
        
        this.setHeaderData();
        
        this.setTableData();

        
        try {
            this.refreshPage();
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
    
    /**
     * Sets the data to be displayed in the report header.
     */
    public void setHeaderData() {
        
        if (selectedProjectId == null) {
            return;
        }
        
        Project selectedProject = projectEntityManager.find(selectedProjectId);
        
        int year = Integer.
                parseInt(selectedEndDate.substring(0, FOUR), TEN);
        int month = Integer.
                parseInt(selectedEndDate.substring(FIVE, SEVEN), TEN);
        int day = Integer.
                parseInt(selectedEndDate.substring(EIGHT, TEN), TEN);
        LocalDate endDate = LocalDate.of(year, month, day);
        LocalDate startDate = endDate.minusWeeks(THREE).with(DayOfWeek.MONDAY);
        
        this.headerData = new HashMap<String, String>();
        
        this.headerData.put("reportDate", LocalDate.now().toString());
        this.headerData.put("projectTitle", selectedProject.getProjectName());
        this.headerData.put("projectId", selectedProject.getProjectId());
        this.headerData.put("reportPeriod", 
                startDate.toString() + " - " + endDate.toString());
        
        return;
    }
    
    /**
     * Sets the data to be displayed in the report table.
     */
    public void setTableData() {
        this.tableData = new ArrayList<Map<String, String>>();
        
        List<WorkPackage> workPackages = workPackageEntityManager.
                getWorkPackagesInProject(
                    selectedProjectId, 0, Integer.MAX_VALUE);
        
        int year = Integer.
                parseInt(selectedEndDate.substring(0, FOUR), TEN);
        int month = Integer.
                parseInt(selectedEndDate.substring(FIVE, SEVEN), TEN);
        int day = Integer.
                parseInt(selectedEndDate.substring(EIGHT, TEN), TEN);
        LocalDate endDate = LocalDate.of(year, month, day).plusDays(1);
        LocalDate startDate = endDate.minusWeeks(FIVE);
        
        for (WorkPackage wp : workPackages) {
            
            //check if this wp is a leaf node. Only leaf nodes can be reported
            TimesheetRow[] tsr = tsrEntityManager.
                    findByWorkPackageId(wp.getWorkPackageId());
            if (tsr.length == 0) {
                continue;
            }
 
            //create new table row
            Map<String, String> row = new HashMap<String, String>();
            row.put("workPackageId", wp.getWorkPackageId());
            
            // budget column
            if (wp.getBudget() != null) {
                float budgetPD = this.calculateTotalPD(wp.getBudget());
                row.put("budgetPD", String.format("%.2f", budgetPD));
                String budgetDL = lgrData.
                        getDollarAmountString(wp.getBudget());
                row.put("budgetDL", budgetDL);
            } else {
                row.put("budgetPD", "None");
                row.put("budgetDL", "None");
            }
            
            // initial estimate column
            if (wp.getInitialEstimate() != null) {
                float initEstimatePD = 
                        this.calculateTotalPD(wp.getInitialEstimate());
                row.put("initEstimatePD", String.format(
                    "%.2f", initEstimatePD));
                String initEstimateDL = lgrData.
                        getDollarAmountString(wp.getInitialEstimate());
                row.put("initEstimateDL", initEstimateDL);
            } else {
                row.put("initEstimatePD", "None");
                row.put("initEstimateDL", "None");
            }
            
            // actual effort to selected end date
            PersonDay actualEffort = wpData.calculateExpense(wp, endDate);
            float actualEffortPD = this.calculateTotalPD(actualEffort);
            row.put("actualEffortPD", String.format("%.2f", actualEffortPD));
            String actualEffortDL = lgrData.getDollarAmountString(actualEffort);
            row.put("actualEffortDL", actualEffortDL);

            // estimate at completion, variance, and completion
            row.put("estimateToCompPD", "None");
            row.put("estimateToCompDL", "None");
            row.put("variance", "Estimate or budget not provided.");
            row.put("completion", "Estimate not provided.");
            
            List<PersonDay> estimates = wp.getEstimates();
            
            if (estimates != null && !estimates.isEmpty()) {
                PersonDay latestEstimate = null;
                for (PersonDay est : estimates) {

                    if (est.getCreatedDate().isBefore(endDate) 
                            &&  est.getCreatedDate().isAfter(startDate)) {
                        if (latestEstimate == null) {
                            latestEstimate = est;
                        } else {
                            if (est.getCreatedDate().
                                    isAfter(latestEstimate.getCreatedDate())) {
                                latestEstimate = est;
                            }
                        }
                    }
                }
                if (latestEstimate != null) {
                    float latestEstimatePD = this.calculateTotalPD(
                            latestEstimate);
                    float estimateToCompPD = actualEffortPD + latestEstimatePD;
                    row.put("estimateToCompPD", String.
                            format("%.2f", estimateToCompPD));
                    
                    float latestEstimateDL = lgrData.getDollarAmount(
                            latestEstimate).floatValue();
                    float actualEffortFL = lgrData.getDollarAmount(
                            actualEffort).floatValue();
                    float estimateToCompDL =  +actualEffortFL 
                            + latestEstimateDL;
                    row.put("estimateToCompDL", String.
                            format("%.2f", estimateToCompDL));
                    
                    if (wp.getBudget() != null) {
                        float budgetDL = lgrData.getDollarAmount(wp.
                                getBudget()).floatValue();
                        float variance = ONEHUNDRED * (
                            estimateToCompDL - budgetDL) 
                                / budgetDL;
                        row.put("variance", String.format("%.1f", variance));
                    } else {
                        row.put("variance", "No budget provided.");
                    }
                    float actualDL = lgrData.getDollarAmount(actualEffort).
                            floatValue();
                    float completion = ONEHUNDRED * actualDL / estimateToCompDL;
                    row.put("completion", String.format("%.1f", completion));
                }
            }
            
            this.tableData.add(row);
            
        }
    }
    
    /**
     * Calculates the total person days in a budget or estimate.
     * 
     * @param pd - the personDay object representing a budget or estimate.
     * @return total - the total value of effort in person-days
     */
    public float calculateTotalPD(PersonDay pd) {
        float total = 0;
        total += pd.getDSPersonDays();
        total += pd.getJSPersonDays();
        total += pd.getP1PersonDays();
        total += pd.getP2PersonDays();
        total += pd.getP3PersonDays();
        total += pd.getP4PersonDays();
        total += pd.getP5PersonDays();
        total += pd.getP6PersonDays();
        
        return total;
    }
    
    
    /**
     * Forces a refresh of the page to update components.
     * @throws IOException - exception.
     */
    public void refreshPage() throws IOException {
        ExternalContext externalContext = FacesContext.getCurrentInstance().
            getExternalContext();
        externalContext.redirect(externalContext.getRequestContextPath() 
            + externalContext.getRequestServletPath());
    }
    
    /**
     * Getter for reportPeriods ArrayList.
     *
     * @return reportPeriods - the ArrayList of report periods.
     */
    public List<LocalDate> getReportPeriods() {
        return this.reportPeriods;
    }

    /**
     * Setter for reportPeriods ArrayList.
     *
     * @param reportPeriods ArrayList of LocalDates
     */
    public void setReportPeriods(List<LocalDate> reportPeriods) {
        this.reportPeriods = reportPeriods;
    }

    /**
     * Formats the given LocalDate period into a string representation.
     *
     * @param period the LocalDate period to format
     * @return the formatted string representation of the period
     */
    public String formatPeriod(LocalDate period) {
        return dateFormatter.format(period);
    }
    
    /**
     * Getter for selectedProjectId.
     * 
     * @return selectedProjectId - the project id selected.
     */
    public String getSelectedProjectId() {
        return selectedProjectId;
    }
    
    /**
     * Setter for selectedProjectId.
     * 
     * @param selectedProjectId - the project id to select.
     */
    public void setSelectedProjectId(String selectedProjectId) {
        this.selectedProjectId = selectedProjectId;
    }
    
    /**
     * Getter for the selected end date.
     * 
     * @return selectedEndDate - the end date selected.
     */
    public String getSelectedEndDate() {
        return selectedEndDate;
    }
    
    /**
     * Setter for the selected end date.
     * 
     * @param selectedEndDate - the end date to select.
     */
    public void setSelectedEndDate(String selectedEndDate) {
        this.selectedEndDate = selectedEndDate;
    }
    
    /**
     * Getter for the headerData.
     * 
     * @return headerData - the data to be displayed in header
     */
    public Map<String, String> getHeaderData() {
        return headerData;
    }

    /**
     * Setter for the headerData.
     * 
     * @param headerData - the map of header data to be set
     */
    public void setHeaderData(Map<String, String> headerData) {
        this.headerData = headerData;
    }

    /**
     * Getter for the tableData.
     * 
     * @return the map of the tableData to be displayed.
     */
    public ArrayList<Map<String, String>> getTableData() {
        return tableData;
    }
    
    /**
     * Setter for the tableData.
     * 
     * @param tableData - the map of the table data to be set.
     */
    public void setTableData(ArrayList<Map<String, String>> tableData) {
        this.tableData = tableData;
    }

}
