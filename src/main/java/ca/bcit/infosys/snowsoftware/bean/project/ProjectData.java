package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The ProjectData class represents the data related to projects.
 * It provides methods to manage project data, such as adding,
 * editing, and deleting projects.
 *
 * @author Amedeo Romano, Buck Sin, Betty Nguyen, Lester Shun
 * @version 1.0
 */
@Named("ProjectData")
@SessionScoped
public class ProjectData implements Serializable {

    /**
     * A map to hold the status labels for a project.
     */
    private static Map<String, Project.ProjectStatus> statusItems;

    static {
        statusItems = new LinkedHashMap<>();
        statusItems.put("Open", Project.ProjectStatus.OPEN);
        statusItems.put("Closed", Project.ProjectStatus.CLOSED);
        statusItems.put("Archived", Project.ProjectStatus.ARCHIVED);
    }

    /**
     * The projectEntityManager variable is an instance of
     * the ProjectEntityManager class. It is used to manage
     * project entities, such as adding, editing, and deleting projects.
     */
    @Inject
    private ProjectEntityManager projectEntityManager;

    /**
     * Used to get the current employee logged in.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * Used to get the current employee logged in.
     */
    @Inject
    private WorkPackageData workPackageData;

    /**
     * The current employee logged in to the system.
     */
    private Employee currentEmployee;

    /**
     * The currentProject variable represents the currently active project.
     * It holds an instance of the Project class.
     */
    private Project currentProject;

    /**
     * The projectList variable represents a list of projects based on filters.
     */
    private List<Project> projectList;

    /**
     * The List of projects belonging to the currently logged in Employee,
     * results are not filtered by status.
     */
    private List<Project> employeeProjects;

    /**
     * The List of Employees assigned to the current project.
     */
    private List<Employee> employeesAssignedToProject;

    /**
     * The selected filter tab for filtering projects by status.
     */
    private String selectedTabOutcome;

    /**
     * The current active filter tab for filtering projects.
     */
    private int activeIndex;

    /**
     * The default project status for a new project.
     */
    private Project.ProjectStatus status = Project.ProjectStatus.OPEN;

    /**
     * The current date used for report generation.
     */
    private Date currentDate;

    /**
     * Constructor: initializes the project list and sets active
     * filter tab to 'ALL' projects, sets current employee, and
     * instantiates current project.
     */
    @PostConstruct
    public void init() {
        currentDate = new Date();
        currentProject = new Project();
        projectList = new ArrayList<>();
        employeesAssignedToProject = new ArrayList<>();
        selectedTabOutcome = "ALL";
        currentEmployee = employeeData.getCurrentEmployee();
    }

    /**
     * Getter for the status items stored in the map.
     *
     * @return statusItems as a Map
     */
    public Map<String, Project.ProjectStatus> getStatusItems() {
        return statusItems;
    }

    /**
     * Gets the selected project status.
     *
     * @return the selected status.
     */
    public Project.ProjectStatus getStatus() {
        return status;
    }

    /**
     * Sets the selected project status.
     *
     * @param status the selected status
     */
    public void setStatus(Project.ProjectStatus status) {
        this.status = status;
    }

    /**
     * Gets the current active filter tab index.
     *
     * @return the active filter tab index
     */
    public int getActiveIndex() {
        return activeIndex;
    }

    /**
     * Sets the current active filter tab index.
     *
     * @param activeIndex to set
     */
    public void setActiveIndex(int activeIndex) {
        this.activeIndex = activeIndex;
    }

    /**
     * The project selected.
     *
     * @return the current project to display the view
     */
    public Project getCurrentProject() {
        return currentProject;
    }

    /**
     * Sets the selected project.
     *
     * @param currentProject to set
     */
    public void setCurrentProject(Project currentProject) {
        this.currentProject = currentProject;
    }

    /**
     * Adds a project to the system.
     *
     * @param project The project object representing the project to be added.
     * @return A string indicating the success or failure of the operation.
     */
    @Transactional
    public String addProject(Project project) {
        try {
            projectEntityManager.persist(project);
            projectEntityManager.assignEmployee(project.getProjectId(),
                    currentEmployee.getEmployeeId(), true);
            return "success";
        } catch (PersistenceException p) {
            return "failure";
        }
    }

