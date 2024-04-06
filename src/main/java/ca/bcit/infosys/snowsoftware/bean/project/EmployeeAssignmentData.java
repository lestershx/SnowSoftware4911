package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.bean.timesheet.TimesheetApprovalData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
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

    private List<Employee> employeesSource;

    private Employee subordinate;

    private List<Employee> subordinates;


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
        List<Employee> wpEmployeesTarget = workPackageData.getEmployeesAssignedToWorkPackage();

        Employee projectManager = projectData.getProjectManager();
        activeSubordinates.remove(projectManager);
        activeSubordinates.removeAll(employeesTarget);

        wpEmployeesSource.removeAll(wpEmployeesTarget);

        employees = new DualListModel<>(activeSubordinates, employeesTarget);
        wpEmployees = new DualListModel<>(wpEmployeesSource, wpEmployeesTarget);

        subordinates = employeeData.getEmployeeActiveSubordinates(employeeData.getCurrentEmployee());

        employeesSource = employeeData.getAllActiveEmployees();
        employeesSource.remove(employeeData.getCurrentEmployee());

        timesheetApprovers = new DualListModel<>(employeesSource, new ArrayList<>());
    }

    public boolean isShowPicklist() {
        return showPicklist;
    }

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

    public Employee getSubordinate() {
        return subordinate;
    }

    public void setSubordinate(Employee subordinate) {
        this.subordinate = subordinate;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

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
     * @param employees DualListModel of Employees.
     */
    public void setTimesheetApprovers(DualListModel<Employee> employees) {
        this.timesheetApprovers = employees;
    }

    public List<Employee> getEmployeesSource() {
        return employeesSource;
    }

    public void setEmployeesSource(List<Employee> employeesSource) {
        this.employeesSource = employeesSource;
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
                workPackageData.getCurrentWorkPackage().getParentWorkPackageId(),
                e.getEmployeeId());
        }
    }

    /**
     * Delegates the timesheet approval responsibilities to the selected
     * timesheet approver(s).
     */
    public void assignTimesheetApprovers() {
        timesheetApprovalData.resetAssignedEmployees(subordinate);
        List<Employee> employeesToAdd = timesheetApprovers.getTarget();
        Set<Employee> newTimesheetApprovers = new HashSet<>();

        for (Employee e : employeesToAdd) {
            newTimesheetApprovers.add(e);
        }

        // convert the target list to a set and set timesheet approvers
        subordinate.setTimesheetApprovers(newTimesheetApprovers);

        // assign the timesheet approvers to the subordinate
        for (Employee e : subordinates) {
            employeeData.assignTimesheetApprover(e, subordinate);
        }
    }

    public void renderPicklist() {
        List<Employee> approversTarget = employeeEntityManager.getApproversAssignedToEmployee(subordinate.getEmployeeId());
        timesheetApprovers.setTarget(approversTarget);
        showPicklist = true;
        employeesSource.remove(subordinate);
    }
}
