package ca.bcit.infosys.snowsoftware.bean.timesheet;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.publickey.PublicKeyInfoEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.electronicsignature.KeyManagementSystem;
import ca.bcit.infosys.snowsoftware.electronicsignature.PublicKeyUtils;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.Flash;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.PersistenceException;
import org.primefaces.PrimeFaces;
import org.primefaces.model.DualListModel;

import java.io.Serial;
import java.io.Serializable;
import java.security.PublicKey;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

/**
 * The TimesheetApprovalData class handles data CRUD operations
 * and provides methods for approving Employees' timesheets.
 *
 * @author Betty Nguyen, Lester Shun, Stanley Chow, Izabelle Datayan,
 *         Amedeo Romano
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
     * The employeeEntityManager variable is an instance of the
     * EmployeeEntityManager class. It is used to update Employee
     * data related to their accrued FLEX/VACN on a Timesheet.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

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

    /**
     * DualListModel for Employees used for Primefaces PickList.
     */
    private DualListModel<Employee> timesheetApprovers;

    /**
     * The employee source list which represent the employees
     * available to be assigned as timesheet approvers for the
     * selected employee.
     */
    private List<Employee> employeesSource;

    /**
     * The selected employee to delegate timesheet approvers for.
     */
    private Employee subordinate;

    /**
     * The list of employees that are assigned to the supervisor.
     */
    private List<Employee> subordinates;

    /**
     * Renders the pick list to assign timesheet approvers for
     * an employee.
     */
    private boolean showPicklist;

    /**
     * Initializes the list of timesheets to approve.
     */
    @PostConstruct
    public void init() {
        subordinates = employeeData.
            getEmployeeActiveSubordinates(employeeData.
                getCurrentEmployee());

        employeesSource = employeeData.getAllActiveEmployees();
        employeesSource.remove(employeeData.getCurrentEmployee());

        timesheetApprovers = new DualListModel<>(
            employeesSource, new ArrayList<>());
    }

    /**
     * Determines if the picklist renders.
     *
     * @return true to render the picklist, otherwise false to hide
     */
    public boolean isShowPicklist() {
        return showPicklist;
    }

    /**
     * Sets if the picklist is to be rendered.
     *
     * @param showPicklist true to render the picklist, otherwise false to hide
     */
    public void setShowPicklist(boolean showPicklist) {
        this.showPicklist = showPicklist;
    }

    /**
     * Gets the subordinate.
     *
     * @return the subordinate selected
     */
    public Employee getSubordinate() {
        return subordinate;
    }

    /**
     * Sets the subordinate.
     *
     * @param subordinate to set
     */
    public void setSubordinate(Employee subordinate) {
        this.subordinate = subordinate;
    }

    /**
     * Gets the list of subordinates.
     *
     * @return the subordinates assigned to the supervisor
     */
    public List<Employee> getSubordinates() {
        return subordinates;
    }

    /**
     * Sets the list of subordinates for the supervisor.
     *
     * @param subordinates to be set
     */
    public void setSubordinates(List<Employee> subordinates) {
        this.subordinates = subordinates;
    }

    /**
     * Getter for the Employees DualListModel.
     *
     * @return DualListModel of Employees.
     */
    public DualListModel<Employee> getTimesheetApprovers() {
        return  timesheetApprovers;
    }

    /**
     * Setter for the Employees DualListModel.
     *
     * @param emps DualListModel of Employees.
     */
    public void setTimesheetApprovers(DualListModel<Employee> emps) {
        this.timesheetApprovers = emps;
    }


    /**
     * Gets the timesheets of Employees' assigned to
     * the approver for review.
     *
     * @return a list of timesheets that need approval
     */
    public List<Timesheet> getTimesheetsToApprove() {
        Set<Timesheet> uniqueTimesheets = new HashSet<>();
        List<Employee> employeesToApprove = employeeData.
            getEmployeesAssignedToApprover(
                employeeData.getCurrentEmployee().getEmployeeId());

        for (Employee emp : employeesToApprove) {
            Timesheet[] tentativeTimesheets = timesheetEntityManager.
                filterTimesheetsByStatus(Timesheet.ApprovalStatus.TENTATIVE,
                    emp.getEmployeeId());
            if (tentativeTimesheets != null) {
                Collections.addAll(uniqueTimesheets, tentativeTimesheets);
            }
        }

        // Convert the set to a list to maintain order
        timesheetsToApprove = new ArrayList<>(uniqueTimesheets);

        return timesheetsToApprove;
    }

    /**
     * Checks to see if there are timesheets to approve.
     * Not applicable for HR employee.
     *
     * @return boolean if there are timesheets to approve
     */
    public boolean checkIfHasTimesheetsToApprove() {
        if (employeeData.getCurrentEmployee().isHumanResource()) {
            return false;
        }
        return !getTimesheetsToApprove().isEmpty();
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
     * @param currentTimesheet the current timesheet selected
     * @return a string for navigation
     */
    public String approveTimesheet(Timesheet currentTimesheet) throws Exception {
        approveOrRejectTimesheet = currentTimesheet;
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
                throw new PersistenceException(
                    "Electronic signature verification failed"
                        + ". The timesheet has been automatically denied and "
                        + "returned to the employee with Denied status.");
            }

            // Get the public key of the employee who submitted the timesheet
            // The employee ID is retrieved from the timesheet that is to be
            // approved
            String employeePublicKey =
                    publicKeyInfoEntityManager.
                        find(approveOrRejectTimesheet.
                            getEmployeeId()).getPublicKey();

            PublicKey publicKey =
                    PublicKeyUtils.convertStringToPublicKey(employeePublicKey);

            boolean signatureValid =
                    keyManagementSystem.
                        verifyTimesheetSignature(approveOrRejectTimesheet,
                            approveOrRejectTimesheet.
                                getElectronicSignature(), publicKey);

            if (!signatureValid) {
                throw new PersistenceException(
                    "Electronic signature verification failed"
                        + ". The timesheet has been automatically denied and "
                        + "returned to the employee with Denied status.");
            }

            /*
            Check to ensure that the Employee has enough accrued hours in their
            bank (subtracting timeoff hours won't result in a negative float),
            and performs the operations if able.
             */
            if (!modifyTimeoffHours()) {
                approveOrRejectTimesheet.setApprovalStatus(
                    Timesheet.ApprovalStatus.DENIED);
                context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Error",
                        "This employee does not have sufficient accrued"
                            + " FLEX/VACN days. Timesheet Rejected"));
            } else {
                // Signature is valid, proceed to approve the timesheet
                approveOrRejectTimesheet.setApprovalStatus(
                    Timesheet.ApprovalStatus.APPROVED);

            }

            timesheetEntityManager.merge(approveOrRejectTimesheet);

        } catch (PersistenceException e) {
            // Handles any failure in signature verification or other errors
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                            e.getMessage()));
            if (approveOrRejectTimesheet != null) {
                approveOrRejectTimesheet.
                    setApprovalStatus(Timesheet.ApprovalStatus.DENIED);
                timesheetEntityManager.merge(approveOrRejectTimesheet);
            }
        }

        return "approveTimesheetList.xhtml?faces-redirect=true";
    }

    /**
     *  Check to ensure that the Employee has enough
     *  accrued hours in their bank (subtracting timeoff
     *  hours won't result in a negative float) and
     *  performs the operations if able.
     *
     * @return true if timeoff hours successfully modified,
     *         false if insufficient
     */
    public boolean modifyTimeoffHours() {
        Employee currentEmployee = employeeEntityManager.find(
            approveOrRejectTimesheet.getEmployeeId());

        // In hours
        float flexConsumed = 0.0f;
        float vacnConsumed = 0.0f;
        float flexToIncrement = approveOrRejectTimesheet.getFlextime();

        /*
        Timeoff hours accrued in Employee's bank, converted from days to hours
         */
        float flexHoursAccrued = currentEmployee.
            getFlexDays() * TimesheetData.DAYS_TO_HOURS;
        float vacnHoursAccrued = currentEmployee.
            getVacationDays() * TimesheetData.DAYS_TO_HOURS;

        for (TimesheetRow row : approveOrRejectTimesheet.getTimesheetRows()) {
            if (row.getWorkPackageId().equals("FLEX")) {
                flexConsumed += row.calculateRowTotalHours();
            }
            if (row.getWorkPackageId().equals("VACN")) {
                vacnConsumed += row.calculateRowTotalHours();
            }
        }

        // Exit if not enough accrued timeoff in Employee's bank
        if (flexHoursAccrued - flexConsumed < 0.0f
            || vacnHoursAccrued - vacnConsumed < 0.0f) {
            return false;
        }

        // Convert flexConsumed to days, subtract from bank,
        // add earned flex time
        currentEmployee.setFlexDays(currentEmployee.getFlexDays()
            - (flexConsumed / TimesheetData.DAYS_TO_HOURS)
            + flexToIncrement / TimesheetData.DAYS_TO_HOURS);
        currentEmployee.setVacationDays(currentEmployee.getVacationDays()
            - (vacnConsumed / TimesheetData.DAYS_TO_HOURS));

        employeeEntityManager.merge(currentEmployee);

        return true;
    }


    /**
     * Rejects a Timesheet in the database.
     *
     * @param currentTimesheet the current selected timesheet
     * @return a string for navigation
     */
    public String rejectTimesheet(Timesheet currentTimesheet) {
        approveOrRejectTimesheet = currentTimesheet;
        if (approveOrRejectTimesheet != null) {
            approveOrRejectTimesheet.
                setApprovalStatus(Timesheet.ApprovalStatus.DENIED);
            timesheetEntityManager.merge(approveOrRejectTimesheet);
            return "approveTimesheetList.xhtml?faces-redirect=true";
        } else {
            return null;
        }
    }

    /**
     * Reset assigned timesheet approvers.
     *
     * @param employee the employee to reset
     *                 timesheet approvers for
     */
    public void resetAssignedEmployees(Employee employee) {
        employeeData.unassignAllTimesheetApprovers(employee.getEmployeeId());
    }

    /**
     * Delegates the timesheet approval responsibilities to the selected
     * timesheet approver(s).
     */
    public void assignTimesheetApprovers() {
        resetAssignedEmployees(subordinate);
        List<Employee> employeesToAdd = timesheetApprovers.getTarget();
        List<Employee> employeesToRemove = timesheetApprovers.getSource();

        for (Employee e : employeesToRemove) {
            employeeEntityManager.unassignTimesheetApprover(
                e.getEmployeeId(), subordinate.getEmployeeId());
        }

        Set<Employee> newTimesheetApprovers = new HashSet<>();

        for (Employee e : employeesToAdd) {
            newTimesheetApprovers.add(e);
            employeesSource.remove(e);
        }

        // convert the target list to a set and set timesheet approvers
        subordinate.setTimesheetApprovers(newTimesheetApprovers);

        // assign the timesheet approvers to the subordinate
        for (Employee e : newTimesheetApprovers) {
            employeeData.assignTimesheetApprover(e, subordinate);
        }

        // add removed timesheet approver back to source list
        for (Employee e : employeesToRemove) {
            if (!employeesSource.contains(e)) {
                employeesSource.add(e);
            }
        }

        employeesSource.add(subordinate);
        employeesSource.remove(employeeData.getCurrentEmployee());
        setShowPicklist(false);
    }

    /**
     * Renders the picklist and populates it with the target list.
     * Removes the selected employee from the source list.
     * Sets the picklist to be rendered.
     */
    public void renderPicklist() {
        timesheetApprovers.setTarget(employeeEntityManager.
            getApproversAssignedToEmployee(subordinate.getEmployeeId()));
        timesheetApprovers.setSource(employeesSource);
        if (employeesSource.contains(subordinate)) {
            employeesSource.remove(subordinate);
        }
        employeesSource.remove(employeeData.getCurrentEmployee());

        showPicklist = true;
    }

    /**
     * Resets employee source and target list based on the
     * selected subordinate.
     */
    public void resetSubordinate() {
        employeesSource.clear();
        employeesSource = employeeData.getAllActiveEmployees();

        if (subordinate != null) {
            for (Employee e : employeeEntityManager.
                getApproversAssignedToEmployee(subordinate.getEmployeeId())) {
                employeesSource.remove(e);
            }
        }

        // update list of subordinates
        subordinates.clear();
        subordinates = employeeData.
            getEmployeeActiveSubordinates(employeeData.
                getCurrentEmployee());

        PrimeFaces.current().executeScript(
            "PF('delegateTimesheetApproverDialog').show(); "
                + "PF('delegateTimesheetApproverPicklist').hide()");
    }
}
