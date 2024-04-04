package ca.bcit.infosys.snowsoftware.bean.timesheet;

import ca.bcit.infosys.snowsoftware.access.publickey.PublicKeyInfoEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.electronicsignature.KeyManagementSystem;
import ca.bcit.infosys.snowsoftware.electronicsignature.PublicKeyUtils;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.Flash;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.security.PublicKey;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.Arrays;

import static org.primefaces.component.focus.FocusBase.PropertyKeys.context;

/**
 * The TimesheetApprovalData class handles data CRUD operations
 * and provides methods for approving Employees' timesheets.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Named("TimesheetApprovalData")
@SessionScoped
public class TimesheetApprovalData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The timesheetEntityManager variable is an instance of the
     * TimesheetEntityManager class. It is used to get timesheet
     * data and edit timesheet approval status.
     */
    @Inject
    private TimesheetEntityManager timesheetEntityManager;

    /**
     * Represents a key management system.
     */
    @Inject
    private KeyManagementSystem keyManagementSystem;

    /**
     * Manages the persistence of PublicKeyInfo entities.
     */
    @Inject
    private PublicKeyInfoEntityManager publicKeyInfoEntityManager;

    /**
     * EmployeeData used to get the Employees assigned
     * to the current employee who is logged into the system.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * The list of timesheets for the approver to review.
     */
    private List<Timesheet> timesheetsToApprove;


    /**
     * The timesheet to approve or reject.
     */
    private Timesheet approveOrRejectTimesheet;

    private List<Employee> subordinates;

    private boolean showPicklist;

    /**
     * Initializes the list of timesheets to approve.
     */
    @PostConstruct
    public void init() {
        timesheetsToApprove = new ArrayList<>();
        subordinates = employeeData.getCurrentEmployee().getSubordinates();
    }

    public boolean isShowPicklist() {
        return showPicklist;
    }

    public void setShowPicklist(boolean showPicklist) {
        this.showPicklist = showPicklist;
    }

    public void renderPicklist() {
        showPicklist = true;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    /**
     * Gets the timesheets of Employees' assigned to
     * the approver for review.
     *
     * @return a list of timesheets that need approval
     */
    public List<Timesheet> getTimesheetsToApprove() {
        timesheetsToApprove.clear();
        Set<Employee> employeesToApprove = employeeData.
                getEmployeesAssignedToApprover();

        for (Employee emp : employeesToApprove) {
            for (Timesheet ts : Arrays.stream(timesheetEntityManager.
                    filterTentativeTimesheets(emp.getEmployeeId())).toList()) {
                timesheetsToApprove.add(ts);
            }
        }

        return timesheetsToApprove;
    }

    /**
     * Sets the list of timesheets to approve.
     *
     * @param timesheetsToApprove the timesheets to be set to approve
     */
    public void setTimesheetsToApprove(List<Timesheet> timesheetsToApprove) {
        this.timesheetsToApprove = timesheetsToApprove;
    }

    /**
     * Get the timesheet that will be approved or rejected.
     *
     * @return approveOrRejectTimesheet timesheet
     */
    public Timesheet getApproveOrRejectTimesheet() {
        return approveOrRejectTimesheet;
    }

    /**
     * Set the timesheet that will be approved or rejected.
     *
     * @param approveOrRejectTimesheet as the timesheet
     *                                 to be approved or rejected
     */
    public void setApproveOrRejectTimesheet(
            Timesheet approveOrRejectTimesheet) {
        this.approveOrRejectTimesheet = approveOrRejectTimesheet;
    }


    /**
     * Approves a Timesheet in the database.
     *
     * @return a string for navigation
     */
    public String approveTimesheet() {
        FacesContext context = FacesContext.getCurrentInstance();
        Flash flash = context.getExternalContext().getFlash();
        flash.setKeepMessages(true);

        // Ensure there is a timesheet to approve
        if (approveOrRejectTimesheet == null) {
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Warning",
                            "No timesheet selected."));
            return "approveTimesheetList.xhtml?faces-redirect=true";
        }

        // Attempt to verify the electronic signature
        try {
            if (approveOrRejectTimesheet.getElectronicSignature() == null) {
                throw new Exception("Electronic signature verification failed" +
                        ". The timesheet has been automatically denied and " +
                        "returned to the employee with Denied status.");
            }

            // Get the public key of the employee who submitted the timesheet
            // The employee ID is retrieved from the timesheet that is to be
            // approved
            String employeePublicKey =
                    publicKeyInfoEntityManager.find(approveOrRejectTimesheet.getEmployeeId()).getPublicKey();

            PublicKey publicKey =
                    PublicKeyUtils.convertStringToPublicKey(employeePublicKey);

            boolean signatureValid =
                    keyManagementSystem.verifyTimesheetSignature(approveOrRejectTimesheet, approveOrRejectTimesheet.getElectronicSignature(), publicKey);

            if (!signatureValid) {
                throw new Exception("Electronic signature verification failed" +
                        ". The timesheet has been automatically denied and " +
                        "returned to the employee with Denied status.");
            }

            // Signature is valid, proceed to approve the timesheet
            approveOrRejectTimesheet.setApprovalStatus(Timesheet.ApprovalStatus.APPROVED);
            timesheetEntityManager.merge(approveOrRejectTimesheet);

        } catch (Exception e) {
            // Handles any failure in signature verification or other errors
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                            e.getMessage()));
            if (approveOrRejectTimesheet != null) {
                approveOrRejectTimesheet.setApprovalStatus(Timesheet.ApprovalStatus.DENIED);
                timesheetEntityManager.merge(approveOrRejectTimesheet);
            }
        }

        return "approveTimesheetList.xhtml?faces-redirect=true";
    }


    /**
     * Rejects a Timesheet in the database.
     *
     * @return a string for navigation
     */
    public String rejectTimesheet() {
        if (approveOrRejectTimesheet != null) {
            approveOrRejectTimesheet.setApprovalStatus(Timesheet.ApprovalStatus.DENIED);
            timesheetEntityManager.merge(approveOrRejectTimesheet);
            return "approveTimesheetList.xhtml?faces-redirect=true";
        } else {
            return null;
        }
    }
}
