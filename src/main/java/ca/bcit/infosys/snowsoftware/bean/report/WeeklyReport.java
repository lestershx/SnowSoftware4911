package ca.bcit.infosys.snowsoftware.bean.report;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;

/**
 * WeeklyReport backing bean to perform operations on the weekly report.
 *
 * @author Lester Shun, Buck Sin
 * @version 1.0
 */
@Named("WeeklyReport")
@SessionScoped
public class WeeklyReport implements Serializable {
    
    /** Constant for the number of hours in a workday.    */
    private static final float HOURS_IN_DAY = 8.0f;
    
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
    
    /** Constant for the number 14.    */
    private static final int FOURTEEN = 14;
    
    @Serial
    private static final long serialVersionUID = 1L;

    /** The amount of weekly periods the report will generate as an int.*/
    private final int periodCount = 15;

    /** ArrayList of LocalDates representing the periods for the report.*/
    private List<LocalDate> reportPeriods = new ArrayList<LocalDate>();
    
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
    
    /** The data that will be displayed in the report table. */
    private ArrayList<Map<String, Object>> tableData;
    
    /** The data displayed in the report header. */
    private Map<String, String> headerData;

    /**
     * Retrieves the list of valid timesheet end dates associated with 
     * the selected project. Dates become options for user to select.
     */
    public void onProjectSelection() {
        reportPeriods = new ArrayList<LocalDate>();
        TimesheetRow[] rows = tsrEntityManager.
                findByProjectId(selectedProjectId);
        
        HashSet<String> endDates = new HashSet<String>(); 
        
        for (int i = 0; i < rows.length; i++) {
            LocalDate date = rows[i].getTimesheet().getEndDate();
            String dateString = date.toString();
            if (!endDates.contains(dateString)) {
                endDates.add(dateString);
                reportPeriods.add(date);
            }
        }
        
        try {
            this.refreshPage();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Generates the table and header data for the weekly report.
     * 
     */
    public void generateReport() {
        System.out.println(this.selectedProjectId);
        System.out.println(this.selectedEndDate.toString());
        if (this.selectedProjectId == null || this.selectedEndDate == null) {
            return;
        }
        
        //set header data
        this.setHeaderData();

        //set table data
        this.setTableData();

        try {
            this.refreshPage();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return;
    }
    
    /**
     * Helper method to generate the data shown in the report header.
     */
    public void setHeaderData() {
        //reset header
        this.headerData = new HashMap<String, String>();

        Project currentProject = projectEntityManager.find(selectedProjectId);
        this.headerData.put("projectId", currentProject.getProjectId());
        this.headerData.put("projectTitle", currentProject.getProjectName());
        this.headerData.put("projectManager", currentProject.getCreatedBy());
        this.headerData.put("endDate", selectedEndDate);
        
        int year = Integer.
                parseInt(selectedEndDate.substring(0, FOUR), TEN);
        int month = Integer.
                parseInt(selectedEndDate.substring(FIVE, SEVEN), TEN);
        int day = Integer.
                parseInt(selectedEndDate.substring(EIGHT, TEN), TEN);
        LocalDate startDate = LocalDate.of(year, month, day).minusDays(SEVEN);
        this.headerData.put("startDate", startDate.toString());
        this.headerData.put("currentDate", LocalDate.now().toString());
        return;
    }
    
    /**
     * Helper method to generate the data shown in the report table.
     */
    public void setTableData() {
        //reset tableData
        this.setTableData(new ArrayList<Map<String, Object>>());
        
        //gets the timsheet rows for this project
        TimesheetRow[] rows =
        tsrEntityManager.findByProjectId(this.selectedProjectId, 
                this.selectedEndDate);
        
        for (int i = 0; i < rows.length; i++) {
            //init new row
            Map<String, Object> tableRow = new HashMap<String, Object>();
            
            Employee tsEmployee = rows[i].getTimesheet().getEmployee();

            tableRow.put("workPackageId", rows[i].getWorkPackageId());
            tableRow.put("currentWeekCharges", 
            		String.format("%.2f", this.getTotalDays(rows[i])));
            tableRow.put("employeeId", "" + tsEmployee.getEmployeeId());
            tableRow.put("employeeName", tsEmployee.getFirstName() + " " 
                + tsEmployee.getLastName());
            
            TimesheetRow[] pastTSR = tsrEntityManager.
                    findByWorkPackageEmployeeId(rows[i].getWorkPackageId(), 
                    rows[i].getTimesheet().getEmployeeId());
            
            //calculate all-time total charges from this employee to this wp
            float totalCharges = 0;
            for (int j = 0; j < pastTSR.length; j++) {
                totalCharges += this.getTotalDays(pastTSR[j]);
            }
            
            tableRow.put("totalCharges", String.format("%.2f", totalCharges));
            
            if (pastTSR.length > 0) {
                tableRow.put("avgCharges", 
                        String.format("%.2f", totalCharges / pastTSR.length));
            } else {
                tableRow.put("avgCharges", "-");
            }
            
            //find the charges of the previous week and the week before
            int year = Integer.
                    parseInt(selectedEndDate.substring(0, FOUR), TEN);
            int month = Integer.
                    parseInt(selectedEndDate.substring(FIVE, SEVEN), TEN);
            int day = Integer.
                    parseInt(selectedEndDate.substring(EIGHT, TEN), TEN);
            LocalDate endDate = LocalDate.of(year, month, day);
            LocalDate prevWeek = endDate.minusDays(SEVEN);
            LocalDate prev2Week = endDate.minusDays(FOURTEEN);
            
            TimesheetRow prevWeekTSR = null;
            TimesheetRow prev2WeekTSR = null;
            for (int k = 0; k < pastTSR.length; k++) {
                LocalDate pastTSEndDate = pastTSR[k].
                        getTimesheet().getEndDate();
                if (pastTSEndDate.compareTo(prevWeek) == 0) {
                    prevWeekTSR = pastTSR[k];
                }
                if (pastTSEndDate.compareTo(prev2Week) == 0) {
                    prev2WeekTSR = pastTSR[k];
                }
            }
            if (prevWeekTSR != null) {
                tableRow.put("prevWeekCharges", 
                        String.format("%.2f", this.getTotalDays(prevWeekTSR)));
            } else {
                tableRow.put("prevWeekCharges", "None");
            }
            
            if (prev2WeekTSR != null) {
                tableRow.put("prev2WeekCharges", String.
                		format("%.2f", this.getTotalDays(prev2WeekTSR)));
            } else {
                tableRow.put("prev2WeekCharges", "None");
            }
            
            //finalize the data row and add it to table
            this.tableData.add(tableRow);
        }
    }
    
    /**
     * Calculates the total Person-days charged in a given timesheetrow.
     * 
     * @param tsr - timesheet row to retrieve values from.
     * @return the total charged time in workdays.
     */
    public float getTotalDays(TimesheetRow tsr) {
        float total = 0;
        total += tsr.getMonHours();
        total += tsr.getTueHours();
        total += tsr.getWedHours();
        total += tsr.getThuHours();
        total += tsr.getFriHours();
        total += tsr.getSatHours();
        total += tsr.getSunHours();
        return total / HOURS_IN_DAY;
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
     * Setter for reportPeriods ArrayList.
     *
     * @param reportPeriods ArrayList of LocalDates
     */
    public void setReportPeriods(List<LocalDate> reportPeriods) {
        this.reportPeriods = reportPeriods;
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
     * Getter for the table data.
     * 
     * @return tableData - the generated table data.
     */
    public ArrayList<Map<String, Object>> getTableData() {
        return tableData;
    }
    
    /**
     * Setter for the table data.
     * 
     * @param tableData - the table data to displayed.
     */
    public void setTableData(ArrayList<Map<String, Object>> tableData) {
        this.tableData = tableData;
    }
    
    /**
     * Getter for the header data.
     * 
     * @return headerData - the generated header data.
     */
    public Map<String, String> getHeaderData() {
        return headerData;
    }
    
    /**
     * Setter for the header data.
     * 
     * @param headerData - the header data to be displayed.
     */
    public void setHeaderData(Map<String, String> headerData) {
        this.headerData = headerData;
    }
}


