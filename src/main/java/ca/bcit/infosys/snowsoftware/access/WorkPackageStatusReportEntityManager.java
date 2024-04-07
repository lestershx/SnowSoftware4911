package ca.bcit.infosys.snowsoftware.access;


import ca.bcit.infosys.snowsoftware.model.report.WorkPackageStatusReport;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.Column;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.io.Serial;
import java.io.Serializable;

/**
 * Handles CRUD operations for the WorkPackage class.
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

    public WorkPackageStatusReport find (String wpStatusReportId) {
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

    public void remove(String wpStatusReportId){
        WorkPackageStatusReport wpStatusReport = this.find(wpStatusReportId);
        entityManager.remove(wpStatusReport);
    }
}
