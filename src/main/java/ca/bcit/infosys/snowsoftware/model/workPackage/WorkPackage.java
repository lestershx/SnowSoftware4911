package ca.bcit.infosys.snowsoftware.model.workPackage;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.project.Project.ProjectStatus;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.*;

/**
 * This class represents a work package (WP) in the Snow Software Solutions
 * enterprise system.
 *
 * @author Buck Sin
 * @version 1.0
 */
@Dependent
@Entity
@Table(name = "WorkPackage")
public class WorkPackage implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The id of the WP.
     */
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workPackageId")
    private String workPackageId;

    /**
     * The description of the work package.
     */
    @Column(name = "workPackageDescription")
    private String workPackageDescription;

    /**
     * The creation date.
     */
    @Column(name = "createdDate")
    private LocalDate createdDate;

    /**
     * The last date the work package was modified.
     */
    @Column(name = "modifiedDate")
    private LocalDate modifiedDate;

    /**
     * The name of the last person who modified the work package.
     */
    @Column(name = "modifiedBy")
    private String modifiedBy;

    /**
     * The name of the person who created the work package.
     */
    @Column(name = "createdBy")
    private String createdBy;

    /**
     * The id of the parent project of the work package.
     */
    @Column(name = "projectId")
    private String projectId;

    /**
     * The id of the parent work package.
     */
    @Column(name = "parentWorkPackageId")
    private String parentWorkPackageId;
    
    /**
     * wpStatus represents the status of a wp.
     */
    public enum WorkPackageStatus {

        /**
         * The wp status is open.
         */
        OPEN,

        /**
         * The wp status is closed.
         */
        CLOSED,

    }
    
    /**
     * The status of the work package.
     */
    @Column(name = "wpStatus")
    @Enumerated(EnumType.STRING)
    private WorkPackageStatus wpStatus;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinTable(name = "WorkPackageBudget",
            joinColumns = @JoinColumn(name = "workPackageId"),
            inverseJoinColumns = @JoinColumn(name = "personDayId"))
    private PersonDay budget;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinTable(
            name = "WorkPackageInitialEstimate",
            joinColumns = @JoinColumn(name = "workPackageId"),
            inverseJoinColumns = @JoinColumn(name = "personDayId"))
    private PersonDay initialEstimate;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "WorkPackageEstimate",
            joinColumns = @JoinColumn(name = "workPackageId"),
            inverseJoinColumns = @JoinColumn(name = "personDayId"))
    private List<PersonDay> estimates;

    /**
     * Constructor for the WorkPackage class.
     */
    public WorkPackage() {
    }

    /**
     * Getter for the wp id.
     *
     * @return wp id
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Setter for the wp id.
     *
     * @param workPackageId the wp id
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Getter for the wp description.
     *
     * @return wp description
     */
    public String getWorkPackageDescription() {
        return workPackageDescription;
    }

    /**
     * Setter for the wp description.
     *
     * @param workPackageDescription the wp description
     */
    public void setWorkPackageDescription(String workPackageDescription) {
        this.workPackageDescription = workPackageDescription;
    }

    /**
     * Getter for the created date.
     *
     * @return created date
     */
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Setter for the created date.
     *
     * @param createdDate the created date
     */
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Getter for the modified date.
     *
     * @return modified date
     */
    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Setter for the modified date.
     *
     * @param modifiedDate modified date
     */
    public void setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    /**
     * Getter for the modified by.
     *
     * @return modified person's name
     */
    public String getModifiedBy() {
        return modifiedBy;
    }

    /**
     * Setter for the modified by.
     *
     * @param modifiedBy name of the person
     */
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    /**
     * Getter for the created by.
     *
     * @return created person's name
     */
    public String getCreatedBy() {
        return createdBy;
    }

    /**
     * Setter for the created by.
     *
     * @param createdBy the person's name
     */
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Getter for the project id.
     *
     * @return project id
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Setter for the project id.
     *
     * @param projectId pid
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Getter for the parent work package id.
     *
     * @return parent wp id
     */
    public String getParentWorkPackageId() {
        return parentWorkPackageId;
    }

    /**
     * Setter for the parent work package id.
     *
     * @param parentWorkPackageId parent wp id
     */
    public void setParentWorkPackageId(String parentWorkPackageId) {
        this.parentWorkPackageId = parentWorkPackageId;
    }

    /**
     * Returns the budget for this WorkPackage.
     *
     * @return the budget for this WorkPackage
     */
    public PersonDay getBudget() {
        return budget;
    }

    /**
     * Sets the budget for this WorkPackage.
     *
     * @param budget the budget to be set for this WorkPackage
     */
    public void setBudget(PersonDay budget) {
        this.budget = budget;
    }

    /**
     * Returns the initial estimate for this WorkPackage.
     *
     * @return the initial estimate for this WorkPackage
     */
    public PersonDay getInitialEstimate() {
        return initialEstimate;
    }

    /**
     * Sets the initial estimate for this WorkPackage.
     *
     * @param initialEstimate the initial estimate to be set for this
     *                        WorkPackage
     */
    public void setInitialEstimate(PersonDay initialEstimate) {
        this.initialEstimate = initialEstimate;
    }

    /**
     * Returns the list of estimates for this WorkPackage.
     *
     * @return the list of estimates for this WorkPackage
     */
    public List<PersonDay> getEstimates() {
        return estimates;
    }

    /**
     * Sets the list of estimates for this WorkPackage.
     *
     * @param estimates the list of estimates to be set for this WorkPackage
     */
    public void setEstimates(List<PersonDay> estimates) {
        this.estimates = estimates;
    }
    
    /**
     * Getter for the project status.
     * @return projectStatus
     */
    public WorkPackageStatus getWpStatus() {
        return wpStatus;
    }

    /**
     * Setter for the work package status.
     * @param wpStatus to be set
     */
    public void setWpStatus(WorkPackageStatus wpStatus) {
        this.wpStatus = wpStatus;
    }
    
    /**
     * Returns the ID with only the portion after the ".".
     * @return shortId - the portion of the wpId without the projectId.
     */
    public String getShortId() {
        int dotIndex = workPackageId.indexOf('.');
        return workPackageId.substring(dotIndex + 1);
    }
    

    /**
     * Returns the work package info as a string.
     *
     * @return work package info as a string
     */
    @Override
    public String toString() {
        return
                "ID: " + workPackageId
                        + "\nPROJECT_ID: " + projectId
                        + "\nPARENT_WP_ID: " + parentWorkPackageId;
    }

    /**
     * Compares this WorkPackage object with another object for equality.
     * Two WorkPackage objects are considered equal
     * if they have the same workPackageId,
     * createdDate, modifiedDate, projectId, and parentWorkPackageId.
     *
     * @param o the object to compare with this WorkPackage
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkPackage that = (WorkPackage) o;
        return Objects.equals(workPackageId, that.workPackageId)
                && Objects.equals(workPackageDescription,
                that.workPackageDescription)
                && Objects.equals(createdDate, that.createdDate)
                && Objects.equals(modifiedDate, that.modifiedDate)
                && Objects.equals(projectId, that.projectId)
                && Objects.equals(parentWorkPackageId,
                that.parentWorkPackageId);
    }

    /**
     * Generates a hash code for this WorkPackage object.
     * The hash code is based on workPackageId, createdDate,
     * modifiedDate, projectId, and parentWorkPackageId.
     *
     * @return a hash code value for this WorkPackage object
     */
    @Override
    public int hashCode() {
        return Objects.hash(workPackageId, workPackageDescription,
                createdDate, modifiedDate, projectId, parentWorkPackageId);
    }
}
