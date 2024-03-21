package ca.bcit.infosys.snowsoftware.bean.project;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Arrays;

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
    private String[] engineers;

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
     * Initializes the form data.
     */
    @PostConstruct
    public void init() {
        projectId = "";
        selectedEngineer = "";
        engineers = new String[]{"John Doe", "Jane Smith", "Bob Johnson"};
        workPackageId = "";
        budgetData.init();
    }

    /**
     * Resets the form data.
     */
    public void reset() {
        projectId = "";
        projectName = "";
        selectedEngineer = "";
        workPackageId = "";
        parentWorkPackageId = "";
        budgetData.init();
    }

    /**
     * Loads the current data from ProjectData and WorkPackageData.
     */
    public void loadCurrentData() {
        if (projectData.getCurrentProject() != null) {
            projectId = projectData.getCurrentProject().getProjectId();
            projectName = projectData.getCurrentProject().getProjectName();
        }
        if (workPackageData.getCurrentWorkPackage() != null) {
            workPackageId =
                    workPackageData.getCurrentWorkPackage().getWorkPackageId();
            parentWorkPackageId =
                    workPackageData.getCurrentWorkPackage().getParentWorkPackageId();
            selectedEngineer =
                    workPackageData.getWorkPackageResponsibleEngineer(workPackageId);
        }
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
     * @return the array of engineers
     */
    public String[] getEngineers() {
        return engineers;
    }

    /**
     * Sets the list of engineers.
     *
     * @param engineers the list of engineers
     */
    public void setEngineers(String[] engineers) {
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

    /**
     * Navigates to the next modal. Used if the form is a New Work Package form.
     *
     * @return the next page
     */
    public String nextAction() {
        System.out.println("nextAction");
        return "";
    }

    /**
     * Saves the form data and returns the next page. Used if the form is an
     * Edit Work Package form.
     *
     * @return the next page
     */
    public String saveAction() {
        System.out.println(this);
        return "";
    }

    /**
     * Cancels the form data.
     *
     * @return the current page
     */
    public String cancelAction() {
        return "";
    }

    @Override
    public String toString() {
        return "NewWorkPackageData{"
                + "workPackageId='" + workPackageId + '\''
                + ", projectId='" + projectId + '\''
                + ", projectName='" + projectName + '\''
                + ", parentWorkPackageId='" + parentWorkPackageId + '\''
                + ", selectedEngineer='" + selectedEngineer + '\''
                + ", engineers=" + Arrays.toString(engineers)
                + ", budgetData=" + budgetData
                + '}';
    }
}
