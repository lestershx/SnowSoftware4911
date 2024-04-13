package ca.bcit.infosys.snowsoftware.model.project;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

/**
 * This class represents the composite key for the ProjectEmployee class.
 * The composite key is made up of the projectId and the employeeId.
 * The ProjectEmployeeId class is used to link a Project and an Employee
 * in the ProjectEmployee class.
 * 
 * @author Lester
 * @version 1.0
 */
@Embeddable
public class ProjectEmployeeId implements Serializable {

    /**
     * The projectId represents the unique identifier of a project.
     */
    private String projectId;

    /**
     * The employeeId represents the unique identifier of an employee.
     * It is used as part of a composite key to link a Project and an
     * Employee in the ProjectEmployeeId class.
     */
    private int employeeId;

    /**
     * Returns the project ID associated with this object.
     *
     * @return the project ID
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Sets the project ID for the instance of the ProjectEmployeeId class.
     *
     * @param projectId the project ID to be set
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Returns the employee ID associated with this object.
     *
     * @return the employee ID
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the employee ID for the instance of the ProjectEmployeeId class.
     *
     * @param employeeId the employee ID to be set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Compares this ProjectEmployeeId object with the specified object for
     * equality.
     *
     * @param o the object to be compared for equality
     * @return true if the specified object is equal to this
     *      ProjectEmployeeId object, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ProjectEmployeeId that = (ProjectEmployeeId) o;
        return employeeId == that.employeeId && Objects.equals(projectId,
            that.projectId);
    }

    /**
     * Computes the hash code value for this ProjectEmployeeId object. The
     * hash code is computed
     * using the projectId and employeeId fields of the object.
     *
     * @return the hash code value for this ProjectEmployeeId object
     */
    @Override
    public int hashCode() {
        return Objects.hash(projectId, employeeId);
    }

}
