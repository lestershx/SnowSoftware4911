package ca.bcit.infosys.snowsoftware.model.project;

import jakarta.enterprise.context.Dependent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serial;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * This class represents a Project in the Snow Software Solutions
 * enterprise system.
 *
 * @author Buck Sin
 * @version 1.0
 */

@Dependent
@Entity
@Table(name = "Project")
public class Project {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The id of the Employee.
     */
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "projectId")
    private String projectId;

    /**
     * The first name of the Employee.
     */
    @Column(name = "createdDate")
    private LocalDate createdDate;

    /**
     * The last date the project was modified.
     */
    @Column(name = "modifiedDate")
    private LocalDate modifiedDate;

    /**
     * The name of the last person who modified the project.
     */
    @Column(name = "modifiedBy")
    private String modifiedBy;

    /**
     * The name of the person who created the project.
     */
    @Column(name = "createdBy")
    private String createdBy;

    /**
     * The name of the project.
     */
    @Column(name = "projectName")
    private String projectName;

    /**
     * The description of the project.
     */
    @Column(name = "projectDescription")
    private String projectDescription;

    /**
     * ProjectStatus represents the status of a project.
     */
    public enum ProjectStatus {

        /**
         * The project status is open.
         */
        OPEN,

        /**
         * The project status is closed.
         */
        CLOSED,

        /**
         * The project has been deleted, thus archived.
         */
        ARCHIVED
    }

    /**
     * The status of the project.
     */
    @Column(name = "projectStatus")
    @Enumerated(EnumType.STRING)
    private ProjectStatus projectStatus;

    /**
     * The budget of the project.
     */
    @Column(name = "budget")
    private BigDecimal budget;

    /**
     * Constructor for the Project class.
     */
    public Project() {
    }

    /**
     * Constructor for the Project class.
     * 
     * @param projectId the id of the project
     * @param projectName the name of the project
     * @param projectStatus the status of the project
     * @param createdBy the name of the person who created the project
     */
    public Project(String projectId, String projectName, 
        ProjectStatus projectStatus, String createdBy) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.projectStatus = projectStatus;
        this.createdBy = createdBy;
    }

    /**
     * Getter for the project id.
     * @return projectId
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Setter for the project id.
     * @param projectId to be set
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Getter for the created date.
     * @return createdDate
     */
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Setter for the created date.
     * @param createdDate to be set
     */
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Getter for the created date.
     * @return modifiedDate
     */
    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Setter for the created date.
     * @param modifiedDate to be set
     */
    public void setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    /**
     * Getter for the modified by.
     * @return modifiedBy
     */     
    public String getModifiedBy() {
        return modifiedBy;
    }

    /**
     * Setter for the modified by.
     * @param modifiedBy to be set
     */
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    /**
     * Getter for the created by.
     * @return createdBy
     */
    public String getCreatedBy() {
        return createdBy;
    }

    /**
     * Setter for the created by.
     * @param createdBy to be set
     */
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Getter for the project name.
     * @return projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Setter for the project name.
     * @param projectName to be set
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Getter for the project description.
     * @return projectDescription
     */
    public String getProjectDescription() {
        return projectDescription;
    }

    /**
     * Setter for the project description.
     * @param projectDescription to be set
     */
    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    /**
     * Getter for the project status.
     * @return projectStatus
     */
    public ProjectStatus getProjectStatus() {
        return projectStatus;
    }

    /**
     * Setter for the project status.
     * @param projectStatus to be set
     */
    public void setProjectStatus(ProjectStatus projectStatus) {
        this.projectStatus = projectStatus;
    }

    /**
     * Getter for the budget.
     * @return budget
     */
    public BigDecimal getBudget() {
        return budget;
    }

    /**
     * Setter for the budget.
     * @param budget to be set.
     */
    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    /**
     * Compares other objects to this Project object.
     * @param o other object
     * @return true if the objects are the same, vice versa
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Project project = (Project) o;
        return Objects.equals(projectId, project.projectId)
                && Objects.equals(createdDate, project.createdDate);
    }

    /**
     * Returns hashcode of this project object.
     * @return hashcode of this project object.
     */
    @Override
    public int hashCode() {
        return Objects.hash(projectId, createdDate);
    }

    /**
     * Outputs the project info as a string.
     * @return project info as a string
     */
    @Override
    public String toString() {
        return "ID: " + projectId
                + "\nNAME: " + projectName
                + "\nPROJECT_DESC: " + projectDescription;
    }
}
