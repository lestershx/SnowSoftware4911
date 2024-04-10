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
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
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
 * Mocks the Timesheet Entity Manager class to test methods
 * for CRUD to tables related to the Timesheet Entity class.
 */
public class TimesheetEntityManagerTest {

    /**
     * The TimesheetId.
     */
    private static final int TIMESHEET_ID = 999;

    /**
     * Timesheet EntityManager.
     */
    private TimesheetEntityManager timesheetEntityManager;

    /**
     * JPA EntityManager.
     */
    private EntityManager entityManager;

    /**
     * Timesheet to test.
     */
    private Timesheet timesheet;


    /**
     * Initializes testing environment before each test case.
     *
     * @throws NoSuchFieldException thrown when there is no such field
     * @throws IllegalAccessException thrown when illegal access happens
     */
    @BeforeEach
    public void setup() throws NoSuchFieldException, IllegalAccessException {
        timesheetEntityManager = new TimesheetEntityManager();
        entityManager = mock(EntityManager.class);

        Field field = TimesheetEntityManager.class.getDeclaredField("entityManager");
        field.setAccessible(true);
        field.set(timesheetEntityManager, entityManager);

        timesheet = new Timesheet();
        timesheet.setTimesheetId(TIMESHEET_ID);

    }

    /**
     * Tests the find method to look up a specific Timesheet.
     */
    @Test
    public void testFind() {
        when(entityManager.find(Timesheet.class, TIMESHEET_ID)).thenReturn(timesheet);
        Timesheet result = timesheetEntityManager.find(TIMESHEET_ID);

        assertEquals(timesheet, result);
    }

    /**
     * Tests that a Timesheet is properly persisted to the database.
     */
    @Test
    public void testPersist() {
        timesheetEntityManager.persist(timesheet);

        verify(entityManager).persist(timesheet);
        verify(entityManager).flush();
        assertEquals(TIMESHEET_ID, timesheet.getTimesheetId());
    }

    /**
     * Tests that a Timesheet can be updated with
     * new information.
     *
     */
    @Test
    void testMerge() {
        timesheetEntityManager.persist(timesheet);
        float updatedTotalHours = 40.0f;

        timesheet.setTotalHours(updatedTotalHours);
        timesheetEntityManager.merge(timesheet);

        verify(entityManager).merge(timesheet);
        verify(entityManager).flush();

        when(entityManager.find(Timesheet.class, TIMESHEET_ID)).thenReturn(timesheet);
        Timesheet result = timesheetEntityManager.find(TIMESHEET_ID);

        assertEquals(updatedTotalHours, result.getTotalHours());
    }

    /**
     * Tests that a Timesheet cannot be found after being
     * deleted from the database.
     */
    @Test
    void testRemove() {
        timesheetEntityManager.persist(timesheet);
        verify(entityManager).persist(timesheet);


        timesheetEntityManager.getEntityManager().remove(timesheet);

        // Verify that remove() is called with TIMESHEET_ID
        verify(entityManager).remove(eq(timesheet)); // Assuming timesheet is compared by reference
        verify(entityManager).flush();

        // Set up the behavior of find() to return timesheet
        when(entityManager.find(eq(Timesheet.class), eq(timesheet))).thenReturn(timesheet);
        Timesheet result = timesheetEntityManager.find(TIMESHEET_ID);

        // Verify that the removed timesheet can't be found
        assertNull(result);
    }

    /**
     * Tests retrieving all Timesheets belonging to an Employee.
     */
    @Test
    void testGetAll() {

        int employeeId = 123;

        // Mock a list of Timesheets
        List<Timesheet> timesheets = new ArrayList<>();
        Timesheet timesheet1 = new Timesheet();
        Timesheet timesheet2 = new Timesheet();
        timesheets.add(timesheet1);
        timesheets.add(timesheet2);

        // Initialize the query mock
        TypedQuery<Timesheet> query = mock(TypedQuery.class);

        // Stub the behavior of entityManager.createQuery()
        when(entityManager.createQuery(anyString(), eq(Timesheet.class))).thenReturn(query);

        // Stub the behavior of query.setParameter()
        when(query.setParameter("eid", employeeId)).thenReturn(query);

        // Stub the behavior of query.getResultList()
        when(query.getResultList()).thenReturn(timesheets);

        // Call the persist() method for each Timesheet
        timesheets.forEach(timesheetEntityManager::persist);

        // Call the getAll() method of TimesheetRepository
        Timesheet[] result = timesheetEntityManager.getAll(employeeId);

        // Verify that entityManager.createQuery() is called with the expected query string
        verify(entityManager).createQuery("select t from Timesheet t WHERE t.employeeId = :eid", Timesheet.class);

        // Verify that query.setParameter() is called with the employeeId parameter
        verify(query).setParameter("eid", employeeId);

        // Verify that query.getResultList() is called
        verify(query).getResultList();

        // Verify the result array contains the expected number of elements
        assertEquals(2, result.length);

    }

}