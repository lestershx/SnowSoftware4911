package ca.bcit.infosys.snowsoftware.model.workPackage;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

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
public class WorkPackage implements Serializable{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The id of the WP.
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workPackageId")
    private String workPackageId;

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
     * Constructor for the WorkPackage class.
    */
    public WorkPackage() {
    }

    /**
     * Getter for the wp id.
    */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Setter for the wp id.
    */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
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
     * Getter for the modified date.
    */
    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Setter for the modified date.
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
     * Getter for the project id.
    */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Setter for the project id.
    */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Getter for the parent work package id.
    */
    public String getParentWorkPackageId() {
        return parentWorkPackageId;
    }

    /**
     * Setter for the parent work package id.
    */
    public void setParentWorkPackageId(String parentWorkPackageId) {
        this.parentWorkPackageId = parentWorkPackageId;
    }
    
    /**
     * Returns the work package info as a string
     * @return work package info as a string
     */
    public String toString() {
    	return 
        "ID: " + workPackageId + 
        "\nPROJECT_ID: " + projectId + 
        "\nPARENT_WP_ID: " + parentWorkPackageId;
    }
}
