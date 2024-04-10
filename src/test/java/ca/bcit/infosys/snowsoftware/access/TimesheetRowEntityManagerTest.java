package ca.bcit.infosys.snowsoftware.access;

import static net.bytebuddy.matcher.ElementMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Mocks the TimesheetRow Entity Manager class to test methods
 * for CRUD to tables related to the TimesheetRow Entity class.
 */
public class TimesheetRowEntityManagerTest {

    /**
     * The TimesheetRowId.
     */
    private static final int TIMESHEET_ROW_ID = 999;

    /**
     * TimesheetRow EntityManager.
     */
    private TimesheetRowEntityManager timesheetRowEntityManager;

    /**
     * JPA EntityManager.
     */
    private EntityManager entityManager;

    /**
     * TimesheetRow to test.
     */
    private TimesheetRow timesheetRow;

    /**
     * Initializes testing environment before each test case.
     *
     * @throws NoSuchFieldException thrown when there is no such field
     * @throws IllegalAccessException thrown when illegal access happens
     */
    @BeforeEach
    public void setup() throws NoSuchFieldException, IllegalAccessException {
        timesheetRowEntityManager = new TimesheetRowEntityManager();
        entityManager = mock(EntityManager.class);

        Field field = TimesheetRowEntityManager.class.getDeclaredField("entityManager");
        field.setAccessible(true);
        field.set(timesheetRowEntityManager, entityManager);

        timesheetRow = new TimesheetRow();
        timesheetRow.setTimesheetId(TIMESHEET_ROW_ID);

    }

    /**
     * Tests the find method to look up a specific TimesheetRow.
     */
    @Test
    public void testFind() {
        when(entityManager.find(TimesheetRow.class, TIMESHEET_ROW_ID)).thenReturn(timesheetRow);
        TimesheetRow result = timesheetRowEntityManager.find(TIMESHEET_ROW_ID);

        assertEquals(timesheetRow, result);
    }

    /**
     * Tests that a TimesheetRow is properly persisted to the database.
     */
    @Test
    public void testPersist() {
        timesheetRowEntityManager.persist(timesheetRow);

        verify(entityManager).persist(timesheetRow);
        verify(entityManager).flush();
        assertEquals(TIMESHEET_ROW_ID, timesheetRow.getTimesheetId());
    }

    /**
     * Tests that a TimesheetRow can be updated with
     * new information.
     *
     */
    @Test
    void testMerge() {
        timesheetRowEntityManager.persist(timesheetRow);
        float updatedMonHours = 40.0f;

        timesheetRow.setMonHours(updatedMonHours);
        timesheetRowEntityManager.merge(timesheetRow);

        verify(entityManager).merge(timesheetRow);
        verify(entityManager).flush();

        when(entityManager.find(TimesheetRow.class, TIMESHEET_ROW_ID)).thenReturn(timesheetRow);
        TimesheetRow result = timesheetRowEntityManager.find(TIMESHEET_ROW_ID);

        assertEquals(updatedMonHours, result.getMonHours());
    }

    /**
     * Tests that a TimesheetRow cannot be found after being
     * deleted from the database.
     */
    @Test
    void testRemove() {
        timesheetRowEntityManager.persist(timesheetRow);
        verify(entityManager).persist(timesheetRow);


        timesheetRowEntityManager.getEntityManager().remove(timesheetRow);

        // Verify that remove() is called with TIMESHEET_ID
        verify(entityManager).remove(eq(timesheetRow)); // Assuming timesheet is compared by reference
        verify(entityManager).flush();

        // Set up the behavior of find() to return timesheet
        when(entityManager.find(eq(TimesheetRow.class), eq(timesheetRow))).thenReturn(timesheetRow);
        TimesheetRow result = timesheetRowEntityManager.find(TIMESHEET_ROW_ID);

        // Verify that the removed timesheet can't be found
        assertNull(result);
    }

    /**
     * Tests findByAll method that retrieves all TimesheetRows belonging to a
     * Timesheet.
     */
    @Test
    void testFindById() {
        int timesheetId = 123;

        // Mock a list of TimesheetRows
        List<TimesheetRow> timesheetRows = new ArrayList<>();
        TimesheetRow row1 = new TimesheetRow();
        row1.setTimesheetId(timesheetId);

        TimesheetRow row2 = new TimesheetRow();
        row2.setTimesheetId(timesheetId);

        timesheetRows.add(row1);
        timesheetRows.add(row2);


        // Initialize the query mock
        TypedQuery<TimesheetRow> query = mock(TypedQuery.class);

        // Stub the behavior of entityManager.createQuery()
        when(entityManager.createQuery(anyString(), eq(TimesheetRow.class))).thenReturn(query);

        // Stub the behavior of query.setParameter()
        when(query.setParameter("tid", timesheetId)).thenReturn(query);

        // Stub the behavior of query.getResultList()
        when(query.getResultList()).thenReturn(timesheetRows);

        // Call the findById() method of TimesheetRowRepository
        TimesheetRow[] result = timesheetRowEntityManager.findById(timesheetId);

        // Verify that entityManager.createQuery() is called with the expected query string
        verify(entityManager).createQuery("select tr from TimesheetRow tr WHERE tr.timesheet.timesheetId = :tid", TimesheetRow.class);

        // Verify that query.setParameter() is called with the timesheetId parameter
        verify(query).setParameter("tid", timesheetId);

        // Verify that query.getResultList() is called
        verify(query).getResultList();

        // Verify the result array contains the expected number of elements
        assertEquals(2, result.length);
    }
}
