package ca.bcit.infosys.snowsoftware.model.project;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;

/**
 * The ProjectEmployee class represents the association between a project and
 * an employee.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Entity
@Table(name = "ProjectEmployee")
public class ProjectEmployee implements Serializable {
    /**
     * This compositeId is its own class and contains the employeeId and
     * the project id.
     */
    @EmbeddedId
    private ProjectEmployeeId compositeId;

    /**
     * This variable represents the associated type of ProjectEmployee.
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
     * Default no arg constructor.
     */
    public ProjectEmployee() {
    }

    /**
     * Represents the join relationship between a project and employee.
     * An employee can either be the project manager or an employee
     * assigned to a project.
     *
     * @param compKey the composite key
     */
    public ProjectEmployee(ProjectEmployeeId compKey) {
        compositeId = compKey;
    }

    /**
     * Retrieves the project ID.
     *
     * @return The project ID as a string.
     */
    public String getProjectId() {
        return compositeId.getProjectId();
    }

    /**
     * Sets the project ID.
     *
     * @param projectId the project ID to be set
     */
    public void setProjectId(String projectId) {
        compositeId.setProjectId(projectId);
    }

    /**
     * Retrieves the employee ID associated with this ProjectEmployeeID object.
     *
     * @return the employee ID
     */
    public int getEmployeeId() {
        return compositeId.getEmployeeId();
    }

    /**
     * Sets the employee ID for the ProjectEmployee.
     *
     * @param employeeId the employee ID to be set
     */
    public void setEmployeeId(int employeeId) {
        compositeId.setEmployeeId(employeeId);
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
     * Outputs ProjectEmployee info as a string.
     * @return ProjectEmployee string
     */
    @Override
    public String toString() {
        return "ProjectEmployeeId{"
            + "projectId='" + compositeId.getProjectId() + '\''
            + ", employeeId=" + compositeId.getEmployeeId() + '}';
    }
}
