package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.bean.timesheet.TimesheetApprovalData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.DualListModel;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * EmployeeAssignmentData acts as the backing bean for the Assign Employees
 * Dialog in ProjectList and Assign Employees WP Dialog in WorkPackageList.
 *
 * @author Lester Shun, Betty Nguyen
 * @version 1.0
 */
@Named("EmployeeAssignmentData")
@SessionScoped
public class EmployeeAssignmentData implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /** Injected EmployeeEntityManager to get employee data.*/
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /** Injected WorkPackageEntityManager to get employee data.*/
    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /** Injected ProjectData to get project data.*/
    @Inject
    private ProjectData projectData;

    /** Injected EmployeeData to get current employee.*/
    @Inject
    private EmployeeData employeeData;

    /** Injected WorkPackageData to get work package data.*/
    @Inject
    private WorkPackageData workPackageData;

    /**
     * Injected timesheetApprovalData to manage timesheet approvers.
     */
    @Inject
    private TimesheetApprovalData timesheetApprovalData;

    /** DualListModel for Employees used for Primefaces PickList.*/
    private DualListModel<Employee> employees;

    /**
     * DualListModel for Employees assigned to the work package
     * used for Primefaces PickList.
     */
    private DualListModel<Employee> wpEmployees;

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
     * PostConstruct initialization method that gets the list of employees able
     * to be assigned to the project and a list of employees already assigned to
     * it to render the PickList. The Project Manager is omitted from these
     * lists.
     */
    @PostConstruct
    public void init() {
        List<Employee> activeSubordinates = employeeData.
            getEmployeeActiveSubordinates(employeeData.getCurrentEmployee());
        List<Employee> employeesTarget = projectData.getAssignedEmployees();

        List<Employee> wpEmployeesSource =
            workPackageData.getEmployeesNotAssignedToWorkPackage();
        List<Employee> wpEmployeesTarget =
                workPackageData.getEmployeesAssignedToWorkPackage();

        Employee projectManager = projectData.getProjectManager();
        activeSubordinates.remove(projectManager);
        activeSubordinates.removeAll(employeesTarget);

        wpEmployeesSource.removeAll(wpEmployeesTarget);

        employees = new DualListModel<>(activeSubordinates, employeesTarget);
        wpEmployees = new DualListModel<>(wpEmployeesSource, wpEmployeesTarget);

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
     * Getter for the Employees DualListModel.
     *
     * @return DualListModel of Employees.
     */
    public DualListModel<Employee> getEmployees() {
        return employees;
    }

    /**
     * Setter for the Employees DualListModel.
     *
     * @param employees DualListModel of Employees.
     */
    public void setEmployees(DualListModel<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Getter for the work package Employees DualListModel.
     *
     * @return DualListModel of Employees assigned to the WP.
     */
    public DualListModel<Employee> getWPEmployees() {
        return wpEmployees;
    }

    /**
     * Setter for the work pacakge Employees DualListModel.
     *
     * @param wpe DualListModel of Employees to assign to the WP.
     */
    public void setWPEmployees(DualListModel<Employee> wpe) {
        this.wpEmployees = wpe;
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
     * Reassign the employees in the project from the
     * employees currently in the target list in the DualListModel.
     */
    public void assignEmployees() {
        projectData.resetAssignedEmployees();
        List<Employee> employeesToAdd = employees.getTarget();
        for (Employee e : employeesToAdd) {
            projectData.assignEmployee(e.getEmployeeId());
        }
    }

    /**
     * Reassign the employees in the work pacakge from the
     * employees currently in the target list in the DualListModel.
     */
    public void assignEmployeesWP() {
        workPackageData.resetAssignedEmployees();
        List<Employee> employeesToAdd = wpEmployees.getTarget();
        for (Employee e : employeesToAdd) {
            workPackageData.assignEmployee(
                workPackageData.getCurrentWorkPackage().
                        getParentWorkPackageId(),
                e.getEmployeeId());
        }
    }

    /**
     * Delegates the timesheet approval responsibilities to the selected
     * timesheet approver(s).
     */
    public void assignTimesheetApprovers() {
        for (Employee employee : employeeData.getCurrentEmployee().getSubordinates()){
            System.out.println("subordinate: " + employee);
        }

        timesheetApprovalData.resetAssignedEmployees(subordinate);
        List<Employee> employeesToAdd = timesheetApprovers.getTarget();
        for (Employee employee : employeesToAdd){
            System.out.println("employeesToAddList: " + employee);
        }
        Set<Employee> newTimesheetApprovers = new HashSet<>();

        for (Employee e : employeesToAdd) {
            newTimesheetApprovers.add(e);
        }

        // convert the target list to a set and set timesheet approvers
        subordinate.setTimesheetApprovers(newTimesheetApprovers);

        // assign the timesheet approvers to the subordinate
        for (Employee e : newTimesheetApprovers) {
            employeeData.assignTimesheetApprover(e, subordinate);
        }

        setShowPicklist(false);
    }

    /**
     * Renders the picklist and populates it with the target list.
     * Removes the selected employee from the source list.
     * Sets the picklist to be rendered.
     */
    public void renderPicklist() {
        List<Employee> approversTarget = employeeEntityManager.
                getApproversAssignedToEmployee(subordinate.getEmployeeId());
        timesheetApprovers.setSource(employeeData.
            filterUnassignedTimesheetApprovers(subordinate.getEmployeeId()));
        timesheetApprovers.setTarget(approversTarget);
        showPicklist = true;
        employeesSource.remove(subordinate);
    }
}
