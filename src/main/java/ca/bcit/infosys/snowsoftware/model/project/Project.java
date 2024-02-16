package ca.bcit.infosys.snowsoftware.model.project;

import jakarta.enterprise.context.Dependent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serial;
import java.time.LocalDate;
import java.math.BigDecimal;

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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "projectId")
    private int projectId;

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
     * The employee id of the project manager.
     */
    @Column(name = "projectEmployeeId")
    private int projectEmployeeId;

    /**
     * Constructor for the Project class.
     */
    public Project() {
    }

    /**
     * Getter for the project id.
     */
    public int getProjectId() {
        return projectId;
    }

    /**
     * Setter for the project id.
     */
    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    /**
     * Getter for the created date.
     */
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Setter for the created date.
     */
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

        /**
     * Getter for the created date.
     */
    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Setter for the created date.
     */
    public void setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    /**
     * Getter for the modified by.
     */     
    public String getModifiedBy() {
        return modifiedBy;
    }

    /**
     * Setter for the modified by.
     */
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    /**
     * Getter for the created by.
     */
    public String getCreatedBy() {
        return createdBy;
    }

    /**
     * Setter for the created by.
     */
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Getter for the project name.
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Setter for the project name.
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Getter for the project description.
     */
    public String getProjectDescription() {
        return projectDescription;
    }

    /**
     * Setter for the project description.
     */
    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    /**
     * Getter for the project status.
     */
    public ProjectStatus getProjectStatus() {
        return projectStatus;
    }

    /**
     * Setter for the project status.
     */
    public void setProjectStatus(ProjectStatus projectStatus) {
        this.projectStatus = projectStatus;
    }

    /**
     * Getter for the budget.
     */
    public BigDecimal getBudget() {
        return budget;
    }

    /**
     * Setter for the budget.
     */
    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    /**
     * Getter for the project employee id.
     */
    public int getProjectEmployeeId() {
        return projectEmployeeId;
    }

    /**
     * Setter for the project employee id.
     */
    public void setProjectEmployeeId(int projectEmployeeId) {
        this.projectEmployeeId = projectEmployeeId;
    }

}
