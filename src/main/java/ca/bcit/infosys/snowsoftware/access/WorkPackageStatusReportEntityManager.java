package ca.bcit.infosys.snowsoftware.access;


import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.report.WorkPackageStatusReport;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackageEstimate;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * Handles CRUD operations for the WorkPackageStatusReport class.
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

    public WorkPackageStatusReport find(int wpStatusReportId) {
        return entityManager
                .find(WorkPackageStatusReport.class, wpStatusReportId);
    }

    public void merge(WorkPackageStatusReport wpStatusReport){
        entityManager.merge(wpStatusReport);
    }

    public void persist(WorkPackageStatusReport wpStatusReport) {
        entityManager.persist(wpStatusReport);
        entityManager.flush();
    }

    public void remove(int wpStatusReportId){
        WorkPackageStatusReport wpStatusReport = this.find(wpStatusReportId);
        entityManager.remove(wpStatusReport);
    }

    public WorkPackageStatusReport findByWorkPackageIdAndDate(String wpid, LocalDate date) {
        String queryWPSR = "SELECT w FROM WorkPackageStatusReport w " +
                "WHERE w.workPackageId = :wpid AND w.reportEndDate = :date";
        TypedQuery<WorkPackageStatusReport> query = entityManager.
                createQuery(queryWPSR, WorkPackageStatusReport.class).
                setParameter("wpid", wpid).setParameter("date", date);
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public void persistWPPD(WorkPackageEstimate wpest) {
        entityManager.persist(wpest);
        entityManager.flush();
    }

}
