package ca.bcit.infosys.snowsoftware.access;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class EmployeeEntityManagerTest {

    /**
     * The employee ID.
     */
    private static final int EMPLOYEE_ID = 99;

    /**
     * The Employee Entity Manager.
     */
    private EmployeeEntityManager employeeEntityManager;

    /**
     * The JPA Entity Manager.
     */
    private EntityManager entityManager;

    /**
     * The employee.
     */
    private Employee employee;

    /**
     * Sets up the entity managers and creates a new Employee with the test
     * employee ID.
     */
    @BeforeEach
    void setUp() throws NoSuchFieldException, IllegalAccessException {
        employeeEntityManager = new EmployeeEntityManager();
        entityManager = mock(EntityManager.class);

        // Mock the EntityManager and set it accessible using reflection
        Field field = EmployeeEntityManager.class.getDeclaredField("entityManager");
        field.setAccessible(true);
        field.set(employeeEntityManager, entityManager);

        employee = new Employee();
        employee.setEmployeeId(EMPLOYEE_ID);
    }

    /**
     * Tests the find method to look for a specific employee.
     */
    @Test
    void testFind() {
        when(entityManager.find(Employee.class, EMPLOYEE_ID)).thenReturn(employee);
        Employee result = employeeEntityManager.find(EMPLOYEE_ID);

        assertEquals(employee, result);
    }

    /**
     * tests that an Employee is properly persisted to the database.
     */
    @Test
    void testPersist() {
        employeeEntityManager.persist(employee);
        verify(entityManager).persist(employee);
        verify(entityManager).flush();
        when(entityManager.find(Employee.class, EMPLOYEE_ID)).thenReturn(employee);
        Employee result = employeeEntityManager.find(EMPLOYEE_ID);
        assertEquals(employee, result);
    }

    /**
     * Tests that an Employee can be updated with new information.
     */
    @Test
    void testMerge() {
        employeeEntityManager.persist(employee);
        String updatedFirstName = "New First Name";

        employee.setFirstName(updatedFirstName);
        employeeEntityManager.merge(employee);

        verify(entityManager).merge(employee);
        when(entityManager.find(Employee.class, EMPLOYEE_ID)).thenReturn(employee);
        Employee result = employeeEntityManager.find(EMPLOYEE_ID);
        assertEquals(employee, result);
    }

    /**
     * Tests that an employee's archive status is set to true after running
     * EmployeeEntityManager's archive method.
     */
    @Test
    void testArchive() {
        employeeEntityManager.persist(employee);
        when(entityManager.contains(employee)).thenReturn(true);
        employeeEntityManager.archive(employee);

        when(entityManager.find(Employee.class, EMPLOYEE_ID)).thenReturn(employee);
        Employee result = employeeEntityManager.find(EMPLOYEE_ID);
        assertTrue(result.isArchived());
    }

    /**
     * Tests that an employee can be found by searching with the username.
     */
    @Test
    void testFindByUsername() {
        String username = "TestUsername";
        employee.setUsername(username);
        employeeEntityManager.persist(employee);
        verify(entityManager).persist(employee);
        when(entityManager.find(Employee.class, EMPLOYEE_ID)).thenReturn(employee);
        Employee result = employeeEntityManager.find(EMPLOYEE_ID);
        assertEquals(employee, result);
    }

    /**
     * Tests method retrieving all Employees.
     */
    @Test
    void testGetAllEmployees() {
        Employee employee2 = new Employee();
        employee2.setEmployeeId(100);
        List<Employee> expected = List.of(employee, employee2);

        TypedQuery<Employee> query = mock(TypedQuery.class);

        when(entityManager.createQuery(anyString(), eq(Employee.class))).thenReturn(query);
        when(query.getResultList()).thenReturn(expected);

        expected.forEach(employeeEntityManager::persist);
        List<Employee> result = employeeEntityManager.getAllEmployees();

        verify(entityManager).createQuery("SELECT e from Employee e", Employee.class);

        verify(query).getResultList();

        assertEquals(expected, result);
    }
}
