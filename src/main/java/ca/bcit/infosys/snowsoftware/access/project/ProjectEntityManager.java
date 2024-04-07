package ca.bcit.infosys.snowsoftware.access.project;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.project.ProjectEmployee;
import ca.bcit.infosys.snowsoftware.model.project.ProjectEmployeeId;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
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
    public List<Project> getProjectsByStatusAssigned(
            String status, int employeeId) {
        String queryProject = "SELECT p FROM Project p JOIN Employee e ON "
            + "p.createdBy = CONCAT(e.firstName, ' ', e.lastName) "
            + "WHERE e.employeeId = :employeeId";
        String queryStatus;
        if (!status.equals("ALL")) {
            queryStatus = " AND p.projectStatus = :projectStatus";
            TypedQuery<Project> query = entityManager.createQuery(
                    queryProject + queryStatus, Project.class).
                setParameter("employeeId", employeeId);
            return getProjectsByStatus(status, query);
        } else {
            return entityManager.createQuery(queryProject, Project.class).
                setParameter("employeeId", employeeId).getResultList();
        }
    }

    /**
     * Gets all projects filtered by status.
     *
     * @param status the status of the project
     * @param query the query
     * @return list of projects
     */
    private List<Project> getProjectsByStatus(String status,
                                              TypedQuery<Project> query) {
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
    }

    /**
     * Get all Project records from the database
     * except for the project 010.
     *
     * @param status the status of the project
     * @return a list of all Projects.
     */
    public List<Project> getAllProjectsByStatus(String status) {
        String queryProject = "SELECT p FROM Project p "
                + "WHERE p.projectId != :excludedId";
        String queryStatus = "";
        if (!status.equals("ALL")) {
            queryStatus = " AND p.projectStatus = :projectStatus";
        }
        TypedQuery<Project> query = entityManager.createQuery(
            queryProject + queryStatus, Project.class);
        if (!status.equals("ALL")) {
            query.setParameter("projectStatus", status);
        }
        // Exclude project "010" explicitly
        List<Project> resultList = query.
                setParameter("excludedId", "010").getResultList();
        // Remove project "010" from the resultList if it's present
        resultList.removeIf(project -> "010".equals(project.getProjectId()));
        return resultList;
    }


    /**
     * Retrieve all employees associated to a project given the
     * currentEmployee (usually supervisor).
     *
     * @param projectId the id of the project
     * @param currentEmployee the currentEmployee
     * @return a list of ProjectEmployee objects
     */
    public List<Employee> getEmployeesByProject(String projectId,
                                                Employee currentEmployee) {
        String queryString = "SELECT e FROM Employee e JOIN ProjectEmployee pe "
            + "ON e.employeeId = pe.compositeId.employeeId "
            + "WHERE pe.compositeId.projectId = :projectId "
            + "AND pe.associatedType = 'ASSIGNED'"
            + "AND e.supervisor = :currentUser ";
        TypedQuery<Employee> query = entityManager.createQuery(
            queryString, Employee.class);
        query.setParameter("projectId", projectId);
        query.setParameter("currentUser", currentEmployee);
        return query.getResultList();
    }

    /**
     * Retrieve all employees associated to a project.
     *
     * @param projectId the id of the project
     * @return a list of ProjectEmployee objects
     */
    public List<Employee> getAllEmployeesByProject(String projectId) {
        String queryString = "SELECT e FROM Employee e JOIN ProjectEmployee pe "
            + "ON e.employeeId = pe.compositeId.employeeId "
            + "WHERE pe.compositeId.projectId = :projectId "
            + "AND pe.associatedType = 'ASSIGNED'";
        TypedQuery<Employee> query = entityManager.createQuery(
            queryString, Employee.class);
        query.setParameter("projectId", projectId);
        return query.getResultList();
    }

    /**
     * Returns the ProjectManager of the given ProjectId.
     *
     * @param projectId ProjectId of the targeted Project.
     * @return the Employee in charge of the Project.
     */
    public Employee getManagerByProject(String projectId) {
        try {
            String queryString = "SELECT e FROM Employee e "
                + "JOIN ProjectEmployee pe "
                + "ON e.employeeId = pe.compositeId.employeeId "
                + "WHERE pe.compositeId.projectId = :projectId "
                + "AND pe.associatedType = 'CREATED'";
            TypedQuery<Employee> query = entityManager.createQuery(
                queryString, Employee.class);
            query.setParameter("projectId", projectId);

            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    /**
     * Assigns an Employee to a Project.
     *
     * @param pid the project id.
     * @param eid the employee id.
     * @param manager boolean whether the employee is a manager.
     */
    public void assignEmployee(String pid, int eid, boolean manager) {
        ProjectEmployeeId compositeId = new ProjectEmployeeId();
        compositeId.setEmployeeId(eid);
        compositeId.setProjectId(pid);

        ProjectEmployee pe = new ProjectEmployee(compositeId);
        pe.setEmployeeId(eid);
        pe.setProjectId(pid);

        if (manager) {
            pe.setAssociatedType("CREATED");
        } else {
            pe.setAssociatedType("ASSIGNED");
        }
        entityManager.merge(pe);
    }

    /**
     * Remove all "ASSIGNED" Employees from the given Project under
     * the current project manager.
     *
     * @param pid the project id that you want to remove Employees from.
     * @param projectManager the project manager of the Employee
     */
    public void removeAllEmployeesFromProject(String pid,
                                              Employee projectManager) {
        entityManager.createQuery("DELETE FROM ProjectEmployee pe "
                + "WHERE pe.compositeId.projectId = :pid "
                + "AND pe.associatedType = 'ASSIGNED' "
                + "AND pe.compositeId.employeeId IN "
                + "(SELECT e.employeeId FROM Employee e "
                + "WHERE e.supervisor = :supervisor)").
            setParameter("pid", pid).
            setParameter("supervisor", projectManager).executeUpdate();
    }

    /**
     * Fetch all Projects belonging to an Employee.
     *
     * @param eid is the employeeId
     * @return list of projects belonging to the Employee
     */
    public List<Project> getProjectsByEmployeeId(int eid) {
        List<ProjectEmployee> temp = entityManager.createQuery(
            "SELECT p FROM ProjectEmployee p WHERE"
                + " p.employee.employeeId = :employeeId",
            ProjectEmployee.class).setParameter("employeeId", eid).
            getResultList();

        List<Project> projects = new ArrayList<>();
        for (ProjectEmployee pe : temp) {
            projects.add(pe.getProject());
        }
        return projects;
    }
}
