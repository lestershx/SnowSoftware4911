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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class ProjectEntityManagerTest {

    private static final String PROJECT_ID = "MockProject";
    private ProjectEntityManager projectEntityManager;

    private EntityManager entityManager;

    private Project project;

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

    @Test
    void testFind() {
        when(entityManager.find(Project.class, PROJECT_ID)).thenReturn(project);
        Project result = projectEntityManager.find(PROJECT_ID);

        assertEquals(project, result);
    }

    @Test
    void testPersist() {
        projectEntityManager.persist(project);

        verify(entityManager).persist(project);
        verify(entityManager).flush();
    }

    @Test
    void testMerge() {
        projectEntityManager.merge(project);
        verify(entityManager).merge(project);
    }

    @Test
    void testRemove() {
        projectEntityManager.persist(project);
        projectEntityManager.remove(PROJECT_ID);

        assertNull(projectEntityManager.find(PROJECT_ID));
    }

    @Test
    void testGetProjectsByStatusAssigned() {
        TypedQuery<Project> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Project.class))).thenReturn(typedQuery);

        List<Project> resultList = new ArrayList<>();
        resultList.add(new Project());
        when(typedQuery.setParameter(anyString(), any())).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(resultList);

        List<Project> result = projectEntityManager.getProjectsByStatusAssigned("OPEN", 1);

        assertFalse(result.isEmpty());
    }

    @Test
    void testGetAllProjectsByStatus() {
        TypedQuery<Project> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Project.class))).thenReturn(typedQuery);

        List<Project> resultList = new ArrayList<>();
        resultList.add(new Project());
        when(typedQuery.setParameter(anyString(), any())).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(resultList);

        List<Project> result = projectEntityManager.getAllProjectsByStatus("OPEN");

        assertFalse(result.isEmpty());
    }

    @Test
    void testGetEmployeesByProject() {
        TypedQuery<Employee> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Employee.class))).thenReturn(typedQuery);

        List<Employee> resultList = new ArrayList<>();
        resultList.add(new Employee());
        when(typedQuery.setParameter(anyString(), any())).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(resultList);

        List<Employee> result = projectEntityManager.getEmployeesByProject(PROJECT_ID, new Employee());

        assertFalse(result.isEmpty());
    }

    @Test
    void testGetManagerByProject() {
        Employee manager = new Employee();
        manager.setEmployeeId(1);

        TypedQuery<Employee> typedQuery = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Employee.class))).thenReturn(typedQuery);

        when(typedQuery.getSingleResult()).thenReturn(manager);

        Employee result = projectEntityManager.getManagerByProject(PROJECT_ID);

        assertNotNull(result);
        assertEquals(1, result.getEmployeeId());
    }

    @Test
    void testAssignEmployee() {
        projectEntityManager.assignEmployee("pid", 1, true);

        verify(entityManager).merge(any());
    }

    @Test
    void testRemoveAllEmployeesFromProject() {
        Query query = mock(Query.class);
        when(entityManager.createQuery(anyString())).thenReturn(query);

        when(query.setParameter(anyString(), any())).thenReturn(query);

        projectEntityManager.removeAllEmployeesFromProject("pid");

        verify(query).setParameter("pid", "pid");
        verify(query).executeUpdate();
    }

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
}
