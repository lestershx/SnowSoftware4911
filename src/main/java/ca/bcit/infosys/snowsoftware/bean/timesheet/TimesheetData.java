package ca.bcit.infosys.snowsoftware.bean.timesheet;

import ca.bcit.infosys.snowsoftware.access.publickey.PublicKeyInfoEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.electronicsignature.KeyManagementSystem;
import ca.bcit.infosys.snowsoftware.electronicsignature.PublicKeyUtils;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.EditableTimesheetRow;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;

import java.io.Serial;
import java.io.Serializable;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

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
        statusItems.put("Denied", Timesheet.ApprovalStatus.DENIED);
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
     * The timesheetRowEntityManager variable is an instance of the
     * TimesheetRowEntityManager class. It is used to manage timesheetRow data,
     * such as adding, editing, deleting, and saving TimesheetRows.
     */
    @Inject
    private TimesheetRowEntityManager timesheetRowEntityManager;

    @Inject
    private PublicKeyInfoEntityManager publicKeyInfoEntityManager;

    @Inject
    KeyManagementSystem keyManagementSystem;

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
     * @return A string to navigate to the editTimesheet.xhtml page
     */
    @Transactional
    public String editTimesheet(Timesheet timesheet) {

        currentTimesheet = timesheet;

        TimesheetRow[] rows = timesheetRowEntityManager.
            findById(timesheet.getTimesheetId());

        // Creates new instance of editableTimesheetRows and adds wrapper class
        editableTimesheetRows = new ArrayList<>();

        for (TimesheetRow row : rows) {
            editableTimesheetRows.add(new EditableTimesheetRow(row));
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

        // EM retrieves all Timesheets belonging to this employee
//        Timesheet[] timesheets = timesheetEntityManager.getAll(
//            currentTimesheet.getEmployeeId()
//        );

        /*
        Check to ensure that the edits to the Timesheet do not introduce a
        duplicate end date compared to all other Timesheets owned by this
        employee.
         */
//        for (Timesheet t : timesheets) {
//            if (t.getEndDate().
//                equals(this.currentTimesheet.getEndDate())
//            ) {
//                FacesContext context = FacesContext.getCurrentInstance();
//                context.addMessage("date", new FacesMessage(
//                    FacesMessage.SEVERITY_ERROR,
//                    "Timesheet with end date already exists",
//                    null)
//                );
//                return null;
//            }
//        }
        float newSum = 0;
        for (EditableTimesheetRow eRow : editableTimesheetRows) {
            newSum += eRow.getTimesheetRow().calculateRowTotalHours();
        }

        currentTimesheet.setTotalHours(newSum);
        currentTimesheet.setVersionId(currentTimesheet.getVersionId() + 1);


        timesheetEntityManager.merge(currentTimesheet);
        // Merges and refreshes the rows
        for (TimesheetRow row : temp) {
            timesheetRowEntityManager.merge(row);
        }


        // Retrieve the encrypted private key that is in Base64 format
        String encryptedPrivateKeyBase64 = employeeData.getCurrentEmployee().getEncryptedPrivateKey();
        // Hard coded passphrase for testing purposes since there is currently
        // no passphrase entry prompt when a user logs in for the first time
        String passphrase = "password";
        // The salt is stored in Base64 format
        String saltBase64 = employeeData.getCurrentEmployee().getSalt();

        try {

            // Debug printing:
            System.out.println("encryptedPrivateKeyBase64: " + encryptedPrivateKeyBase64);
            System.out.println("passphrase: " + passphrase);
            System.out.println("saltBase64: " + saltBase64);

            // Step 1: Decrypt the private key
            PrivateKey privateKey =
                    keyManagementSystem.decryptPrivateKey(encryptedPrivateKeyBase64, passphrase
                            , saltBase64);

            // Step 2: Sign the timesheet
            String signature = keyManagementSystem.signTimesheet(timesheet, privateKey);
            // Store the signature in the timesheet object
            timesheet.setElectronicSignature(signature);

            // Save the timesheet and its signature to the database
            timesheetEntityManager.merge(timesheet);

            // Retrieve the public key of the employee who owns the timesheet
            String employeePublicKey=
                    publicKeyInfoEntityManager.find(employeeData.getCurrentEmployee().getEmployeeId()).getPublicKey();
            System.out.println("returnedEmployeeIdPublicKey: " + employeePublicKey);

            // This step is currently for testing and can be moved to a
            // location where
            // the signature will be verified by the timesheet approver
            // Step 3: Immediately verify the signature to ensure the process works as expected
            PublicKey publicKey = PublicKeyUtils.convertStringToPublicKey(employeePublicKey);
            boolean signatureValid = keyManagementSystem.verifyTimesheetSignature(timesheet,
                    signature, publicKey);
            if (!signatureValid) {
                throw new Exception("Signature verification failed.");
            } else {
                System.out.println("Signature verification succeeded.");
            }

        } catch (Exception e) {
            // TODO: Handle the description and signing errors here in a
            //  different way
            e.printStackTrace();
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
     * Submits the current timesheet in the process of creation.
     *
     * @return A string indicating the result of the submission.
     */
    @Transactional
    public String submit() {


        //TODO: will not be used in implementation but logic may be useful


        /*
        For each day in every TimesheetRow of currentTimesheet, check to make
        sure that hours worked in that day does not exceed 24 hours.
         */
        for (TimesheetRow row : currentTimesheet.getTimesheetRows()) {

            float[] weeklyHours = {row.getMonHours(), row.getTueHours(),
                row.getWedHours(), row.getThuHours(), row.getFriHours(),
                row.getSatHours(), row.getSunHours()};
            for (float hour : weeklyHours) {
                if (hour > HOURS_IN_DAY) {
                    FacesContext context = FacesContext.getCurrentInstance();
                    context.addMessage(null, new FacesMessage(
                        FacesMessage.SEVERITY_ERROR,
                        "Cannot exceed 24 hours worked in 1 day",
                        null)
                    );
                    return "";
                }
            }
        }

        for (Timesheet t : timesheetList) {
            if (t.getEndDate().equals(
                this.currentTimesheet.getEndDate()
            )) {
                FacesContext context = FacesContext.getCurrentInstance();
                context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Timesheet with end date already exists",
                    null)
                );
                return null;
            }
        }

        // If the above checks pass, persist the currentTimesheet and its rows
        timesheetEntityManager.persist(currentTimesheet);
        for (TimesheetRow row : currentTimesheet.getTimesheetRows()) {
            timesheetRowEntityManager.persist(row);
        }

        refreshList();
        return "success";
    }

    /**
     * Refreshes the list of Timesheets.
     * <p>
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
     * <p>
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
        if (row.getTimesheetRow().getProjectId() == null ||
            row.getTimesheetRow().getWorkPackageId() == null) {
            editableTimesheetRows.remove(row);
        } else {
            timesheetRowEntityManager.remove(row.getTimesheetRow());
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
}
