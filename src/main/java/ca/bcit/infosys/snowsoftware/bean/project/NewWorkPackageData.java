package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.PersonDayEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.Flash;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import org.primefaces.PrimeFaces;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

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

    /**
     * The serial version UID.
     */
    @Serial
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

    /**
     * The WorkPackageEntityManager class that stores WorkPackage related
     * information.
     */
    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /**
     * The PersonDayEntityManager class that stores PersonDay related
     * information.
     */
    @Inject
    private PersonDayEntityManager personDayEntityManager;

    /**
     * The TimesheetRowEntityManager class is responsible for managing
     * TimesheetRow entities. It provides methods to perform operations on
     * timesheeetRows, such as adding, editing, and deleting timesheetRows.
     */
    @Inject
    private TimesheetRowEntityManager timesheetRowEntityManager;

    /**
     * The EmployeeData class that stores Employee related information.
     * Used to get current Employee to set created by and modified by.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * The current WorkPackage being edited. Used to hold the current
     * WorkPackage from WorkPackageData.
     */
    private WorkPackage currentWorkPackage;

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
     * The selectedEngineerId variable represents the responsible engineer
     */
    private int selectedEngineerId;

    /**
     * Initializes the form data.
     */
    @PostConstruct
    public void init() {
        engineers = employeeEntityManager.getAllEmployees();
        clear();
    }

    /**
     * Clears the form data.
     */
    public void clear() {
        projectId = "";
        selectedEngineerId = 0;
        selectedEngineer = "";
        workPackageId = "";
        parentWorkPackageId = "";
        budgetData.init();
    }

    /**
     * Loads the data required to create a new work package.
     */
    public void loadCreateData() {
        clear();
        loadCurrentProjectData();
    }

    /**
     * Loads the data required to edit a work package.
     */
    public void loadCurrentProjectData() {
        if (projectData.getCurrentProject() != null) {
            projectId = projectData.getCurrentProject().getProjectId();
            projectName = projectData.getCurrentProject().getProjectName();
        }
    }

    /**
     * Loads the current data from ProjectData and WorkPackageData.
     *
     * @param workPackage     the work package to load
     *                        (null if creating a new work package)
     * @param workPackagePath the work package path from parent to child
     */
    public void loadCurrentData(WorkPackage workPackage,
            List<String> workPackagePath) {
        clear();
        loadCurrentProjectData();
        // loads selected work package data
        if (workPackage != null) {
            workPackageData.setCurrentWorkPackage(workPackage);
        }
        // loads the current work package data
        if (workPackageData.getCurrentWorkPackage() != null) {
            currentWorkPackage = workPackageData.getCurrentWorkPackage();
            workPackageId = getWorkPackageIdFromPath(workPackagePath);
            parentWorkPackageId = formatParentWPFromPath(workPackagePath);
            selectedEngineerId = workPackageEntityManager.getResponsibleEngineerId(workPackageId);
        }
        // loads the current budget data
        if (workPackageData.getCurrentWorkPackage().getBudget() != null) {
            budgetData.load(workPackageData.getCurrentWorkPackage().getBudget());
        }
    }

    /**
     * Creates a new work package from the form data and persists it.
     *
     * @return the new work package if successful, otherwise null
     */
    @Transactional
    public WorkPackage createNewWorkPackage() {
        // Create a new PersonDay object from the form data
        try {
            personDayEntityManager.persist(budgetData.getCurrentPersonDay());
        } catch (PersistenceException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }

        Employee currentEmployee = employeeData.getCurrentEmployee();

        // Creates a new work package from the form data
        WorkPackage workPackage = new WorkPackage();

        workPackage.setWorkPackageId(packWorkPackageId());
        workPackage.setProjectId(projectId);
        workPackage.setParentWorkPackageId(unformatParentWP(parentWorkPackageId));
        workPackage.setCreatedDate(LocalDate.now());
        workPackage.setCreatedBy(currentEmployee.getFirstName()
                + " " + currentEmployee.getLastName());
        workPackage.setWpStatus(WorkPackage.WorkPackageStatus.OPEN);
        workPackage.setBudget(budgetData.getCurrentPersonDay());

        // Merge the work package to make it managed by EntityManager
        // sets the current work package to the new work package created
        try {
            workPackageEntityManager.merge(workPackage);
            currentWorkPackage = workPackageEntityManager.find(workPackage
                    .getWorkPackageId());
        } catch (PersistenceException e) {
            System.out.println("Error persisting workPackage: " + e.getMessage());
            return null;
        }
        // Assigns the responsible engineer to the work package
        try {
            workPackageEntityManager.assignResponsibleEngineer(workPackage
                    .getWorkPackageId(), selectedEngineerId);
        } catch (PersistenceException e) {
            System.out.println("Error assigning responsible engineer: " + e
                    .getMessage());
            return null;
        }

        return currentWorkPackage;
    }

    /**
     * Updates the work package from the form data and persists it.
     *
     * @return the updated work package
     */
    @Transactional
    public WorkPackage updateWorkPackage() {
        currentWorkPackage = workPackageData.getCurrentWorkPackage();

        // Create a new PersonDay object from the form data
        PersonDay editedPersonDay = budgetData.getCurrentPersonDay();
        int currentPDId = currentWorkPackage.getBudget().getPersonDayId();
        editedPersonDay.setPersonDayId(currentPDId);
        // Merge PersonDay, if it fails, return null
        try {
            personDayEntityManager.merge(editedPersonDay);
        } catch (PersistenceException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }

        Employee currentEmployee = employeeData.getCurrentEmployee();
        // Updates the work package from the form data
        WorkPackage workPackage = workPackageEntityManager.find(currentWorkPackage.getWorkPackageId());
        workPackage.setWorkPackageId(packWorkPackageId());
        workPackage.setProjectId(projectId);
        workPackage.setParentWorkPackageId(unformatParentWP(parentWorkPackageId));
        workPackage.setModifiedDate(LocalDate.now());
        workPackage.setModifiedBy(currentEmployee.getFirstName()
                + " " + currentEmployee.getLastName());
        workPackage.setBudget(budgetData.getCurrentPersonDay());
        // Merge the work package to make it managed by EntityManager
        try {
            workPackageEntityManager.merge(workPackage);
            workPackageEntityManager.find(workPackage.getWorkPackageId());
        } catch (PersistenceException e) {
            System.out.println("Error persisting workPackage: " + e
                    .getMessage());
            return null;
        }

        // Assigns the responsible engineer to the work package
        try {
            workPackageEntityManager.assignResponsibleEngineer(workPackage
                    .getWorkPackageId(), selectedEngineerId);
        } catch (PersistenceException e) {
            System.out.println("Error assigning responsible engineer: " + e
                    .getMessage());
            return null;
        }

        return workPackage;
    }

    /**
     * Navigates to the next modal. Used if the form is a New Work Package
     * form. If form data is valid will set the newWorkPackage in
     * WorkPackageData and add the work package to the list of work packages.
     *
     * @return empty string, opens the Assign Employees dialog
     */
    public String nextAction() {
        // TODO: delete the following code if not needed
        // FacesContext context = FacesContext.getCurrentInstance();
        // Flash flash = context.getExternalContext().getFlash();
        // flash.setKeepMessages(true);

        // validate the work package
        if (!validateWorkPackage()) {
            workPackageId = ""; // reset workPackageId so Next button remains on screen
            return "";
        }

        // validate the parent work package
        if (!validateEligibleParent()) {
            workPackageId = ""; // reset workPackageId so Next button remains on screen
            return "";
        }

        // save the work package data
        WorkPackage newWorkPackage = createNewWorkPackage();

        // save the current work package in the WorkPackageData
        workPackageData.setNewWorkPackage(newWorkPackage);
        workPackageData.addWorkPackage();

        clear();
        // if successful show the Assign Employees dialog
        workPackageData.showAssignEmployeesWPDialog(currentWorkPackage);
        // close the current dialog
        PrimeFaces.current().executeScript("PF('createWorkPackageForm').hide()"
                + ";");
        PrimeFaces.current().ajax().update("PF('workPackageList')");
        return "";
    }

    /**
     * Gets the child work package ID from the work package path.
     *
     * @param workPackagePath the work package path from parent to child.
     * @return the work package ID
     */
    private String getWorkPackageIdFromPath(List<String> workPackagePath) {
        if (workPackagePath.isEmpty()) {
            return "";
        }
        return workPackagePath.get(workPackagePath.size() - 1);
    }

    /**
     * Formats the parent work package ID from the work package path.
     *
     * @param workPackagePath the work package path from parent to child.
     * @return the formatted parent work package ID
     */
    private String formatParentWPFromPath(List<String> workPackagePath) {
        if (workPackagePath.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(workPackagePath.get(0));
        for (int i = 1; i < workPackagePath.size() - 1; i++) {
            sb.append(".").append(workPackagePath.get(i));
        }
        return sb.toString();
    }

    /**
     * Unformats the parent work package ID.
     *
     * @param formattedParentWPId the formatted parent work package ID
     * @return the unformatted parent work package ID
     */
    private String unformatParentWP(String formattedParentWPId) {
        if (formattedParentWPId == null || formattedParentWPId.isEmpty()) {
            return null;
        }
        return formattedParentWPId.replace(".", "");
    }

    /**
     * Checks if the work package is valid. If not valid, show an error message.
     * TODO: implement error message
     */
    public boolean validateWorkPackage() {
        FacesContext context = FacesContext.getCurrentInstance();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                context.getViewRoot().getLocale());

        if (workPackageId == null || workPackageId.isEmpty() || workPackageId.isBlank()) {
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "empty or blank workPackageId", bundle.getString("workPackageInvalid"));
            context.addMessage("createWorkPackageForm:workPackageId", message);

            return false;
        }

        // validate packedWorkPackageId if it exists in database
        if (workPackageEntityManager.find(packWorkPackageId()) != null) {
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "workPackageId already exists", bundle.getString("workPackageAlreadyExists"));
            context.addMessage("createWorkPackageForm:workPackageId", message);
            return false;
        }

        return true;
    }

    /**
     * Check if the work package can be a parent or not.
     * 
     * @return true if it can be a parent, otherwise false
     */
    public boolean validateEligibleParent() {
        FacesContext context = FacesContext.getCurrentInstance();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                context.getViewRoot().getLocale());

        // validate if parent work package id exist
        if (workPackageEntityManager.find(parentWorkPackageId) == null) {
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "parentWorkPackageId does not exist", bundle.getString("parentWPNotExists"));
            context.addMessage("createWorkPackageForm:parentWorkPackageId", message);

            return false;
        }

        TimesheetRow[] associatedTSRows = timesheetRowEntityManager.findByWorkPackageId(workPackageId);

        for (TimesheetRow tsRow : associatedTSRows) {
            if (tsRow.calculateRowTotalHours() != 0) {
                // TODO: add error message if work package already has logged hours
                FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
                        "parentWorkPackageId already has logged hours", bundle.getString("workPackageHasHours"));
                context.addMessage("createWorkPackageForm:parentWorkPackageId", message);
                return false;
            }
        }

        return true;
    }

    /**
     * Packs the work package ID if there is a parent work package ID by
     * appending parentWorkPackageId to workPackageId.
     */
    public String packWorkPackageId() {
        if (parentWorkPackageId != null) {
            return unformatParentWP(parentWorkPackageId) + workPackageId;
        }
        return workPackageId;
    }

    /**
     * Saves the form data and returns the next page. Used if the form is an
     * Edit Work Package form.
     *
     * @return outcome, empty string.
     */
    public String saveAction() {
        WorkPackage updatedWorkPackage = updateWorkPackage();
        workPackageData.editWorkPackage(updatedWorkPackage);
        return "";
    }

    /**
     * Deletes the work package and returns the current page.
     *
     * @return the current page
     */
    public String deleteAction() {
        try {
            workPackageEntityManager.remove(currentWorkPackage.getWorkPackageId());
        } catch (PersistenceException e) {
            System.out.println("Error: " + e.getMessage());
            return "";
        }
        workPackageData.deleteWorkPackage(currentWorkPackage.getWorkPackageId());
        workPackageData.createWorkPackageNodes();
        return "";
    }

    /**
     * Cancels the form data.
     *
     * @return the current page
     */
    public String cancelAction() {
        clear();
        return "";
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

    /**
     * Gets the current work package, used for editing.
     */
    public WorkPackage getCurrentWorkPackage() {
        return currentWorkPackage;
    }

    /**
     * Sets the current work package, used for editing.
     *
     * @param currentWorkPackage the current work package
     */
    public void setCurrentWorkPackage(WorkPackage currentWorkPackage) {
        this.currentWorkPackage = currentWorkPackage;
    }

    /**
     * Gets the selected engineer ID.
     *
     * @return the selected engineer ID
     */
    public int getSelectedEngineerId() {
        return selectedEngineerId;
    }

    /**
     * Sets the selected engineer ID.
     *
     * @param selectedEngineerId the selected engineer ID
     */
    public void setSelectedEngineerId(int selectedEngineerId) {
        this.selectedEngineerId = selectedEngineerId;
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
