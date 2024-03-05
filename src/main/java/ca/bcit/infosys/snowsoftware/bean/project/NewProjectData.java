package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.util.Message;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;
import org.primefaces.PrimeFaces;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * The NewProjectData class represents a backing bean for any
 * Project information that needs to be displayed onto the front-end Views.
 *
 * @author Lester Shun
 * @version 1.0
 */
@Named("ProjectBean")
@RequestScoped
public class NewProjectData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** Injected EmployeeData to get the currentUser. */
    @Inject
    private EmployeeData employeeData;

    /** Injected ProjectData to CRUD Project information.*/
    @Inject
    private ProjectData projectData;

    /** The project's ID as a String. */
    private String projectId;

    /** The project's name as a String. */
    private String projectName;

    /** The project's description as a String. */
    private String description;

    /** The project's creation date as a LocalDate. */
    private LocalDate createdDate;

    /** The project's budget as a BigDecimal. */
    private BigDecimal projectBudget;

    /** The project's status as an ProjectStatus enumerated type. */
    private Project.ProjectStatus projectStatus;

    /** The project manager of the current project as an Employee.*/
    private Employee projectManager;

    /**
     * Determines whether the project modal dialogue is for a new project
     * or editing and existing project.
     */
    private boolean editMode;

    /**
     * Initializing function to retrieve the current employee and assign
     * it as a project manager.
     */
    @PostConstruct
    public void init() {
        projectManager = employeeData.getCurrentEmployee();
    }

    /**
     * Getter for the project Id.
     *
     * @return projectId - the project id as a String.
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Setter for the project Id.
     *
     * @param projectId the project's new Id as a String.
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Getter for the project name.
     *
     * @return projectName - the project's name as a String
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Setter for the project name.
     *
     * @param projectName the project's new name as a String
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Getter for the project description.
     *
     * @return description - the project's description as a String
     */
    public String getDescription() {
        return description;
    }

    /**
     * Setter for the project description.
     * @param description the project's description as a String
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter for the project's creation date.
     * @return createdDate - the project's creation date as a LocalDate.
     */
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Setter for the project's creation date.
     * @param date - the project's creation date as a LocalDate.
     */
    public void setCreatedDate(LocalDate date) {
        this.createdDate = date;
    }

    /**
     * Getter for the project's budget.
     * @return projectBudget as a BigDecimal.
     */
    public BigDecimal getProjectBudget() {
        return projectBudget;
    }

    /**
     * Setter for the project's budget.
     * @param projectBudget - the project's budget as a BigDecimal
     */
    public void setProjectBudget(BigDecimal projectBudget) {
        this.projectBudget = projectBudget;
    }

    /**
     * Getter for the project's manager.
     * @return projectManager - the project's manager as an Employee type.
     */
    public Employee getProjectManager() {
        return projectManager;
    }

    /**
     * Gets the mode of for the project modal dialogue.
     *
     * @return whether the add new project or edit project
     *         button was clicked by the user
     */
    public boolean isEditMode() {
        return editMode;
    }

    /**
     * Sets the mode for the project modal dialogue.
     *
     * @param editMode the mode to be set
     */
    public void setEditMode(boolean editMode) {
        this.editMode = editMode;
    }

    /**
     * Edits a project in the system.
     *
     * @param project The project object representing the project to be edited.
     * @return A string indicating the success or failure of the operation.
     */
    @Transactional
    public void editProject(Project project) {
        editMode = true;

        project.setModifiedDate(LocalDate.now());
        project.setModifiedBy(projectManager.getFirstName());
        project.setProjectName(projectName);
        project.setProjectDescription(description);
        project.setProjectStatus(Project.ProjectStatus.OPEN);
        project.setBudget(projectBudget);

        String result = projectData.editProject(project);
        if (result.equals("success")) {
            clearFields();
            PrimeFaces.current().executeScript("PF('newProjectDialog').hide()");
        }
    }

    /**
     * Adds a new Project into the database.
     */
    @Transactional
    public void addProject() {
        editMode = false;
        Project newProject = new Project();
        newProject.setProjectId(projectId);
        newProject.setCreatedDate(LocalDate.now());
        newProject.setModifiedDate(LocalDate.now());
        newProject.setCreatedBy(projectManager.getFirstName());
        newProject.setModifiedBy(projectManager.getFirstName());
        newProject.setProjectName(projectName);
        newProject.setProjectDescription(description);
        newProject.setProjectStatus(Project.ProjectStatus.OPEN);
        newProject.setBudget(projectBudget);

        String result = projectData.addProject(newProject);
        if (result.equals("success")) {
            clearFields();
            PrimeFaces.current().executeScript("PF('newProjectDialog').hide()");
        }
    }

    /**
     * Clear the fields after project is successfully added.
     */
    public void clearFields() {
        projectId = "";
        projectName = "";
        description = "";
        projectBudget = null;
    }

    /**
     * Checks to see if the project id is unique.
     *
     * @param context   The FacesContext instance for the current request.
     * @param component The UIComponent being validated.
     * @param value     The value of the component being validated.
     * @throws ValidatorException If the project ID is not unique,
     *      a ValidatorException is thrown containing an error message.
     */
    public void validateProjectIdUnique(FacesContext context,
                                        UIComponent component, Object value) {
        String id = (String) value;

        if (projectData.doesProjectExist(id)) {
            FacesMessage message = Message.getMessage(
                "messages", "projectIdUnique", null);
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            throw new ValidatorException(message);
        }
    }
}
