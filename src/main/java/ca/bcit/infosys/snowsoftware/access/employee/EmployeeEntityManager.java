package ca.bcit.infosys.snowsoftware.access.employee;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * Handles CRUD operations for the Employee class.
 *
 * @author Brandon Chan
 * @version 1.0
 */
@Dependent
@Stateless
public class EmployeeEntityManager implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents an instance of the EntityManager to use JPA methods.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * Find an Employee from the database.
     *
     * @param employeeId primary key of the Employee record.
     * @return the Employee with key = employeeId, null if not found.
     */
    public Employee find(int employeeId) {
        return entityManager.find(Employee.class, employeeId);
    }

    /**
     * Persist Employee record into the database. Employee ID must be unique.
     *
     * @param employee the record to be persisted.
     */
    public void persist(Employee employee) {
        entityManager.persist(employee);
        entityManager.flush();
    }

    /**
     * Merge Employee record fields into existing database record.
     *
     * @param employee the record to be merged.
     */
    public void merge(Employee employee) {
        entityManager.merge(employee);
    }

    /**
     * Remove Employee record from the database.
     *
     * @param employee the record to be removed.
     */
    public void remove(Employee employee) {
        // Check if the entity is managed
        if (entityManager.contains(employee)) {
            entityManager.remove(employee);
        } else {
            Employee mergedEmployee = entityManager.merge(employee);
            entityManager.remove(mergedEmployee);
        }
    }

    /**
     * Retrieve a single Employee record based on their username.
     * @param username the Employee's username
     * @return Employee
     */
    public Employee findByUsername(String username) {
        try {
            TypedQuery<Employee> query = entityManager.createQuery(
                "SELECT e from Employee e WHERE e.username LIKE :username "
                    + "ESCAPE '!'", Employee.class);
            query.setParameter("username", username);
            return query.getSingleResult();
        } catch (NoResultException e) {
            // returns null if nothing is found
            return null;
        }
    }

    /**
     * Get all Employee records from the database.
     *
     * @return a list of all Employee Records.
     */
    public List<Employee> getAllEmployees() {
        try {
            TypedQuery<Employee> query = entityManager.createQuery(
                "SELECT e from Employee e", Employee.class);
            return query.getResultList();
        } catch (NoResultException e) {
            // returns null if nothing is found
            return null;
        }
    }
    
    /**
     * Get all non-HR Employee records from the database.
     *
     * @return a list of all non-HR Employee Records.
     */
    public List<Employee> getNonHREmployees() {
        try {
            TypedQuery<Employee> query = entityManager.createQuery(
                "SELECT e from Employee e"
                    + " WHERE e.isHumanResource = false", Employee.class);
            return query.getResultList();
        } catch (NoResultException e) {
            // returns null if nothing is found
            return null;
        }
    }

    // getHREmployee()

    // getAllProjectManagers()
}
