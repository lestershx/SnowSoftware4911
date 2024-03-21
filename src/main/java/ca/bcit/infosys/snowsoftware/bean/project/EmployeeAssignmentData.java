package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackageEmployee;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.DualListModel;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * EmployeeAssignmentData acts as the backing bean for the Assign Employees
 * Dialog in ProjectList.
 *
 * @author Lester Shun
 * @version 1.0
 */
@Named
@RequestScoped
public class EmployeeAssignmentData implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /** Injected EmployeeEntityManager to get employee data.*/
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /** Injected ProjectData to get project data.*/
    @Inject
    private ProjectData projectData;

    @Inject
    private WorkPackageData workPackageData;

    /** DualListModel for Employees used for Primefaces PickList.*/
    private DualListModel<Employee> employees;

    private DualListModel<Employee> wpEmployees;

    /**
     * PostConstruct initialization method that gets the list of employees able
     * to be assigned to the project and a list of employees already assigned to
     * it to render the PickList. The Project Manager is omitted from these
     * lists.
     */
    @PostConstruct
    public void init() {
        //TODO: After supervisee list, change getAllEmployees() to get
        // employee that the current user is supervising over
        List<Employee> employeesSource =
            employeeEntityManager.getAllEmployees();
        List<Employee> employeesTarget = projectData.getAssignedEmployees();

        Employee projectManager = projectData.getProjectManager();
        employeesSource.remove(projectManager);
        employeesSource.removeAll(employeesTarget);

        employees = new DualListModel<>(employeesSource, employeesTarget);
        wpEmployees = new DualListModel<>(
            getEmployeesNotAssignedToWorkPackage(), getEmployeesAssignedToWorkPackage());
    }

    /**
     * Getter for the Employees DualListModel.
     *
     * @return DualListModel of Employees.
     */
    public DualListModel<Employee> getEmployees() {
        return employees;
    }

    public DualListModel<Employee> getWPEmployees() {
        return wpEmployees;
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

    public void assignEmployeesWP() {
        workPackageData.resetAssignedEmployees();
        List<Employee> employeesToAdd = wpEmployees.getTarget();
        for (Employee e : employeesToAdd) {
            workPackageData.assignEmployee(
                workPackageData.getCurrentWorkPackage().getParentWorkPackageId(),
                e.getEmployeeId());
        }
    }


    public List<Employee> getEmployeesAssignedToWorkPackage() {
        List<Employee> employees = new ArrayList<>();
        if (workPackageData.getCurrentWorkPackage() != null) {
            employees = workPackageEntityManager.getEmployeesByWorkPackage(workPackageData.
                getCurrentWorkPackage().getWorkPackageId());
        }
        return employees;
    }

    public List<Employee> getEmployeesNotAssignedToWorkPackage() {
        List<Employee> nonWorkPackageEmployees = new ArrayList<>();
        List<Integer> workPackageEmployeeIds = getEmployeesAssignedToWorkPackage().stream()
            .map(Employee::getEmployeeId)
            .collect(Collectors.toList());

        for (Employee pe : projectData.getEmployeesAssignedToProject()) {
            if (!workPackageEmployeeIds.contains(pe.getEmployeeId())) {
                nonWorkPackageEmployees.add(employeeEntityManager.find(pe.getEmployeeId()));
            }
        }
        return nonWorkPackageEmployees;
    }

}
