package ca.bcit.infosys.snowsoftware.bean.timesheet;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.publickey.PublicKeyInfoEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.electronicsignature.KeyManagementSystem;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.EditableTimesheetRow;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage.WorkPackageStatus;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;

import java.io.Serial;
import java.io.Serializable;
import java.security.PrivateKey;
import java.sql.Time;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import static ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet.ApprovalStatus.DENIED;

/**
 * The TimesheetData class represents the data related to Timesheets.
 * It provides methods to manage timesheet data, such as adding, editing,
 * and saving Timesheets.
 *
 * @author Amedeo Romano, Stanley Chow, Betty Nguyen
 * @version 2.0
 */
@Named("TimesheetData")
@SessionScoped
public class TimesheetData implements Serializable {

    /**
     * Conversion factor for an Employee's flexDays and vacationDays to a
     * TimesheetRow's logged flexHours and vacationHours. A full work day is
     * defined as 8 hours (e.g., 3 flexDays = 24 hours).
     */
    public static final float DAYS_TO_HOURS = 8.0f;

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * A map to hold the status labels for a timesheet.
     */
    private static Map<String, Timesheet.ApprovalStatus> statusItems;

    static {
        statusItems = new LinkedHashMap<>();
        statusItems.put("Tentative", Timesheet.ApprovalStatus.TENTATIVE);
        statusItems.put("Approved", Timesheet.ApprovalStatus.APPROVED);
        statusItems.put("Denied", DENIED);
    }

    /**
     * Represents the number of hours in a day.
     */
    private static final float HOURS_IN_DAY = 24.00f;

    /**
     * The timesheetEntityManager variable is an instance of the
     * TimesheetEntityManager class. It is used to manage timesheet data,
     * such as adding, editing, deleting, and saving Timesheets.
     */
    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    /**
     * The employeeEntityManager variable is an instance of the
     * EmployeeEntityManager class. It is used to get the employee
     * owning the timesheet.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * The workPackageEntityManager variable is an instance of the
     * WorkPackageEntityManager class. It is used to manage workPackage data,
     * such as adding, editing, deleting, and saving workPackages.
     */
    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /**
     * The timesheetRowEntityManager variable is an instance of the
     * TimesheetRowEntityManager class. It is used to manage timesheetRow data,
     * such as adding, editing, deleting, and saving TimesheetRows.
     */
    @Inject
    private TimesheetRowEntityManager timesheetRowEntityManager;

    /**
     * Manages the persistence of PublicKeyInfo entities.
     */
    @Inject
    private PublicKeyInfoEntityManager publicKeyInfoEntityManager;

    /**
     * Class variable representing an instance of a Key Management System.
     */
    @Inject
    private KeyManagementSystem keyManagementSystem;

    /**
     * EmployeeData used to get the current employee
     * who is logged into the system.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * The timesheetList variable holds instances of the Timesheet class.
     */
    private List<Timesheet> timesheetList;

    /**
     * The currentTimesheet variable represents the currently selected
     * Timesheet.
     */
    private Timesheet currentTimesheet;

    /**
     * TimesheetRows belonging to the currentTimesheet that are in the process
     * of being edited by the employee.
     */
    private List<EditableTimesheetRow> editableTimesheetRows;

    /**
     * Determines whether the currentTimesheet can be edited. Default to false.
     */
    private boolean editMode;

    /**
     * Determines whether the currentTimesheet is readonly or editable depending
     * on ownership of the Timesheet.
     */
    private boolean isTimesheetOwner;

    /**
     * The current active filter tab for filtering time sheets.
     */
    private int activeIndex;

    /**
     * The selected filter tab for filtering time sheets by status.
     */
    private String selectedTabOutcome = "ALL";

    /**
     * Number of rows to initialize to a Timesheet.
     */
    private final int initialRows = 5;

    /**
     * The default timesheet status for a new timesheet.
     */
    private Timesheet.ApprovalStatus status =
        Timesheet.ApprovalStatus.TENTATIVE;

