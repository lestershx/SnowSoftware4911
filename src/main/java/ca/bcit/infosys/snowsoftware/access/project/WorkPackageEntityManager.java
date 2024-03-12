package ca.bcit.infosys.snowsoftware.access.project;

import ca.bcit.infosys.snowsoftware.model.project.ProjectEmployee;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackageEmployee;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackageEmployeeId;

import jakarta.persistence.TypedQuery;
import jakarta.resource.spi.work.Work;

/**
 * Handles CRUD operations for the WorkPackage class.
 *
 * @author Buck Sin
 * @version 1.0
 */
@Dependent
@Stateless
public class WorkPackageEntityManager implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents an instance of the EntityManager to use JPA methods.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * The list of work packages in a project.
     */
    private List<WorkPackage> workPackages = new ArrayList<>();

    /**
     * Find a WP from the database.
     *
     * @param workPackageId primary key of the WP record.
     * @return the WorkPackage with key = workPackageId, null if not found.
     */
    public WorkPackage find(String workPackageId) {
        return entityManager.find(WorkPackage.class, workPackageId);
    }

    /**
     * Persist WP record into the database. WP ID must be unique.
     *
     * @param workPackage the record to be persisted.
     */
    public void persist(WorkPackage workPackage) {
        entityManager.persist(workPackage);
        entityManager.flush();
    }

    /**
     * Merge WP record fields into existing database record.
     *
     * @param workPackage the record to be merged.
     */
    public void merge(WorkPackage workPackage) {
        entityManager.merge(workPackage);
    }

    /**
     * Remove WP record from the database.
     *
     * @param workPackageId primary key of the WP record.
     */
    public void remove(String workPackageId) {
        WorkPackage wp = find(workPackageId);
        entityManager.remove(wp);
    }

    /**
     * Gets all the work packages belonging to the specified
     * project identified by project ID.
     *
     * @param pid the project ID
     * @param first the first index of the dataset
     * @param pageSize the page size for pagination
     * @return a list of work packages belonging to the project
     */
    public List<WorkPackage> getWorkPackagesInProject(
        String pid, int first, int pageSize) {
        return entityManager.createQuery(
            "SELECT w FROM WorkPackage w WHERE w.projectId = :projectId",
                WorkPackage.class).setParameter("projectId", pid).
                // Set the first result index for pagination
                setFirstResult(first).
                // Set the maximum number of results to retrieve for pagination
                setMaxResults(pageSize).getResultList();
    }

    /**
     * Counts the total work packages for a specific project.
     *
     * @return the number of work package records.
     */
    public int countWorkPackagesInProject() {
        return workPackages.size();
    }

    /**
     * Gets the Budget ID of the specified work package.
     *
     * @param wpid the work package id.
     * @return the budget id.
     */
    public int getBudgetIdByWorkPackage(String wpid) {
        return entityManager.createQuery(
                "SELECT wb.budgetId FROM WorkPackage w"
                    + " INNER JOIN WorkPackageBudget wb ON"
                    + " w.workPackageId = wb.workPackageId WHERE"
                    + " w.workPackageId = :workPackageId", Integer.class).
            setParameter("workPackageId", wpid).getSingleResult();
    }

    /**
     * Gets the Estimated Budget ID of the specified work package.
     *
     * @param wpid the work package id.
     * @return the estimated budget id.
     */
    public int getEstimatedBudgetIdByWorkPackage(String wpid) {
        return entityManager.createQuery(
                "SELECT wb.budgetId FROM WorkPackage w "
                    + "INNER JOIN WorkPackageEstimatedBudget wb ON"
                    + " w.workPackageId = wb.workPackageId "
                    + "WHERE w.workPackageId = :workPackageId",
                Integer.class).
            setParameter("workPackageId", wpid).
            getSingleResult();
    }

    /**
     * Gets the Employee ID of the Responsible Engineer who
     * manages the specified work package.
     *
     * @param wpid the work package id.
     * @return the employee id of the Responsible Engineer
     *         who manages the specified work package
     */
    public int getResponsibleEngineerId(String wpid) {
        TypedQuery<Integer> query = entityManager.createQuery(
            "SELECT we.compositeId.employeeId "
                + "FROM WorkPackageEmployee we "
                + "JOIN WorkPackage w ON we.compositeId.workPackageId = "
                + "w.workPackageId "
                + "WHERE w.workPackageId = :workPackageId "
                + "AND we.associatedType = 'MANAGED'", Integer.class);
        query.setParameter("workPackageId", wpid);
        List<Integer> results = query.getResultList();
        if (!results.isEmpty()) {
            // Get the managed employee per work package (can only have one)
            return results.get(0);
        } else {
            // Indicate no managed employee found
            return -1;
        }
    }

    /**
     * Assigns an Employee to a WorkPackage who
     * manages the specified work package.
     *
     * @param wpid the work package id.
     * @param eid the employee id.
     */
    public void assignEmployee(String wpid, int eid) {
        WorkPackageEmployeeId compositeId = new WorkPackageEmployeeId();
        compositeId.setEmployeeId(eid);
        compositeId.setWorkPackageId(wpid);

        WorkPackageEmployee we = new WorkPackageEmployee(compositeId);
        we.setEmployeeId(eid);
        we.setWorkPackageId(wpid);
        we.setAssociatedType("ASSIGNED");
        
        entityManager.merge(we);
    }

    /**
     * Assigns an Employee to a WorkPackage who
     * manages the specified work package.
     *
     * @param wpid the work package id.
     * @param eid the employee id.
     */
    public void assignResponsibleEngineer(String wpid, int eid) {
        //sets all the employees in this work package to ASSIGNED
        String query1 = "UPDATE WorkPackageEmployee w SET w.associatedType = "
            + "'ASSIGNED' WHERE "
            + "w.compositeId.workPackageId = :wpid";
            
        entityManager.createQuery(query1).
            setParameter("wpid", wpid).
            executeUpdate();

        WorkPackageEmployeeId compositeId = new WorkPackageEmployeeId();
        compositeId.setEmployeeId(eid);
        compositeId.setWorkPackageId(wpid);

        WorkPackageEmployee we = new WorkPackageEmployee(compositeId);
        we.setEmployeeId(eid);
        we.setWorkPackageId(wpid);
        we.setAssociatedType("MANAGED");
        
        entityManager.merge(we);
    }
    
    /**
     * Unassigns an Employee from a workpackage.
     * 
     * @param wpid the work package id.
     * @param eid the employee id.
     */
    public void unassign(String wpid, int eid) {
        WorkPackageEmployeeId compositeId = new WorkPackageEmployeeId();
        compositeId.setEmployeeId(eid);
        compositeId.setWorkPackageId(wpid);
        WorkPackageEmployee result = entityManager.find(
            WorkPackageEmployee.class, compositeId);
        entityManager.remove(result);
    }

    public List<WorkPackageEmployee> getEmployeesByWorkPackage(String wpid) {
        try {
            String queryString = "SELECT wpe FROM WorkPackageEmployee wpe WHERE "
                + "wpe.compositeId.workPackageId = :workPackageId";
            TypedQuery<WorkPackageEmployee> query = entityManager.
                createQuery(queryString, WorkPackageEmployee.class);
            query.setParameter("workPackageId", wpid);
            return query.getResultList();
        } catch (NoResultException e) {
            return null;
        }
    }
}
