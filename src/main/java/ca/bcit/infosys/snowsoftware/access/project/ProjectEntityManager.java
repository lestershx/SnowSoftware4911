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
            + "p.createdBy = e.firstName WHERE e.employeeId = :employeeId";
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
    public List<Project> getAllProjects() {
        String queryString = "SELECT p FROM Project p";
         TypedQuery<Project> query = entityManager.createQuery(queryString, 
        		 Project.class);
         return query.getResultList();
    };
    
    /**
     * Retrieve all employees associated to a project
     * @param projectId the id of the project
     * @return a list of ProjectEmployee objects with list of WP worked by 
     * each employee
     */
    public List<ProjectEmployee> getEmployeesByProject(String projectId) {
    	try {
        	//first query to retrieve all the projectEmployee objects
    		String queryString = "SELECT e FROM ProjectEmployee e WHERE "
    				+ "e.projectId = :projectId";
            TypedQuery<ProjectEmployee> query = entityManager
            		.createQuery(queryString, ProjectEmployee.class);
            query.setParameter("projectId", projectId);
            List<ProjectEmployee> projectEmployeeList =  query.getResultList();
            
            //second query to get all work packages in this project
        	String queryString2 = "SELECT e FROM WorkPackageEmployee e JOIN "
        			+ "e.workPackage w WHERE w.projectId = :projectId";
            TypedQuery<WorkPackageEmployee> query2 = entityManager
            		.createQuery(queryString2, WorkPackageEmployee.class);
            query2.setParameter("projectId", projectId);
            List<WorkPackageEmployee> workPackageEmployeeList = query2
            		.getResultList();
        	
            //map the work packages associated with each employee to each 
            //projectEmployee object
        	HashMap<Integer, List<String>> employeeWorkPackagesMap = 
        			new HashMap<Integer, List<String>>();

            for(int i = 0; i < workPackageEmployeeList.size(); i++) {
            	int employeeId = workPackageEmployeeList.get(i)
            			.getEmployeeId();
            	String workPackageId = workPackageEmployeeList.get(i)
            			.getWorkPackageId();
            	
            	if(employeeWorkPackagesMap.containsKey(employeeId)) {
            		employeeWorkPackagesMap.get(employeeId).add(workPackageId);
            	} else {
            		employeeWorkPackagesMap.put(employeeId, 
            				new ArrayList<String>(){{add(workPackageId);}} );
            	}            	
            }
            
            for(int i = 0; i < projectEmployeeList.size(); i++) {
            	int employeeId = projectEmployeeList.get(i).getEmployeeId();
            	if(employeeWorkPackagesMap.containsKey(employeeId)) {
            		projectEmployeeList.get(i).setAssociatedWorkPackageIds
            		(employeeWorkPackagesMap.get(employeeId));
            	}
            }

            return projectEmployeeList;
    	} catch (NoResultException e) {
    		return null;
    	}        
    }
}
