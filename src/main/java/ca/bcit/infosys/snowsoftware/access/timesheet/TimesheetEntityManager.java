package ca.bcit.infosys.snowsoftware.access.timesheet;

import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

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
    @Transactional
    public void remove(Timesheet timesheet) {

        entityManager.remove(entityManager.
            contains(timesheet) ? timesheet : entityManager.merge(timesheet));
    }

    /**
     * Return all Timesheet instances corresponding to an Employee.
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
        return getTimesheets(query);
    }

    /**
     * Filters an employee's timesheets and finds all timesheets
     * that have the status of the one passed in.
     *
     * @param status as the status we want to filter
     *               the timesheets by
     * @param id the employee id
     * @return an array of timesheets that are tentative
     */
    public Timesheet[] filterTimesheetsByStatus(
        Timesheet.ApprovalStatus status, int id) {
        TypedQuery<Timesheet> query =
            entityManager.createQuery("select t from Timesheet t WHERE"
                    + " t.employeeId = :eid AND t.approvalStatus = :status",
                Timesheet.class);
        query.setParameter("eid", id);
        query.setParameter("status", status);

        return getTimesheets(query);
    }

    /**
     * Adds timesheets returned from a query, converting the
     * result from a list to an array of Timesheet objects.
     *
     * @param query for timesheet table
     * @return an array of timesheets from the database
     *         as a result of the given query
     */
    private Timesheet[] getTimesheets(TypedQuery<Timesheet> query) {
        List<Timesheet> timesheets = query.getResultList();
        Timesheet[] timesheetArray = new Timesheet[timesheets.size()];
        for (int i = 0; i < timesheetArray.length; i++) {
            timesheetArray[i] = timesheets.get(i);
        }
        return timesheetArray;
    }

    /**
     * Get all Timesheet records from the database
     * that belong to the Employee who is logged in.
     *
     * @param status     the status of the timesheet
     * @param employeeId the id of the current employee
     * @return a list of all Timesheets that belong to the Employee
     */
    public List<Timesheet> getTimesheetsByStatus(
        String status, int employeeId) {
        String queryTimesheet = "SELECT t FROM Timesheet t "
            + "WHERE t.employeeId = :employeeId";
        String queryStatus;
        if (!status.equals("ALL")) {
            queryStatus = " AND t.approvalStatus = :status";
            TypedQuery<Timesheet> query = entityManager.createQuery(
                    queryTimesheet + queryStatus, Timesheet.class).
                setParameter("employeeId", employeeId);
            if (status.equals("TENTATIVE")) {
                return query.setParameter("status",
                    Timesheet.ApprovalStatus.TENTATIVE).getResultList();
            } else if (status.equals("APPROVED")) {
                return query.setParameter("status",
                    Timesheet.ApprovalStatus.APPROVED).getResultList();
            } else {
                return query.setParameter("status",
                    Timesheet.ApprovalStatus.DENIED).getResultList();
            }
        } else {
            return entityManager.createQuery(queryTimesheet, Timesheet.class).
                setParameter("employeeId", employeeId).getResultList();
        }
    }

    /**
     * Get timesheet based on the timesheet id.
     *
     * @param tsid timesheet id
     * @return a timesheet object
     */
    public Timesheet getTimesheetById(int tsid) {
        String queryTimesheet = "SELECT t FROM Timesheet t "
                + "WHERE t.timesheetId = :tsid";
        TypedQuery<Timesheet> query =
                entityManager.createQuery(queryTimesheet, Timesheet.class).
                        setParameter("tsid", tsid);
        return query.getSingleResult();
    }

    /**
     * Getter for the entityManager.
     *
     * @return entityManager
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }
}
