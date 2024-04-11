package ca.bcit.infosys.snowsoftware.access.report;


import ca.bcit.infosys.snowsoftware.model.report.WorkPackageStatusReport;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;


import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * Handles CRUD operations for the WorkPackageStatusReport class.
 * This class provides methods to interact with the database for CRUD operations
 * related to WorkPackageStatusReport entities.
 * <p>
 * This class is annotated with @Dependent and @Stateless
 * for bean scope and session
 * bean type respectively, to manage the bean lifecycle.
 *
 * @author Caroline Lin
 * @version 1.0
 */
@Dependent
@Stateless
public class WorkPackageStatusReportEntityManager implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents an instance of the EntityManager to use JPA methods.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * Finds a WorkPackageStatusReport entity by its ID.
     *
     * @param wpStatusReportId The ID of the WorkPackageStatusReport entity
     *                         to find.
     * @return The found WorkPackageStatusReport entity, or null if not found.
     */
    public WorkPackageStatusReport find(int wpStatusReportId) {
        return entityManager.
                find(WorkPackageStatusReport.class, wpStatusReportId);
    }

    /**
     * Merges the state of the given WorkPackageStatusReport entity
     * into the current persistence context.
     *
     * @param wpStatusReport The WorkPackageStatusReport entity to merge.
     */
    public void merge(WorkPackageStatusReport wpStatusReport) {
        entityManager.merge(wpStatusReport);
    }

    /**
     * Persists the given WorkPackageStatusReport entity.
     *
     * @param wpStatusReport The WorkPackageStatusReport entity to persist.
     */
    public void persist(WorkPackageStatusReport wpStatusReport) {
        entityManager.persist(wpStatusReport);
        entityManager.flush();
    }

    /**
     * Removes a WorkPackageStatusReport entity by its ID.
     *
     * @param wpStatusReportId The ID of the WorkPackageStatusReport entity
     *                         to remove.
     */
    public void remove(int wpStatusReportId) {
        WorkPackageStatusReport wpStatusReport = this.find(wpStatusReportId);
        entityManager.remove(wpStatusReport);
    }

    /**
     * Finds a WorkPackageStatusReport entity by
     * its work package ID and report end date.
     *
     * @param wpid The work package ID.
     * @param date The report end date.
     * @return The found WorkPackageStatusReport entity, or null if not found.
     */
    public WorkPackageStatusReport findByWorkPackageIdAndDate(
            String wpid, LocalDate date) {
        String queryWPSR = "SELECT w FROM WorkPackageStatusReport w "
                + "WHERE w.workPackageId = :wpid AND w.reportEndDate = :date";
        TypedQuery<WorkPackageStatusReport> query = entityManager.
                createQuery(queryWPSR, WorkPackageStatusReport.class).
                setParameter("wpid", wpid).setParameter("date", date);
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

}
