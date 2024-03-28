package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * The WorkPackageForm class represents the form data for the work package.
 * It provides methods to manage the form data, such as submitting and
 * canceling the form data.
 *
 * @author Greg Song
 * @version 1.0
 */
@Named("workPackageForm")
@SessionScoped
public class NewWorkPackageData implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * The budgetTable variable represents a budget table.
     */
    @Inject
    private BudgetData budgetData;

    /**
     * The WorkPackageData class that stores WorkPackage related information.
     */
    @Inject
    private WorkPackageData workPackageData;

    /**
     * The ProjectData class that stores Project related information.
     */
    @Inject
    private ProjectData projectData;

    /**
     * The EmployeeEntityManager class that stores Employee related information.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /**
     * The work package ID.
     */
    private String workPackageId;

    /**
     * The projectId variable represents a project ID.
     */
    private String projectId;

    /**
     * The name of the project.
     */
    private String projectName;

    /**
     * The parent work package ID.
     */
    private String parentWorkPackageId;

    /**
     * The selectedEngineer variable represents the responsible engineer
     * selected for the project.
     */
    private String selectedEngineer;

    /**
     * The engineers variable represents a list of engineers.
     */
    private List<Employee> engineers;

    /**
     * Initializes the form data.
     */
    @PostConstruct
    public void init() {
        // TODO: remove
        System.out.println("NewWorkPackageData.init()");

        projectId = "";
        selectedEngineer = "";
        workPackageId = "";
        parentWorkPackageId = "";
        // TODO: change to responsible engineers
        engineers = employeeEntityManager.getAllEmployees();
        budgetData.init();
    }

    /**
     * Refreshes the form data.
     */
    public void refresh() {
        // todo: remove print
        System.out.println("NewWorkPackageData.refresh()");

        projectId = "";
        selectedEngineer = "";
        workPackageId = "";
        parentWorkPackageId = "";
        budgetData.init();
    }

    /**
     * Loads the data required for to create a new work package.
     */
    public void loadCreateData() {
        refresh();
        loadCurrentProjectData();
    }

    /**
     * Loads the data required for to edit a work package.
     */
    public void loadCurrentProjectData() {
        refresh();
        if (projectData.getCurrentProject() != null) {
            projectId = projectData.getCurrentProject().getProjectId();
            projectName = projectData.getCurrentProject().getProjectName();
        }
    }

    /**
     * Loads the current data from ProjectData and WorkPackageData.
     *
     * @param workPackage the work package to load
     */
    public void loadCurrentData(WorkPackage workPackage) {
        if (projectData.getCurrentProject() != null) {
            projectId = projectData.getCurrentProject().getProjectId();
            projectName = projectData.getCurrentProject().getProjectName();
        }
        if (workPackage != null) {
            workPackageData.setCurrentWorkPackage(workPackage);
        }
        if (workPackageData.getCurrentWorkPackage() != null) {
            workPackageId =
                    workPackageData.getCurrentWorkPackage().getWorkPackageId();
            parentWorkPackageId =
                    workPackageData.getCurrentWorkPackage().getParentWorkPackageId();
            selectedEngineer =
                    workPackageData.getWorkPackageResponsibleEngineer(workPackageId);
        }
        budgetData.init();
    }

    /**
     * Gets the stored data as a WorkPackage object.
     *
     * @return the WorkPackage object
     */
    public WorkPackage getWorkPackage() {
        // if workPackageId already exists it is editing so just upating
        // the work package
        // else create a new work package
        if (workPackageId != null && !workPackageId.isEmpty()) {
            return updateWorkPackage();
        } else {
            return createWorkPackage();
        }
//        var workPackage = new WorkPackage();
//        workPackage.setWorkPackageId(workPackageId);
//        workPackage.setProjectId(projectId);
//        workPackage.setParentWorkPackageId(parentWorkPackageId);
//        return workPackage;
    }

    /**
     * Creates a new work package.
     *
     * @return the new work package
     */
    private WorkPackage createWorkPackage() {
        // set all required fields
        var workPackage = new WorkPackage();
        workPackage.setProjectId(projectId);
        workPackage.setParentWorkPackageId(parentWorkPackageId);
        workPackage.setCreatedDate(LocalDate.now());
        workPackage.setInitialEstimate(budgetData.getCurrentPersonDay());
        return workPackage;
    }

    /**
     * Updates the work package.
     *
     * @return the updated work package
     */
    private WorkPackage updateWorkPackage() {
        var workPackage = workPackageData.getCurrentWorkPackage();
//        workPackage.setProjectId(projectId);
//        workPackage.setParentWorkPackageId(parentWorkPackageId);
        // todo fix
        return workPackage;
    }

    /**
     * Navigates to the next modal. Used if the form is a New Work Package form.
     *
     * @return the next page
     */
    public String nextAction() {
        // todo: remove prints
        System.out.println("-- NewWorkPackageData: nextAction --");
        System.out.println(getWorkPackage());
        // save the work package data
        try {
            System.out.println("\t NewWorkPackageData: Saving work package");
            WorkPackage workPackage = getWorkPackage();
            workPackage.setCreatedDate(LocalDate.now());
        } catch (Exception e) {
            System.out.println("\t NewWorkPackageData: Error saving work " +
                    "package");
            e.printStackTrace();
        }
        // call budgetData.save() to save the budget data

        // if successful show the Assign Employees dialog
        // else show an error message
        workPackageData.showAssignEmployeesWPDialog(getWorkPackage());
        // close the current dialog
//        System.out.println(this);
        return "";
    }

    /**
     * Saves the form data and returns the next page. Used if the form is an
     * Edit Work Package form.
     *
     * @return outcome, empty string.
     */
    public String saveAction() {
        // Save the work package data
//        workPackageData.editWorkPackage();

        // Save the budget data
        budgetData.save();
        System.out.println("budgetData" + budgetData.getCurrentPersonDay().getPersonDayId()
        );
        // get error message if any
        System.out.println(" -- saveAction -- ");
//        System.out.println(this);
        return "";
    }

    /**
     * Cancels the form data.
     *
     * @return the current page
     */
    public String cancelAction() {
        System.out.println(" -- cancelAction -- ");
        refresh();
        return "";
    }

    /**
     * Creates a new work package and PersonDay. Used if the form is a New
     * Work Package form. Can be called in another method.
     */
    public void save() {
        // Save the work package data
//        workPackageData.addWorkPackage();

        // Save the budget data
//        budgetData.save();
    }

    /**
     * Gets the work package ID.
     *
     * @return the work package ID
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Sets the work package ID.
     *
     * @param workPackageId the work package ID
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Gets the project ID.
     *
     * @return the project ID
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Sets the project ID.
     *
     * @param projectId the project ID
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the name of the project.
     *
     * @return the name of the project
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the name of the project.
     *
     * @param projectName the name of the project
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the parent work package ID.
     *
     * @return the parent work package ID
     */
    public String getParentWorkPackageId() {
        return parentWorkPackageId;
    }

    /**
     * Sets the parent work package ID.
     *
     * @param parentWorkPackageId the parent work package ID
     */
    public void setParentWorkPackageId(String parentWorkPackageId) {
        this.parentWorkPackageId = parentWorkPackageId;
    }

    /**
     * Gets the list of engineers.
     *
     * @return the list of engineers
     */
    public List<Employee> getEngineers() {
        return engineers;
    }

    /**
     * Sets the list of engineers.
     *
     * @param engineers the list of engineers
     */
    public void setEngineers(List<Employee> engineers) {
        this.engineers = engineers;
    }

    /**
     * Gets the selected engineer.
     *
     * @return the selected engineer
     */
    public String getSelectedEngineer() {
        return selectedEngineer;
    }

    /**
     * Sets the selected engineer.
     *
     * @param selectedEngineer the selected engineer
     */
    public void setSelectedEngineer(String selectedEngineer) {
        this.selectedEngineer = selectedEngineer;
    }

    /**
     * Gets the budget table.
     *
     * @return the budget table
     */
    public BudgetData getBudgetTable() {
        return budgetData;
    }

    /**
     * Sets the budget table.
     *
     * @param budgetData the budget table
     */
    public void setBudgetTable(BudgetData budgetData) {
        this.budgetData = budgetData;
    }

    @Override
    public String toString() {
        return "NewWorkPackageData{"
                + "workPackageId='" + workPackageId + '\''
                + ", projectId='" + projectId + '\''
                + ", projectName='" + projectName + '\''
                + ", parentWorkPackageId='" + parentWorkPackageId + '\''
                + ", selectedEngineer='" + selectedEngineer + '\''
                + ", engineers=" + engineers
                + ", budgetData=" + budgetData
                + '}';
    }
}