    /**
     * Edits a project in the system.
     * @param project the updated project
     */
    @Transactional
    public void editProject(Project project) {
        project.setModifiedDate(LocalDate.now());
        project.setModifiedBy(currentEmployee.getFirstName()
                + " " + currentEmployee.getLastName());
        project.setProjectName(project.getProjectName());
        project.setProjectDescription(project.getProjectDescription());
        project.setProjectStatus(project.getProjectStatus());
        project.setBudget(project.getBudget());
        try {
            projectEntityManager.merge(project);
        } catch (PersistenceException p) {
            System.out.println("Error in edit project.");
        }
    }

    /**
     * Deletes a project from the system.
     *
     * @param projectId The ID of the project to be deleted.
     * @return A string indicating the success or failure of the operation.
     */
    public String deleteProject(String projectId) {
        return null;
    }

    /**
     * Saves the changes made to the current project.
     *
     * @return A string indicating the success or failure of the save operation.
     */
    public String save() {
        return null;
    }

    /**
     * Edits the budget of a project.
     *
     * @param personDay The budget object representing the new budget
     *                  to be assigned to the project.
     * @return A string indicating the success or failure of the operation.
     */
    public String editBudget(PersonDay personDay) {
        return null;
    }

    /**
     * Archives a project.
     *
     * @param project the project to be archived.
     * @return null for page redirection
     */
    public String archiveProject(Project project) {
        project.setProjectStatus(Project.ProjectStatus.ARCHIVED);
        projectEntityManager.merge(project);
        return null;
    }

    /**
     * Formats the budget for readability.
     *
     * @param budget the budget to format
     * @return the formatted budget
     */
    public String formatBudget(BigDecimal budget) {
        if (budget == null) {
            return "";
        }
        DecimalFormat df = new DecimalFormat("#,###");
        return df.format(new BigDecimal(String.valueOf(budget)));
    }

    /**
     * Gets the list of all projects in the database
     * that are assigned to the specified Project Manager.
     *
     * @return the list of all projects under management of
     *         the specified Project Manager
     */
    public List<Project> getProjectList() {
        projectList.clear();
        if (employeeData.isSupervisor()) {
            projectList = projectEntityManager.getAllProjectsByStatus(
                selectedTabOutcome);
        } else {
            projectList = projectEntityManager.
                getProjectsByStatusAssigned(selectedTabOutcome,
                    currentEmployee.getEmployeeId());
        }
        return projectList;
    }

    /**
     * Gets the list of all projects by filter in the database
     * that are assigned to the specified Project Manager.
     *
     * @param selectedTab the selected filter tab
     * @param i           the current active index
     */
    public void filterProjectList(String selectedTab, int i) {
        setActiveIndex(i);
        this.selectedTabOutcome = selectedTab;
        projectList.clear();
        projectList = projectEntityManager.
            getProjectsByStatusAssigned(selectedTabOutcome,
                currentEmployee.getEmployeeId());
    }

    /**
     * Renders the edit project modal dialog on click of
     * the edit button for the specified project.
     *
     * @param p the selected project
     */
    public void showEditProjectModalDialog(Project p) {
        PrimeFaces.current().executeScript("PF('editProjectDialog').show();");
        setCurrentProject(p);
    }

    /**
     * Opens the "Assign Employees" Dialog on the ProjectList View.
     *
     * @param p the Project to open the dialog for.
     */
    public void showAssignEmployeesDialog(Project p) {
        PrimeFaces.current().executeScript(
                "PF('assignEmployeesDialog').show();");
        // Trigger the action method
        setCurrentProject(p);
    }

    /**
     * Gets the current project selected by id.
     *
     * @param pid the project id.
     * @return redirection to the selected project details page.
     */
    public String getCurrentProjectById(String pid) {
        workPackageData.removeCurrentWorkPackage();
        setCurrentProject(projectEntityManager.find(pid));
        return "projectDetails";
    }

