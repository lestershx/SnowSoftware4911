package ca.bcit.infosys.snowsoftware.access.timesheet;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import java.io.Serial;
import java.io.Serializable;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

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
     * Persist TimesheetRow record into the database. TimesheetRow Id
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
        entityManager.remove(row);
        entityManager.flush();

//        entityManager.remove(entityManager.
//            contains(timesheetRow) ? timesheetRow : entityManager.
//            merge(timesheetRow));


//        entityManager.remove(entityManager.contains(timesheetRow)
//            ? timesheetRow : entityManager.merge(timesheetRow));

//        TimesheetRow row = entityManager.find(TimesheetRow.class, timesheetRow.getTimesheetRowId());
//        System.out.println("hello" + row.getTimesheetRowId());
//        entityManager.flush();
//        entityManager.remove(row);

//        TimesheetRow merged = merge(timesheetRow);
//        entityManager.remove(merged);

        //entityManager.remove(timesheetRow);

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
        java.util.List<TimesheetRow> rows = query.getResultList();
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
