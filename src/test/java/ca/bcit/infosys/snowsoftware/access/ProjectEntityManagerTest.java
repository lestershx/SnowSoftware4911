package ca.bcit.infosys.snowsoftware.access;

import ca.bcit.infosys.snowsoftware.access.project.ProjectEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.model.project.ProjectEmployee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Mocks the Project Entity Manager class to test methods
 * for CRUD to tables related to the Project Entity class.
 */
public class ProjectEntityManagerTest {

    /**
     * The project ID.
     */
    private static final String PROJECT_ID = "MockProject";

    /**
     * The Project Entity Manager.
     */
    private ProjectEntityManager projectEntityManager;

    /**
     * The JPA Entity Manager.
     */
    private EntityManager entityManager;

    /**
     * The project.
     */
    private Project project;

    /**
     * Sets up the entity managers and creates a new project with
     * the test project ID.
     *
     * @throws NoSuchFieldException thrown when there is no such field
     * @throws IllegalAccessException thrown when illegal access happens
     */
    @BeforeEach
    void setUp() throws NoSuchFieldException, IllegalAccessException {
        projectEntityManager = new ProjectEntityManager();
        entityManager = mock(EntityManager.class);

        // Mock the EntityManager and set it accessible using reflection
        Field field = ProjectEntityManager.class.getDeclaredField("entityManager");
        field.setAccessible(true);
        field.set(projectEntityManager, entityManager);

        project = new Project();
        project.setProjectId(PROJECT_ID);
    }

    /**
     * Tests the find method to look up a specific project.
     */
    @Test
    void testFind() {
        when(entityManager.find(Project.class, PROJECT_ID)).thenReturn(project);
        Project result = projectEntityManager.find(PROJECT_ID);

        assertEquals(project, result);
    }

    /**
     * Tests that a project is properly persisted to the database.
     */
    @Test
    void testPersist() {
        projectEntityManager.persist(project);

        verify(entityManager).persist(project);
        verify(entityManager).flush();
        assertEquals(PROJECT_ID, project.getProjectId());
    }

    /**
     * Tests that a project can be updated with
     * new information.
     */
    @Test
    void testMerge() {
        projectEntityManager.persist(project);
        String updatedProjectName = "Updated Project Name";

        project.setProjectName(updatedProjectName);
        projectEntityManager.merge(project);

        verify(entityManager).merge(project);
        assertEquals(updatedProjectName, project.getProjectName());
    }

    /**
     * Tests that a project cannot be found after being
     * deleted from the database.
     */
    @Test
    void testRemove() {
        projectEntityManager.persist(project);
        projectEntityManager.remove(PROJECT_ID);

        assertNull(projectEntityManager.find(PROJECT_ID));
    }

    /**
     * Tests that projects assigned to the project manager
     * can be looked up by status.
     * <p>
     * Gets all Project records from the database
     * that are assigned to the specified Project Manager.
     */
    @Test
    void testGetProjectsByStatusAssigned() {
        TypedQuery<Project> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(),
                eq(Project.class))).thenReturn(typedQuery);

        List<Project> resultList = new ArrayList<>();
        resultList.add(new Project());
        when(typedQuery.setParameter(anyString(),
                any())).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(resultList);

        List<Project> result = projectEntityManager.
                getProjectsByStatusAssigned("OPEN", 1);

        assertFalse(result.isEmpty());
    }

    /**
     * Tests the retrieval of all the employees assigned to the given project.
     * <p>
     * Retrieve all employees associated to a project given the currentEmployee.
     */
    @Test
    void testGetEmployeesByProject() {
        TypedQuery<Employee> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Employee.class))).
                thenReturn(typedQuery);

        List<Employee> resultList = new ArrayList<>();
        resultList.add(new Employee());
        when(typedQuery.setParameter(anyString(), any())).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(resultList);

        List<Employee> result = projectEntityManager.
                getEmployeesByProject(PROJECT_ID, new Employee());

        assertFalse(result.isEmpty());
    }

    /**
     * Tests that the project manager ID can be looked up given a project.
     * <p>
     * Returns the ProjectManager of the given ProjectId.
     */
    @Test
    void testGetManagerByProject() {
        Employee manager = new Employee();
        manager.setEmployeeId(1);

        TypedQuery<Employee> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Employee.class))).
                thenReturn(typedQuery);

        when(typedQuery.getSingleResult()).thenReturn(manager);

        Employee result = projectEntityManager.getManagerByProject(PROJECT_ID);

        assertNotNull(result);
        assertEquals(1, result.getEmployeeId());
    }

    /**
     * Tests that an Employee can be assigned to a project.
     */
    @Test
    void testAssignEmployee() {
        projectEntityManager.assignEmployee("pid", 1, true);

        verify(entityManager).merge(any());
    }

    /**
     * Tests that all employees assigned to a project can be removed
     * that is managed by the given project manager.
     * <p>
     * Remove all "ASSIGNED" Employees from the given Project
     * under the current project manager.
     */
    @Test
    void testRemoveAllEmployeesFromProject() {
        Query query = mock(Query.class);
        when(entityManager.createQuery(anyString())).thenReturn(query);

        when(query.setParameter(anyString(), any())).thenReturn(query);

        Employee pm = new Employee();

        projectEntityManager.removeAllEmployeesFromProject("pid", pm);

        verify(entityManager).createQuery(anyString());
        verify(query).setParameter("pid", "pid");
        verify(query).setParameter("supervisor", pm);
        verify(query).executeUpdate();
    }

    /**
     * Tests the retrieval of all Projects that an employee is managing
     * or is assigned to.
     */
    @Test
    void testGetProjectsByEmployeeId() {
        List<ProjectEmployee> resultList = new ArrayList<>();
        ProjectEmployee projectEmployee = new ProjectEmployee();
        projectEmployee.setProject(new Project());
        resultList.add(projectEmployee);

        TypedQuery<ProjectEmployee> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(ProjectEmployee.class))).thenReturn(typedQuery);
        when(typedQuery.setParameter(anyString(), any())).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(resultList);

        List<Project> result = projectEntityManager.getProjectsByEmployeeId(1);

        assertFalse(result.isEmpty());
    }

    @Test
    public void testGetAllProjectsByStatus() {
        // Mock data
        Project project1 = new Project("001", "Project 1", Project.ProjectStatus.OPEN);
        Project project2 = new Project("002", "Project 2", Project.ProjectStatus.CLOSED);
        Project project3 = new Project("003", "Project 3", Project.ProjectStatus.ARCHIVED);
        Project project4 = new Project("010", "Project 4", Project.ProjectStatus.OPEN);
        List<Project> projects = Arrays.asList(project1, project2, project3, project4);

        when().thenReturn(projects);

        // Test with status "OPEN"
        List<Project> openProjects = projectEntityManager.getAllProjectsByStatus("OPEN");
        assertEquals(1, openProjects.size());
        assertEquals("001", openProjects.get(0).getProjectId());

        // Test with status "CLOSED"
        List<Project> closedProjects = projectEntityManager.getAllProjectsByStatus("CLOSED");
        assertEquals(1, closedProjects.size());
        assertEquals("002", closedProjects.get(0).getProjectId());

        // Test with status "ARCHIVED"
        List<Project> archivedProjects = projectEntityManager.getAllProjectsByStatus("ARCHIVED");
        assertEquals(2, archivedProjects.size());
        assertEquals("001", archivedProjects.get(0).getProjectId());
        assertEquals("002", archivedProjects.get(1).getProjectId());
    }
}
