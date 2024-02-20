package ca.bcit.infosys.snowsoftware.access.project;

import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;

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
     * @return a list of work packages belonging to the project
     */
    public List<WorkPackage> getWorkPackagesInProject(String pid, int first, int pageSize) {
        workPackages.clear();
        workPackages = entityManager.createQuery(
            "SELECT w FROM WorkPackage w WHERE w.projectId = :projectId",
            WorkPackage.class).setParameter("projectId", pid).
            setFirstResult(first). // Set the first result index for pagination
            setMaxResults(pageSize). // Set the maximum number of results to retrieve for pagination
            getResultList();
        return workPackages;
    }

    // Count total work packages for a specific project
    public int countWorkPackagesInProject() {
        return workPackages.size();
    }
}