    /**
     * Checks to see if a project exists with the current project id.
     *
     * @param pid the project id as a string.
     * @return true if pid is taken, false otherwise.
     */
    public boolean doesProjectExist(String pid) {
        Project result = projectEntityManager.find(pid);
        return !(result == null);
    }

    /**
     * Gets the Employees assigned to the current project for the
     * current supervisor.
     *
     * @return List of Employees assigned to current project.
     */
    public List<Employee> getAssignedEmployees() {
        return projectEntityManager.getEmployeesByProject(
                currentProject.getProjectId(),
                employeeData.getCurrentEmployee());
    }

    /**
     * Gets the all Employees assigned to the current project
     * (not supervisor specific).
     *
     * @return List of Employees assigned to current project.
     */
    public List<Employee> getAllAssignedEmployees() {
        return projectEntityManager.getAllEmployeesByProject(
            currentProject.getProjectId());
    }

    /**
     * Gets the Project Manager of the current project.
     *
     * @return Employee that is managing the current project
     */
    public Employee getProjectManager() {
        return projectEntityManager.getManagerByProject(
                currentProject.getProjectId());
    }

    /**
     * Given an input project, will check if the current user
     * is the project manager of that project.
     *
     * @param project the input project.
     * @return true if current user is manager, false if not
     */
    public boolean isProjectManager(Project project) {
        Employee manager = projectEntityManager.getManagerByProject(
            project.getProjectId());
        return currentEmployee.equals(manager);
    }

    /**
     * Assign the given employee id to the current project.
     *
     * @param employeeId employeeId of the Employee to assign to the current
     *                   project.
     */
    public void assignEmployee(int employeeId) {
        try {
            projectEntityManager.assignEmployee(currentProject.getProjectId(),
                    employeeId, false);
        } catch (PersistenceException p) {
            System.out.println(p.getMessage());
        }
    }

    /**
     * Remove all currently "ASSIGNED" Employees from the current project.
     */
    public void resetAssignedEmployees() {
        projectEntityManager.removeAllEmployeesFromProject(
            currentProject.getProjectId(), currentEmployee);
    }

    /**
     * Getter for employeeProjects.
     *
     * @return employeeProjects
     */
    public List<Project> getEmployeeProjects() {
        return employeeProjects;
    }

    /**
     * Setter for employeeProjects.
     *
     * @param employeeProjects to set
     */
    public void setEmployeeProjects(
            List<Project> employeeProjects) {
        this.employeeProjects = employeeProjects;
    }

    /**
     * Initializes the list of the logged in Employee's projects.
     */
    public void initializeList() {

        employeeProjects = projectEntityManager.getProjectsByEmployeeId(
            currentEmployee.getEmployeeId());

        /*
         * Manually add the Time-off special project that is not associated with
         * any employee (common to all employees)
         */
        Project timeOffProject = projectEntityManager.find("010");
        if (timeOffProject != null) {
            employeeProjects.add(timeOffProject);
        }
    }

    /**
     * Gets the list of all projects in the database
     * that are assigned to the specified Project Manager.
     *
     * @return the list of all projects under management of
     *         the specified Project Manager
     */
    public List<Project> getProjectListManagedByCurrentUser() {
        // Default to ALL projects
        selectedTabOutcome = "ALL"; 
        projectList.clear();
        projectList = projectEntityManager.
            getProjectsByStatusAssigned(selectedTabOutcome,
                currentEmployee.getEmployeeId());
        return projectList;
    }



    /**
     * Method to handle the action of the command button.
     */
    public void submit() {
        // Perform any action needed when the button is clicked
        System.out.println("Submit button clicked");
    }

    /**
     * Getter for current date.
     *
     * @return current date
     */
    public String getCurrentDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("MMM dd yyyy");
        return formatter.format(currentDate);
    }
    
    /**
     * Getter for current date.
     * @param currentDate the current date
     */
    public void setCurrentDate(Date currentDate) {
        this.currentDate = currentDate;
    }
}
