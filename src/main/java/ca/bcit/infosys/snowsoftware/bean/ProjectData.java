package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.model.project.Budget;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * The ProjectData class represents the data related to projects.
 * It provides methods to manage project data, such as adding, editing, and deleting projects.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("ProjectData")
@SessionScoped
public class ProjectData implements Serializable {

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

    //delete if this is already on dev
    public void Project() {
        //keep initialization method
        projectList = new ArrayList<>();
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

    public List<Project> getProjectList() {
        if (projectList != null) {
            projectList.clear();
        }
        projectList = projectEntityManager.getAllProjects();
        return projectList;
    }
}
