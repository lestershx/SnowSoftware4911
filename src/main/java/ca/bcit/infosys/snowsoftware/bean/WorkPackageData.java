package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.project.BudgetEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.model.budget.Budget;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.resource.spi.work.Work;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 * The WorkPackageData class represents the data related to work packages.
 * It provides methods to manage work package data, such as adding, editing,
 * and deleting work packages.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("WorkPackageData")
@SessionScoped
public class WorkPackageData extends LazyDataModel<WorkPackage> implements Serializable {

    @Inject
    private ProjectData projectData;

    /**
     * The WorkPackageEntityManager class is responsible for managing work
     * package entities. It provides methods to perform operations on work
     * package entities, such as adding, editing, and deleting work packages.
     */
    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /**
     * The BudgetEntityManager class is responsible for managing budgets
     * for work packages.
     * It provides methods to add, edit, and retrieve budget information.
     */
    @Inject
    private BudgetEntityManager budgetEntityManager;

    /**
     * The currentWorkPackage variable represents the currently selected
     * work package.
     */
    private WorkPackage currentWorkPackage;

    /**
     * The newWorkPackage variable represents a new work package that is being
     * added or edited.
     *
     * Work packages are entities that contain information and data related to
     * different tasks or activities.
     *
     * This variable is used within the WorkPackageData class to hold the new
     * work package before it is added or saved.
     */
    private WorkPackage newWorkPackage;

    private List<WorkPackage> workPackageList;

    private int currentPage = 1;
    private int pageSize = 10;

    @PostConstruct
    public void init() {
        workPackageList = new ArrayList<>();
        load(currentPage, pageSize, null, null);
    }

    /**
     * The addWorkPackage method is used to add a new work package to the list
     * of work packages.
     *
     * A work package is an entity that contains information and data related
     * to different tasks or activities.
     *
     * @return A string representing the status of the operation.
     */
    public String addWorkPackage() {
        return null;
    }

    /**
     * Edits a given work package.
     *
     * @param workPackage The work package to be edited.
     * @return A string representing the status of the operation.
     */
    public String editWorkPackage(WorkPackage workPackage) {
        return null;
    }

    /**
     * Deletes a work package with the specified ID.
     *
     * @param workPackageId The ID of the work package to be deleted.
     * @return A string representing the status of the operation.
     */
    public String deleteWorkPackage(String workPackageId) {
        return null;
    }

    /**
     * Saves the changes made to the current work package.
     *
     * @return A string representing the status of the operation.
     */
    public String save() {
        return null;
    }

    /**
     * Refreshes the list of work packages for the specified project.
     *
     * This method updates the list of work packages displayed in the user
     * interface to reflect any changes made to the work packages of the
     * specified project.
     *
     * @param projectId projectId
     *
     **/
    public void refreshList(String projectId) {
    }

    /**
     * Adds the budget to the work package.
     * A budget is the financial resources allocated to the work package.
     *
     * @return A string representing the status of the operation.
     */
    public String addBudget() {
        return null;
    }

    /**
     * Edits the budget of a given work package.
     *
     * This method updates the budget information of the specified work package.
     *
     * @param budget budget object representing the updated budget information.
     * @return A string representing the status of the operation.
     */
    public String editBudget(Budget budget) {
        return null;
    }

    /**
     * Returns the current work package.
     *
     * @return The current work package.
     */
    public WorkPackage getCurrentWorkPackage() {
        return currentWorkPackage;
    }

    /**
     * Sets the current work package.
     *
     * @param currentWorkPackage work package to set
     */
    public void setCurrentWorkPackage(WorkPackage currentWorkPackage) {
        this.currentWorkPackage = currentWorkPackage;
    }

    /**
     * Retrieves the list of work packages that belong to the
     * specified project identified by project ID.
     *
     * @return The list of work packages in the project.
     */
    public List<WorkPackage> getWorkPackageList() {
        return workPackageList;
    }

    public void setWorkPackageList(List<WorkPackage> workPackageList) {
        this.workPackageList = workPackageList;
    }

    /**
     * Retrieves a new work package.
     *
     * @return The new work package.
     */
    public WorkPackage getNewWorkPackage() {
        return newWorkPackage;
    }

    /**
     * Sets a new work package.
     *
     * This method sets the provided work package as the new work package.
     *
     * @param newWorkPackage The work package object to be set.
     */
    public void setNewWorkPackage(WorkPackage newWorkPackage) {
        this.newWorkPackage = newWorkPackage;
    }

    @Override
    public int count(Map<String, FilterMeta> map) {
        return 0;
    }

    /**
     *
     * @param first the index of the first row to retrieve from the dataset
     * @param pageSize
     * @param map
     * @param map1
     * @return
     */
    @Override
    public List<WorkPackage> load(int first, int pageSize, Map<String, SortMeta> map, Map<String, FilterMeta> map1) {
        workPackageList.clear();
        workPackageList = workPackageEntityManager.getWorkPackagesInProject(
            projectData.getCurrentProject().getProjectId(), first, pageSize);
        setRowCount(workPackageEntityManager.countWorkPackagesInProject());
        return workPackageList;
    }
}