    /**
     * A private variable that represents a passphrase.
     */
    private String passphrase;

    /**
     * Flag for is a user currently has
     * timesheets with denied status.
     */
    private boolean hasCurrentDeniedTimesheets;

    /**
     Initializes if an employee currently has denied timesheets.
     */
    @PostConstruct
    public void init() {
        checkForDeniedTimesheets();
    }

    /**
     * Renders passphrase.
     *
     * @return renders passphrase UI if timesheet status is not approved
     */
    public boolean checkApproval() {
        if (currentTimesheet.getApprovalStatus().equals(Timesheet.ApprovalStatus.APPROVED)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retrieve the passphrase.
     *
     * @return The passphrase.
     */
    public String getPassphrase() {
        return passphrase;
    }

    /**
     * Sets the passphrase for authentication.
     *
     * @param passphrase The passphrase to set for authentication.
     */
    public void setPassphrase(String passphrase) {
        this.passphrase = passphrase;
    }

    /**
     * Switches the edit mode for the currentTimesheet.
     */
    public void toggleEditMode() {
        editMode = !editMode;
    }

    /**
     * Getter for the editMode.
     *
     * @return editMode
     */
    public boolean isEditMode() {
        return editMode;
    }

    /**
     * Setter for the editMode.
     *
     * @param mode to set
     * @return string for navigation
     */
    public String setEditMode(boolean mode) {
        this.editMode = mode;
        return "timesheet?faces-redirect=true";
    }

    /**
     * Getter for the isTimesheetOwner value.
     *
     * @return isTimesheetOwner
     */
    public boolean isTimesheetOwner() {
        return isTimesheetOwner;
    }

    /**
     * Setter for the isTimesheetOwner value.
     *
     * @param timesheetOwner the timesheetOwner to be set
     */
    public void setTimesheetOwner(boolean timesheetOwner) {
        isTimesheetOwner = timesheetOwner;
    }

    /**
     * Creates a new instance of currentTimesheet and returns a navigation
     * string. This method is called when an employee clicks "Create Timesheet".
     * Functionality for persisting the currentTimesheet is in submit().
     *
     * @param employee that owns the Timesheet
     * @return A string to navigate to the createTimesheet.xhtml page
     */
    public String addTimesheet(Employee employee) {
        currentTimesheet = new Timesheet();
        currentTimesheet.setEmployee(employee);
        currentTimesheet.setEmployeeId(employee.getEmployeeId());

        // persist to db
        timesheetEntityManager.persist(currentTimesheet);

        editableTimesheetRows = new ArrayList<>();

        for (int i = 0; i < initialRows; i++) {
            addNewRow();
        }

        return "timesheet?faces-redirect=true";
    }

    /**
     * Creates a new instance of editableTimesheetRows and returns a navigation
     * string. This method is called when an employee clicks "Edit Timesheet".
     * Functionality for persisting the edited Timesheet is in save().
     *
     * @param timesheet to edit
     */
    @Transactional
    public void editTimesheet(Timesheet timesheet) {
        TimesheetRow[] rows = timesheetRowEntityManager.
            findById(timesheet.getTimesheetId());

        // Creates new instance of editableTimesheetRows and adds wrapper class
        editableTimesheetRows = new ArrayList<>();

        for (TimesheetRow row : rows) {
            editableTimesheetRows.add(new EditableTimesheetRow(row));
        }
    }

    /**
     * Renders the view of the details of timesheet selected.
     *
     * @param timesheet the selected timesheet
     * @return the timesheet view that shows details of that timesheet
     */
    public String viewTimesheet(Timesheet timesheet) {
        currentTimesheet = timesheet;
        editTimesheet(timesheet);
        if (timesheet.getEmployeeId() != employeeData.
            getCurrentEmployee().getEmployeeId()) {
            setTimesheetOwner(false);
        } else {
            setTimesheetOwner(true);
        }
        return "timesheet?faces-redirect=true";
    }

    /**
     * Saves the given timesheet.
     *
     * @param timesheet The timesheet to be saved.
     * @return A string indicating the result of the save operation.
     */
    @Transactional
    public String save(Timesheet timesheet) throws Exception {

        // Unwraps all EditableTimesheetRows into a temp list of TimesheetRows
        List<TimesheetRow> temp = new ArrayList<>();
        for (EditableTimesheetRow row : editableTimesheetRows) {
            temp.add(row.getTimesheetRow());
        }

        // Calls helper method to validate
        if (validateInputs() == null) {
            return null;
        }

        float newSum = 0;
        for (EditableTimesheetRow eRow : editableTimesheetRows) {
            newSum += eRow.getTimesheetRow().calculateRowTotalHours();
        }

        currentTimesheet.setTotalHours(newSum);
        currentTimesheet.setVersionId(currentTimesheet.getVersionId() + 1);

        currentTimesheet.setFlextime(currentTimesheet.
            calculateFlexHours(calculateEditableRowsTotalHours()));
        currentTimesheet.setModifiedDate(LocalDate.now());


        timesheetEntityManager.merge(currentTimesheet);
        // Merges and refreshes the rows
        for (TimesheetRow row : temp) {
            timesheetRowEntityManager.merge(row);
        }

        timesheetEntityManager.getEntityManager().flush();
        initializeList(currentTimesheet.getEmployeeId());
        refreshList();
        refreshRows();

        // After saving, switches back to not editable
        editMode = false;
        return "timesheetList?faces-redirect=true";
    }

    /**
     * Submits a timesheet for approval.
     *
     * @param timesheet The timesheet to be submitted.
     * @return A string indicating the result of the submission. If
     *      successful, returns a navigation string to redirect to the timesheet
     *      list page. If there is an error, returns null
     *      and displays an error message.
     */
    public String submitTimesheetForApproval(Timesheet timesheet) {
        String encryptedPrivateKeyBase64 =
            employeeData.getCurrentEmployee().getEncryptedPrivateKey();
        String enteredPassphrase = this.getPassphrase();

        String saltBase64 = employeeData.getCurrentEmployee().getSalt();

        try {
            PrivateKey privateKey =
                keyManagementSystem.decryptPrivateKey(encryptedPrivateKeyBase64, enteredPassphrase, saltBase64);

            String signature = keyManagementSystem.signTimesheet(timesheet,
                privateKey);

            timesheet.setElectronicSignature(signature);

            // Set the approval status before the merge
            timesheet.setApprovalStatus(Timesheet.ApprovalStatus.TENTATIVE);

            // Perform a single merge operation after all changes
            timesheetEntityManager.merge(timesheet);

        } catch (Exception e) {
            FacesContext context = FacesContext.getCurrentInstance();
            ResourceBundle bundle = ResourceBundle.getBundle("messages",
                context.getViewRoot().getLocale());
            String errorMessage = bundle.getString("privateKeyDecryptionError");
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                    errorMessage));

            System.out.println("Error: Timesheet not submitted for approval.");

            // Stay on the same page to show the error message
            return null;
        }

        System.out.println("Timesheet submitted for approval.");

        // For security reasons, null the passphrase after it is used because
        // this bean is a SessionScoped bean
        this.setPassphrase(null);

        checkForDeniedTimesheets();

        return "timesheetList?faces-redirect=true";
    }

