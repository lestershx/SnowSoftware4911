package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.DualListModel;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The ProjectBean class represents a backing bean for any Project information
 * that needs to be displayed onto the front-end Views.
 *
 * @author Lester Shun
 * @version 1.0
 */
@Named("ProjectBean")
@RequestScoped
public class ProjectBean implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** The project's ID as an int. */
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

    /** The project's status enumeration mapped to simple Strings as a Map. */
    private static final Map<String, Project.ProjectStatus> projectStatusItems;

    /** The project manager of the current project as an Employee.*/
    private Employee projectManager;

    private DualListModel<Employee> employees;

    /** Injected EmployeeData to get the currentUser. */
    @Inject
    private EmployeeData employeeData;

    static {
        projectStatusItems = new LinkedHashMap<String, Project.ProjectStatus>();
        projectStatusItems.put("Open", Project.ProjectStatus.OPEN);
        projectStatusItems.put("Closed", Project.ProjectStatus.CLOSED);
        projectStatusItems.put("Archive", Project.ProjectStatus.CLOSED);
    }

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

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate date) {
        this.createdDate = date;
    }

    public BigDecimal getProjectBudget() {
        return projectBudget;
    }

    public void setProjectBudget(BigDecimal projectBudget) {
        this.projectBudget = projectBudget;
    }

    public Project.ProjectStatus getProjectStatus() {
        return projectStatus;
    }

    public void setProjectStatus(Project.ProjectStatus projectStatus) {
        this.projectStatus = projectStatus;
    }

    public Map<String, Project.ProjectStatus> getProjectStatusItems() {
        return projectStatusItems;
    }

    public Employee getProjectManager() {
        return projectManager;
    }

    public void addProject() {

    }
}
