package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.model.budget.BudgetRow;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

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
     * The projectId variable represents a project ID.
     */
    private String projectId;
    // private int engineerIndex;

    /**
     * The selectedEngineer variable represents a selected engineer for the
     * project.
     */
    private String selectedEngineer;

    /**
     * The engineers variable represents a list of engineers.
     * TODO: Replace with a list of engineers from the database.
     */
    private String[] engineers = {"John Smith", "David Smith",
        "Peter Smith", "Paul Smith", "Patrick Smith"};

    /**
     * The budgetTable variable represents a budget table.
     */
    @Inject
    private BudgetData budgetData;

    /**
     * Initializes the form data.
     */
    @PostConstruct
    public void init() {
        projectId = "";
        selectedEngineer = "";
        // engineerIndex = 0;
    }

    /**
     * Gets the project ID.
     * @return the project ID
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Sets the project ID.
     * @param projectId the project ID
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    //    public int getEngineerIndex() {
    //        return engineerIndex;
    //    }
    //
    //    public void setEngineerIndex(int engineerIndex) {
    //        this.engineerIndex = engineerIndex;
    //    }

    /**
     * Gets the list of engineers.
     * @return the list of engineers
     */
    public String[] getEngineers() {
        return engineers;
    }

    /**
     * Sets the list of engineers.
     * @param engineers the list of engineers
     */
    public void setEngineers(String[] engineers) {
        this.engineers = engineers;
    }

    /**
     * Gets the selected engineer.
     * @return the selected engineer
     */
    public String getSelectedEngineer() {
        return selectedEngineer;
    }

    /**
     * Sets the selected engineer.
     * @param selectedEngineer the selected engineer
     */
    public void setSelectedEngineer(String selectedEngineer) {
        this.selectedEngineer = selectedEngineer;
    }

    //    public String getEngineer() {
    //        return engineers[engineerIndex];
    //    }
    //
    //    public void setEngineer(String engineer) {
    //        for (int i = 0; i < engineers.length; i++) {
    //            if (engineers[i].equals(engineer)) {
    //                engineerIndex = i;
    //                return;
    //            }
    //        }
    //    }

    /**
     * Gets the budget table.
     * @return the budget table
     */
    public BudgetData getBudgetTable() {
        return budgetData;
    }

    /**
     * Sets the budget table.
     * @param budgetData the budget table
     */
    public void setBudgetTable(BudgetData budgetData) {
        this.budgetData = budgetData;
    }

    /**
     * Submits the form data.
     * @return the next page
     */
    public String submit() {
        System.out.println("Project ID: " + projectId);
        System.out.println("Selected Engineer: " + selectedEngineer);
        for (String engineer : engineers) {
            System.out.println(engineer);
        }
        for (BudgetRow row : budgetData.getRows()) {
            System.out.println(row);
        }
        return "";
    }

    /**
     * Cancels the form data.
     * @return the current page
     */
    public String cancelAction() {
        return "";
    }
}
