package ca.bcit.infosys.snowsoftware.access.employee;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.io.Serial;
import java.io.Serializable;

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
        entityManager.remove(employee);
    }

    public Employee findByUsername(String username) {
        // SELECT * FROM EMPLOYEE WHERE EMPLOYEE.USERNAME == username
        return Employeee
    }
}
