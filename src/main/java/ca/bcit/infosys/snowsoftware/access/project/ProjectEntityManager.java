package ca.bcit.infosys.snowsoftware.access.project;

import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.project.ProjectEmployee;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackageEmployee;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Handles CRUD operations for the Project class.
 *
 * @author Buck Sin, Betty Nguyen
 * @version 1.0
 */

@Dependent
@Stateless
public class ProjectEntityManager implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents an instance of the EntityManager to use JPA methods.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * Find a Project from the database.
     *
     * @param projectId primary key of the Project record.
     * @return the Project with key = projectId, null if not found.
     */
    public Project find(String projectId) {
        return entityManager.find(Project.class, projectId);
    }

    /**
     * Persist Project record into the database. Project ID must be unique.
     *
     * @param project the record to be persisted.
     */
    public void persist(Project project) {
        entityManager.persist(project);
        entityManager.flush();
    }

    /**
     * Merge Project record fields into existing database record.
     *
     * @param project the record to be merged.
     */
    public void merge(Project project) {
        entityManager.merge(project);
    }

    /**
     * Remove Project record from the database.
     *
     * @param projectId primary key of the Project record.
     */
    public void remove(String projectId) {
        Project project = find(projectId);
        entityManager.remove(project);
    }

    /**
     * Get all Project records from the database
     * that are assigned to the specified Project Manager.
     *
     * @param status the status of the project
     * @param employeeId the id of the current employee
     * @return a list of all Projects assigned to the Project Manager.
     */
    public List<Project> getProjectsByStatus(String status, int employeeId) {
        String queryProject = "SELECT p FROM Project p JOIN Employee e ON "
            + "p.createdBy = CONCAT(e.firstName, ' ', e.lastName) WHERE e.employeeId = :employeeId";
        String queryStatus;
        if (!status.equals("ALL")) {
            queryStatus = " AND p.projectStatus = :projectStatus";
            TypedQuery<Project> query = entityManager.createQuery(
                    queryProject + queryStatus, Project.class).
                setParameter("employeeId", employeeId);
            if (status.equals("OPEN")) {
                return query.setParameter("projectStatus",
                    Project.ProjectStatus.OPEN).getResultList();
            } else if (status.equals("CLOSED")) {
                return query.setParameter("projectStatus",
                    Project.ProjectStatus.CLOSED).getResultList();
            } else {
                return query.setParameter("projectStatus",
                    Project.ProjectStatus.ARCHIVED).getResultList();
            }
        } else {
            return entityManager.createQuery(queryProject, Project.class).
                setParameter("employeeId", employeeId).getResultList();
        }
    }

    /**
     * Retrieve all employees associated to a project.
     * @param projectId the id of the project
     * @return a list of ProjectEmployee objects
     */
    public List<ProjectEmployee> getEmployeesByProject(String projectId) {
    	try {
    		String queryString = "SELECT e FROM ProjectEmployee e WHERE "
    				+ "e.projectId = :projectId";
            TypedQuery<ProjectEmployee> query = entityManager.
            		createQuery(queryString, ProjectEmployee.class);
            query.setParameter("projectId", projectId);
            List<ProjectEmployee> projectEmployeeList =  query.getResultList();

            return projectEmployeeList;
    	} catch (NoResultException e) {
    		return null;
    	}        
    }

    public List<Project> getProjectsByEmployeeId(int eid) {
        List<ProjectEmployee> temp = entityManager.createQuery(
            "SELECT p FROM ProjectEmployee p WHERE"
                + " p.employee.employeeId = :employeeId",
            ProjectEmployee.class).setParameter("employeeId", eid).getResultList();

        List<Project> projects = new ArrayList<>();
        for (ProjectEmployee pe : temp) {
            projects.add(pe.getProject());
        }
        return projects;
    }
}
