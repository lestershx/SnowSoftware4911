package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Budget;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * The ProjectData class represents the data related to projects.
 * It provides methods to manage project data, such as adding, editing, and deleting projects.
 *
 * @author Amedeo Romano, Buck Sin, Betty Nguyen
 * @version 1.0
 */
@Named("ProjectData")
@SessionScoped
public class ProjectData implements Serializable {

    @Inject
    private EmployeeData employeeData;

    private Employee currentEmployee;

    /**
     * The projectEntityManager variable is an instance of the ProjectEntityManager class.
     * It is used to manage project entities, such as adding, editing, and deleting projects.
     */
    @Inject
    private ProjectEntityManager projectEntityManager;

    /**
     * The currentProject variable represents the currently active project.
     * It holds an instance of the Project class.
     */
    private Project currentProject;

    /**
     * The projectList variable represents a list of projects.
     */
    private List<Project> projectList;

    /**
     * The newProject variable represents a new project to be added to the system.
     */
    private Project newProject;

    // delete if this is already on dev
    public void Project() {
        // keep initialization method
        projectList = new ArrayList<>();
        // check that current employee is PM (equals method needs to be debugged
        // to make sure that the values actually match
        // assuming check is already done, delete this
//        if (currentEmployee.getRole().equals(Employee.Role.PROJECT_MANAGER)) {
//            currentEmployee = employeeData.getCurrentEmployee();
//        }
    }



    /**
     * Adds a project to the system.
     *
     * @param project The project object representing the project to be added.
     * @return A string indicating the success or failure of the operation.
     */
    public String addProject(Project project) {
        return null;
    }

    /**
     * Edits a project in the system.
     *
     * @param project The project object representing the project to be edited.
     * @return A string indicating the success or failure of the operation.
     */
    public String editProject(Project project) {
        return null;
    }

    /**
     * Deletes a project from the system.
     *
     * @param projectId The ID of the project to be deleted.
     * @return A string indicating the success or failure of the operation.
     */
    public String deleteProject(int projectId) {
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
     * @param budget The budget object representing the new budget to be assigned to the project.
     * @return A string indicating the success or failure of the operation.
     */
    public String editBudget(Budget budget) {
        return null;
    }

    /**
     * Formats the budget for readability.
     *
     * @param budget the budget to format
     * @return the formatted budget
     */
    public String formatBudget(BigDecimal budget) {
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
    public List<Project> getProjectList(int employeeId) {
        employeeId = 1; // remove this after
        if (projectList != null) {
            projectList.clear();
        }
        projectList = projectEntityManager.getAllProjects(employeeId);
        return projectList;
    }
}
