package ca.bcit.infosys.snowsoftware.access.timesheet;

import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import java.io.Serial;
import java.io.Serializable;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.util.List;

/**
 * Handles CRUD operations for the TimesheetRow class.
 *
 * @author Stanley Chow
 * @version 1.0
 *
 */
@Dependent
@Stateless
public class TimesheetRowEntityManager implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    
    /** Constant for the number 4.    */
    private static final int FOUR = 4;
    
    /** Constant for the number 5.    */
    private static final int FIVE = 5;
    
    /** Constant for the number 7.    */
    private static final int SEVEN = 7;
    
    /** Constant for the number 8.    */
    private static final int EIGHT = 8;
    
    /** Constant for the number 10.    */
    private static final int TEN = 10;

    /**
     * Represents an instance of the EntityManager to use JPA methods.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * Find a TimesheetRow from the database.
     * @param id primary key of the TimesheetRow record.
     * @return the TimesheetRow with key = id, null if not found.
     */
    public TimesheetRow find(int id) {
        return entityManager.find(TimesheetRow.class, id);
    }


    /**
     * Persist TimesheetRow record into the database. TimesheetRow ID
     * must be unique.
     *
     * @param row is the TimesheetRow to be persisted.
     */
    public void persist(TimesheetRow row) {
        entityManager.persist(row);
        entityManager.flush();
    }

    /**
     * Merge TimesheetRow record fields into existing database record.
     * @param timesheetRow the record to be merged.
     * @return the managed instance
     */
    public TimesheetRow merge(TimesheetRow timesheetRow) {
        return entityManager.merge(timesheetRow);
    }

    /**
     * Remove TimesheetRow record from the database.
     * @param timesheetRow the record to be removed.
     */
    @Transactional
    public void remove(TimesheetRow timesheetRow) {

        /*
        If the input timesheetRow is managed by the EM remove it from the
        persistence context (db). If the timesheetRow is currently detached,
        attach it and then remove it from the persistence context.
         */
        TimesheetRow row = find(timesheetRow.getTimesheetRowId());
        entityManager.merge(row);
        entityManager.remove(row);
        entityManager.flush();

    }

    /**
     * Return all Timesheet rows that belong to the input Timesheet id.
     * @param id of the timesheet
     * @return TimesheetRows[] corresponding to the Timesheet id provided
     */
    public TimesheetRow[] findById(int id) {
        TypedQuery<TimesheetRow> query =
            entityManager.createQuery("select tr from TimesheetRow tr WHERE"
                    + " tr.timesheet.timesheetId = :tid",
                TimesheetRow.class);
        query.setParameter("tid", id);
        List<TimesheetRow> rows = query.getResultList();
        TimesheetRow[] rowArray = new TimesheetRow[rows.size()];
        for (int i = 0; i < rowArray.length; i++) {
            rowArray[i] = rows.get(i);
        }
        return rowArray;
    }

    /**
     * Return all Timesheet rows that belong to the input WorkPackage ID.
     * @param workPackageId id of the Work Package
     * @return TimesheetRow[] corresponding to the WorkPackage ID provided
     */
    public TimesheetRow[] findByWorkPackageId(String workPackageId) {
        TypedQuery<TimesheetRow> query =
                entityManager.createQuery("select tr from TimesheetRow tr "
                                +  "WHERE tr.workPackageId = :workPackageId",
                TimesheetRow.class);
        query.setParameter("workPackageId", workPackageId);
        List<TimesheetRow> rows = query.getResultList();
        TimesheetRow[] rowArray = new TimesheetRow[rows.size()];
        for (int i = 0; i < rowArray.length; i++) {
            rowArray[i] = rows.get(i);
        }
        return rowArray;
    }
    
    /**
     * Return all Timesheet rows that belong to the input project ID.
     * @param projectId id of the project
     * @return TimesheetRow[] corresponding to the project ID provided
     */
    public TimesheetRow[] findByProjectId(String projectId) {
        TypedQuery<TimesheetRow> query =
                entityManager.createQuery("select tr from TimesheetRow tr "
                                +  "WHERE tr.projectId = :projectId",
                TimesheetRow.class);
        
        
        query.setParameter("projectId", projectId);

        List<TimesheetRow> rows = query.getResultList();
        TimesheetRow[] rowArray = new TimesheetRow[rows.size()];
        for (int i = 0; i < rowArray.length; i++) {
            rowArray[i] = rows.get(i);
        }
        return rowArray;
    }
    
    /**
     * Returns Timesheet rows that belong to the input project ID with a
     * specified end date.
     * 
     * @param projectId id of the project
     * @param endDate the end date of the requested timesheetRows
     * @return TimesheetRow[] corresponding to the project ID and enddate
     */
    public TimesheetRow[] findByProjectId(String projectId, String endDate) {
        
        TypedQuery<TimesheetRow> query = entityManager.createQuery(
                "SELECT tr FROM TimesheetRow tr " 
                + "JOIN Timesheet t ON tr.timesheetId = t.timesheetId " 
                + "WHERE tr.projectId = :projectId " 
                + "AND t.endDate = :endDate", TimesheetRow.class);
        
        query.setParameter("projectId", projectId);
        int year = Integer.parseInt(endDate.substring(0, FOUR), TEN);
        int month = Integer.parseInt(endDate.substring(FIVE, SEVEN), TEN);
        int day = Integer.parseInt(endDate.substring(EIGHT, TEN), TEN);
        
        query.setParameter("endDate", java.time.LocalDate.of(year, month, day));
        List<TimesheetRow> rows = query.getResultList();
        TimesheetRow[] rowArray = new TimesheetRow[rows.size()];
        for (int i = 0; i < rowArray.length; i++) {
            rowArray[i] = rows.get(i);
        }
        return rowArray;
    }
    
    /**
     * Return all Timesheet rows that belong to the input project ID.
     * 
     * @param workPackageId - the workpackage id
     * @param employeeId - the employee id
     * @return TimesheetRow[] corresponding to the project ID provided
     */
    public TimesheetRow[] findByWorkPackageEmployeeId(String workPackageId, 
            int employeeId) {
        
        TypedQuery<TimesheetRow> query = entityManager.createQuery(
                "SELECT tr FROM TimesheetRow tr " 
                + "JOIN Timesheet t ON tr.timesheetId = t.timesheetId " 
                + "WHERE tr.workPackageId = :workPackageId " 
                + "AND t.employeeId = :employeeId", TimesheetRow.class);
        
        query.setParameter("workPackageId", workPackageId);
        query.setParameter("employeeId", employeeId);
        List<TimesheetRow> rows = query.getResultList();
        TimesheetRow[] rowArray = new TimesheetRow[rows.size()];
        for (int i = 0; i < rowArray.length; i++) {
            rowArray[i] = rows.get(i);
        }
        return rowArray;
    }


    /**
     * Getter for entity manager.
     * @return entity manager
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }
}
