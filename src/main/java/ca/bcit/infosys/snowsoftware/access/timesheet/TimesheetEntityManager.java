package ca.bcit.infosys.snowsoftware.access.timesheet;

import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * Handles CRUD operations for the Timesheet class.
 *
 * @author Stanley Chow
 * @version 1.0
 */
@Dependent
@Stateless
public class TimesheetEntityManager implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents an instance of the EntityManager to use JPA methods.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * Find a Timesheet from the database.
     *
     * @param id primary key of the Timesheet record.
     * @return the Timesheet with key = id, null if not found.
     */
    public Timesheet find(int id) {
        return entityManager.find(Timesheet.class, id);
    }

    /**
     * Persist Timesheet record into the database. Timesheet ID must be unique.
     *
     * @param timesheet the record to be persisted.
     */
    public void persist(Timesheet timesheet) {
        entityManager.persist(timesheet);
        entityManager.flush();
    }

    /**
     * Merge Timesheet record fields into existing database record.
     *
     * @param timesheet the record to be merged.
     */
    public void merge(Timesheet timesheet) {
        entityManager.merge(timesheet);
    }

    /**
     * Remove Timesheet record from the database.
     *
     * @param timesheet the record to be removed.
     */
    public void remove(Timesheet timesheet) {
        entityManager.remove(timesheet);
    }

    /**
     * Return all Timesheet instances corresponding to a Employee.
     *
     * @param id of the employee
     * @return Timesheet[] of all records in belonging to an Employee.
     */
    public Timesheet[] getAll(int id) {
        TypedQuery<Timesheet> query =
                entityManager.createQuery("select t from Timesheet t WHERE"
                                + " t.employeeId = :eid",
                        Timesheet.class);
        query.setParameter("eid", id);
        List<Timesheet> timesheets = query.getResultList();
        Timesheet[] timesheetArray = new Timesheet[timesheets.size()];
        for (int i = 0; i < timesheetArray.length; i++) {
            timesheetArray[i] = timesheets.get(i);
        }
        return timesheetArray;
    }
}