    /**
     * Helper method to validate Timesheet inputs before persisting to database.
     *
     * @return validated if checks pass, null otherwise
     */
    private String validateInputs() {
        FacesContext context = FacesContext.getCurrentInstance();

        if (currentTimesheet.getEndDate().getDayOfWeek() != DayOfWeek.FRIDAY) {
            context.addMessage("date", new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Timesheet end date must be Friday.",
                null)
            );
            return null;
        }

        // EM retrieves all Timesheets belonging to this employee
        Timesheet[] timesheets = timesheetEntityManager.getAll(
            currentTimesheet.getEmployeeId()
        );

        /*
        Check to ensure that the edits to the Timesheet do not introduce a
        duplicate end date compared to all other Timesheets owned by this
        employee.
         */
        for (Timesheet t : timesheets) {
            if ((t.getEndDate().
                equals(this.currentTimesheet.getEndDate())
                && (t.getTimesheetId()
                != currentTimesheet.getTimesheetId()))
            ) {
                context.addMessage("date", new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Timesheet with end date already exists",
                    null)
                );
                return null;
            }
        }

        // Validates that dropdown select wp belongs to its parent project
        List<TimesheetRow> temp = new ArrayList<>();
        for (EditableTimesheetRow eRow : editableTimesheetRows) {
            temp.add(eRow.getTimesheetRow());
        }

        for (TimesheetRow row : temp) {
            WorkPackage wp = workPackageEntityManager.
                find(row.getWorkPackageId());

            if (wp.getWpStatus() == WorkPackageStatus.CLOSED) {
                context.addMessage("wp", new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Selected work package is closed",
                    null)
                );
                return null;
            }

            if (!row.getProjectId().equals(wp.getProjectId())) {

                context.addMessage("wp", new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Selected work package does not belong to the"
                        + " selected project",
                    null)
                );
                return null;
            }
        }

        /*
        A timesheet can only have overtime hours if the total hours worked
        is greater than 40.
        */
        if (currentTimesheet.getOvertime() > 0.0f
            && calculateEditableRowsTotalHours() <= Timesheet.
            MAX_REGULAR_HOURS) {
            context.addMessage("overtime", new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "You must work over 40 hours in a week to log"
                    + " overtime hours",
                null)
            );
            return null;
        }

        /*
        Ensures that the upper bound for overtime hours inputted is always
        less than (totalHours - 40).
         */
        if (currentTimesheet.getOvertime() > 0.0f
            && (calculateEditableRowsTotalHours() - currentTimesheet.
            getOvertime()) < Timesheet.MAX_REGULAR_HOURS) {
            context.addMessage("overtime", new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "If you are working "
                    + calculateEditableRowsTotalHours() + " hours, "
                    + "the maximum "
                    + "overtime hours you can input is "
                    + (calculateEditableRowsTotalHours()
                    - Timesheet.MAX_REGULAR_HOURS),
                null)
            );
            return null;
        }


        if (!validateTimeOff()) {
            return null;
        }

        return "validated";


    }

    /**
     * Helper to Validate that FLEX/VACN hours spent in this Timesheet do not
     * exceed accrued amount in the Employee's bank.
     * @return true if validation passes, false otherwise
     */
    private boolean validateTimeOff() {

        FacesContext context = FacesContext.getCurrentInstance();
        float totalFlex = 0.0f;
        float totalVacn = 0.0f;
        for (EditableTimesheetRow eRow : editableTimesheetRows) {
            if (eRow.getTimesheetRow().getWorkPackageId().equals("FLEX")) {
                totalFlex += eRow.getTimesheetRow().calculateRowTotalHours();
            }
            if (eRow.getTimesheetRow().getWorkPackageId().equals("VACN")) {
                totalVacn += eRow.getTimesheetRow().calculateRowTotalHours();
            }
        }

        float flexDaysToHours = currentTimesheet.getEmployee().
            getFlexDays() * DAYS_TO_HOURS;
        if (totalFlex > flexDaysToHours) {
            context.addMessage("flexDays", new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "The inputted spent amount of FLEX hours ("
                    + totalFlex + ") cannot exceed your total accrued FLEX "
                    + "hours (" + flexDaysToHours + ")",
                null)
            );
            return false;
        }

        float vacnDaysToHours = currentTimesheet.getEmployee().
            getVacationDays() * DAYS_TO_HOURS;
        if (totalVacn > vacnDaysToHours) {
            context.addMessage("vacnDays", new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "The inputted spent amount of VACN hours ("
                    + totalVacn + ") cannot exceed your total accrued VACN "
                    + "hours (" + vacnDaysToHours + ")",
                null)
            );
            return false;
        }

        // WIP, subtracting hours should be executed on approval, not submit
