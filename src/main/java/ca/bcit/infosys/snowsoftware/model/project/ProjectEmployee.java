package ca.bcit.infosys.snowsoftware.model.project;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The ProjectEmployee class represents the association between a project and
 * an employee.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Entity
@Table(name = "ProjectEmployee")
@IdClass(ProjectEmployeeId.class)
public class ProjectEmployee implements Serializable {

    /**
     * The projectId variable represents the unique identifier of a project.
     */
    @Id
    @Column(name = "projectId")
    private String projectId;

    /**
     * The employeeId variable represents the unique identifier of an employee.
     */
    @Id
    @Column(name = "employeeId")
    private int employeeId;

    /**
     * This variable represents the associated type of a ProjectEmployee.
     */
    @Column(name = "associatedType")
    private String associatedType;

    /**
     * The project variable represents the association between a project and
     * an employee.
     */
    @ManyToOne
    @JoinColumn(name = "projectId", insertable = false, updatable = false)
    private Project project;

    /**
     * The employee variable represents the association between a project
     * employee and an employee.
     */
    @ManyToOne
    @JoinColumn(name = "employeeId", insertable = false, updatable = false)
    private Employee employee;
    
    /**
     * A list of work packages that are in this project associated with this 
     * employee. This is a transient field and is not stored in the database.
     */
    @Transient
    private List<String> associatedWorkPackageIds = new ArrayList<String>();
    
    /**
     * Retrieves the project ID.
     *
     * @return The project ID as a string.
     */
    public String getProjectId() {
        return projectId;
    }

    /**
     * Sets the project ID.
     *
     * @param projectId the project ID to be set
     */
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    /**
     * Retrieves the employee ID associated with this ProjectEmployeeID object.
     *
     * @return the employee ID
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the employee ID for the ProjectEmployee.
     *
     * @param employeeId the employee ID to be set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Retrieves the associated type of the ProjectEmployee.
     *
     * @return The associated type of the ProjectEmployee.
     */
    public String getAssociatedType() {
        return associatedType;
    }

    /**
     * Sets the associated type of the ProjectEmployee.
     *
     * @param associatedType the associated type to be set
     */
    public void setAssociatedType(String associatedType) {
        this.associatedType = associatedType;
    }

    /**
     * Retrieves the project associated with the ProjectEmployee.
     *
     * @return The project associated with the ProjectEmployee.
     */
    public Project getProject() {
        return project;
    }

    /**
     * Sets the project associated with the ProjectEmployee instance.
     *
     * @param project The project to be associated with the ProjectEmployee.
     */
    public void setProject(Project project) {
        this.project = project;
    }

    /**
     * Returns the Employee associated with this ProjectEmployee.
     *
     * @return The Employee associated with this ProjectEmployee.
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Sets the Employee for the ProjectEmployee instance.
     *
     * @param employee The Employee to be set for the ProjectEmployee.
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
    
    /**
     * Returns the list of work packages in this project associated with this 
     * employee.
     * @return a list of all the work package ids associated with this employee
     */
    public List<String> getAssociatedWorkPackageIds() {
        return associatedWorkPackageIds;
    }

    /**
     * Sets the list of work packages in this project associated with this 
     * employee.
     * @param associatedWorkPackageIds a list of all the work package ids 
     *     associated with this employee
     */
    public void setAssociatedWorkPackageIds(List<String> 
        associatedWorkPackageIds) {
        this.associatedWorkPackageIds = associatedWorkPackageIds;
    }
}

/**
 * The ProjectEmployeeId class represents a composite key for linking a
 * Project and an Employee.
 * It consists of a projectId and an employeeId.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
class ProjectEmployeeId implements Serializable {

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

    /**
     * Outputs ProjectEmployee info as a string.
     * @return ProjectEmployee string
     */
    @Override
    public String toString() {
        return "ProjectEmployeeId{"
                + "projectId='" + projectId + '\''
                + ", employeeId=" + employeeId + '}';
    }
}
