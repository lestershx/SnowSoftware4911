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
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;
import java.util.ArrayList;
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

    @Mock
    private EntityManager entityManager;

    @InjectMocks
    private ProjectEntityManager projectEntityManager;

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
        when(entityManager.find(Project.class, PROJECT_ID)).thenReturn(project);
        Project result = projectEntityManager.find(PROJECT_ID);
        assertEquals(project, result);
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
        // Mock data
        int employeeId = 1;
        List<ProjectEmployee> projectEmployees = getProjectEmployees(employeeId);

        TypedQuery<ProjectEmployee> query = mock(TypedQuery.class);
        when(query.setParameter("employeeId", employeeId)).thenReturn(query);
        when(query.getResultList()).thenReturn(projectEmployees);
        when(entityManager.createQuery(
            "SELECT p FROM ProjectEmployee p WHERE p.employee.employeeId = :employeeId",
            ProjectEmployee.class)).thenReturn(query);

        // Call the method under test
        List<Project> projects = projectEntityManager.getProjectsByEmployeeId(employeeId);

        // Assertions
        assertEquals(2, projects.size());
        assertEquals("101", projects.get(0).getProjectId());
        assertEquals("102", projects.get(1).getProjectId());
    }

    private static List<ProjectEmployee> getProjectEmployees(int employeeId) {
        Employee employee = new Employee();
        employee.setEmployeeId(employeeId);

        Project project1 = new Project();
        project1.setProjectId("101");
        Project project2 = new Project();
        project2.setProjectId("102");

        ProjectEmployee projectEmployee1 = new ProjectEmployee();
        projectEmployee1.setProject(project1);
        projectEmployee1.setEmployee(employee);

        ProjectEmployee projectEmployee2 = new ProjectEmployee();
        projectEmployee2.setProject(project2);
        projectEmployee2.setEmployee(employee);

        List<ProjectEmployee> projectEmployees = new ArrayList<>();
        projectEmployees.add(projectEmployee1);
        projectEmployees.add(projectEmployee2);
        return projectEmployees;
    }

    // this is returning all projects in the list instead of filtered ones
    @Test
    void testGetAllProjectsByStatus() {
        // Initialize mocks
        MockitoAnnotations.initMocks(this);

        // Mocked projects
        List<Project> projects = new ArrayList<>();
        projects.add(new Project("001", "Project 1", Project.ProjectStatus.OPEN));
        projects.add(new Project("002", "Project 2", Project.ProjectStatus.CLOSED));
        projects.add(new Project("010", "Project 3", Project.ProjectStatus.OPEN));

        // Mocked query
        TypedQuery<Project> query = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Project.class))).thenReturn(query);
        when(query.setParameter("excludedId", "010")).thenReturn(query);
        when(query.setParameter("projectStatus", Project.ProjectStatus.OPEN)).thenReturn(query);
        when(query.getResultList()).thenReturn(projects);


        // Test for status "OPEN"
        List<Project> openProjects = projectEntityManager.getAllProjectsByStatus("OPEN");
        verify(entityManager).createQuery(
            "SELECT p FROM Project p WHERE p.projectId <> :excludedId AND p.projectStatus = :projectStatus",
            Project.class);
        verify(query).setParameter("excludedId", "010");
        verify(query).setParameter("projectStatus", Project.ProjectStatus.OPEN);

        verify(query).getResultList();

        assertEquals(1, openProjects.size());
    }
}