//        Employee e = employeeEntityManager.find(currentTimesheet.
//            getEmployeeId());
//        e.setFlexDays(e.getFlexDays() - totalFlex / DAYS_TO_HOURS);
//        e.setVacationDays(e.getVacationDays() - totalVacn / DAYS_TO_HOURS);
//        employeeEntityManager.merge(e);

        return true;
    }

    /**
     * Refreshes the list of Timesheets.
     *
     * The refreshList method updates the timesheetList field by retrieving
     * the latest Timesheets from the TimesheetEntityManager. It is called when
     * the list of Timesheets needs to be refreshed, such as after adding or
     * editing a timesheet.
     */
    public void refreshList() {
        int id = currentTimesheet.getEmployee().getEmployeeId();

        Timesheet[] timesheets = timesheetEntityManager.getAll(id);
        timesheetList = new ArrayList<>();

        timesheetList.addAll(Arrays.asList(timesheets));
    }

    /**
     * Refreshes the list of EditableTimesheetRows.
     *
     * The refreshRows method updates the editableTimesheetRows field by
     * retrieving the latest TimesheetsRows from the TimesheetRowEntityManager.
     * It is called when prior to rendering the edit Timesheet view, and
     * converts all TimesheetRows into EditableTimesheetRows so that they can
     * be edited in place simultaneously.
     */
    public void refreshRows() {
        TimesheetRow[] timesheetRows = timesheetRowEntityManager.findById(
            currentTimesheet.getTimesheetId());
        editableTimesheetRows = new ArrayList<>();

        /*
        For every row retrieved by the EM, created the Editable wrapper class,
        and it to the list of EditableTimesheetRows.
         */
        for (TimesheetRow row : timesheetRows) {
            editableTimesheetRows.add(new EditableTimesheetRow(row));
        }
    }

    /**
     * Retrieves the list of timesheets.
     *
     * @return The list of timesheets
     */
    public List<Timesheet> getTimesheetList() {
        return timesheetList;
    }

    /**
     * Sets the list of timesheets.
     *
     * @param timesheetList The new list of timesheets
     */
    public void setTimesheetList(List<Timesheet> timesheetList) {
        this.timesheetList = timesheetList;
    }

    /**
     * Retrieves the currently selected timesheet.
     *
     * @return The currently selected timesheet.
     */
    public Timesheet getCurrentTimesheet() {
        return currentTimesheet;
    }

    /**
     * Set the current timesheet.
     * <p>
     * This method sets the currently selected timesheet to the provided
     * Timesheet.
     *
     * @param currentTimesheet The new current timesheet
     */
    public void setCurrentTimesheet(Timesheet currentTimesheet) {
        this.currentTimesheet = currentTimesheet;
    }

    /**
     * Get the editableTimesheetRows belonging to the current Timesheet.
     *
     * @return editableTimesheetRows
     */
    public List<EditableTimesheetRow> getEditableTimesheetRows() {
        return editableTimesheetRows;
    }

    /**
     * Set the editableTimesheetRows belonging to the current Timesheet.
     *
     * @param editableTimesheetRows to set
     */
    public void setEditableTimesheetRows(
        List<EditableTimesheetRow> editableTimesheetRows) {
        this.editableTimesheetRows = editableTimesheetRows;
    }

    /**
     * Initializes list of Timesheets belonging to an employee.
     *
     * @param id of the employee
     */
    public void initializeList(int id) {
        Timesheet[] timesheets = timesheetEntityManager.getAll(id);
        timesheetList = new ArrayList<>();

        for (Timesheet timesheet : timesheets) {
            timesheetList.add(timesheet);
        }
    }

    /**
     * Adds a new editable timesheet row to the timesheet data table
     * while in edit mode.
     */
    public void addNewRow() {
        TimesheetRow row = new TimesheetRow(currentTimesheet);
        editableTimesheetRows.add(new EditableTimesheetRow(row));
    }

    /**
     * Deletes a Timesheet.
     *
     * @param timesheet to delete
     * @return navigation string
     */
    public String deleteTimesheet(Timesheet timesheet) {
        timesheetList.remove(timesheet);
        timesheetEntityManager.remove(timesheet);

        return "timesheetList?faces-redirect=true";
    }

    /**
     * Deletes a row in the process of editing a timesheet.
     *
     * @param row to delete
     * @return navigation string
     */
    public String deleteEditableRow(EditableTimesheetRow row) {
        if (row.getTimesheetRow().getProjectId() == null
            || row.getTimesheetRow().getWorkPackageId() == null) {
            editableTimesheetRows.remove(row);
        } else {

            /*
            Checks that the row is in the persistence context before calling
            remove()
             */
            if (timesheetRowEntityManager.find(row.getTimesheetRow().
                getTimesheetRowId()) != null) {
                timesheetRowEntityManager.remove(row.getTimesheetRow());
            }

            currentTimesheet.getTimesheetRows().remove(row.getTimesheetRow());
            editableTimesheetRows.remove(row);
        }
        return "timesheet?faces-redirect=true";
    }

    /**
     * Gets the list of all time sheets by filter of status
     * in the database that belong to the Employee who is logged in.
     *
     * @param selectedTab the selected filter tab
     * @param i           the current active index
     */
    public void filterTimesheetList(String selectedTab, int i) {
        setActiveIndex(i);
        this.selectedTabOutcome = selectedTab;
        timesheetList.clear();
        timesheetList = timesheetEntityManager.
            getTimesheetsByStatus(selectedTabOutcome,
                employeeData.getCurrentEmployee().getEmployeeId());
    }

    /**
     * Getter for hasCurrentDeniedTimesheets.
     *
     * @return boolean as hasCurrentDeniedTimesheets
     */
    public boolean isHasCurrentDeniedTimesheets() {
        return hasCurrentDeniedTimesheets;
    }

    /**
     * Setter for hasCurrentDeniedTimesheets.
     *
     * @param deniedTimesheets as a boolean
     */
    public void setHasCurrentDeniedTimesheets(
        boolean deniedTimesheets) {
        this.hasCurrentDeniedTimesheets = deniedTimesheets;
    }

    /**
     * Checks if the employee currently has denied timesheets.
     */
    public void checkForDeniedTimesheets() {
        Timesheet[] deniedTimesheets = timesheetEntityManager.
            filterTimesheetsByStatus(DENIED,
                employeeData.getCurrentEmployee().
                    getEmployeeId());
        setHasCurrentDeniedTimesheets(
            deniedTimesheets != null && deniedTimesheets.length > 0);
    }


    /**
     * Gets the current active filter tab index.
     *
     * @return the active filter tab index
     */
    public int getActiveIndex() {
        return activeIndex;
    }

    /**
     * Sets the current active filter tab index.
     *
     * @param activeIndex to set
     */
    public void setActiveIndex(int activeIndex) {
        this.activeIndex = activeIndex;
    }

    /**
     * Helper method to calculate the totalHours across all
     * editableTimesheetRows belonging to the currentTimesheet. Refers
     * to rows in the process of being edited that have yet to be persisted
     * to the database.
     *
     * @return sum of hours in all editableTimesheetRows
     */
    private float calculateEditableRowsTotalHours() {
        float sum = 0;
        for (EditableTimesheetRow row : editableTimesheetRows) {
            sum += row.getTimesheetRow().calculateRowTotalHours();
        }
        return sum;
    }

    /**
     * Gets the owner of the timesheet.
     *
     * @param ts the selected timesheet
     * @return the employee that owns the timesheet
     */
    public Employee getTimesheetOwner(Timesheet ts) {
        return employeeEntityManager.find(ts.getEmployeeId());
    }

    /**
     * Checks if the current employee is the owner of the timesheet.
     *
     * @param ts the current timesheet
     * @return renders the timesheet approval button text depending on the
     *         current employee
     */
    public boolean checkTimesheetOwner(Timesheet ts) {
        if (employeeData.getCurrentEmployee().getEmployeeId() == getTimesheetOwner(ts).getEmployeeId()) {
            return true;
        } else {
            return false;
        }
    }
}
