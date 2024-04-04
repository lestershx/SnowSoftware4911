package ca.bcit.infosys.snowsoftware.access.employee;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.Query;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
     * Get all Employee records who are not archived
     * from the database.
     *
     * @return a list of all Employee Records.
     */
    public List<Employee> getAllActiveEmployees() {
        try {
            TypedQuery<Employee> query = entityManager.createQuery(
                "SELECT e FROM Employee e WHERE e.isArchived = false", Employee.class);
            return query.getResultList();
        } catch (NoResultException e) {
            // returns null if nothing is found
            return null;
        }
    }

    /**
     * Get all Employee records who are archived
     * from the database.
     *
     * @return a list of all Employee Records.
     */
    public List<Employee> getAllUnActiveEmployees() {
        try {
            TypedQuery<Employee> query = entityManager.createQuery(
                "SELECT e FROM Employee e WHERE e.isArchived = true", Employee.class);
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
    
    /**
     * Sets a supervisor to an employee.
     * Will also assign supervisor as timesheet approver.
     * 
     * @param employeeId the id of the employee
     * @param supervisorId the id of the supervisor
     */
    @Transactional
    public void assignSupervisor(int supervisorId, int employeeId) {
        try {
            Employee employee = find(employeeId);
            Employee prevSupervisor = null;

            if (employee.getSupervisor() != null) {
                prevSupervisor = employee.getSupervisor();
            }
            Employee newSupervisor = find(supervisorId);
            employee.setSupervisor(newSupervisor);
            merge(employee);
                        
            //sets the supervisor as the employee's timehseet approver
            assignTimesheetApprover(newSupervisor.getEmployeeId(), employeeId);
            
            if (prevSupervisor != null) {
                //remove the previous supervisor as the employee's ts approver
                unassignTimesheetApprover(prevSupervisor.
                    getEmployeeId(), employeeId);
            }
             
        } catch (NoResultException e) {
            return;
        } 
    }
    
    /**
     * Unassigns a supervisor to an employee.
     * Will also unassign the supervisor as timesheet approver.
     * 
     * @param employeeId the id of the employee
     */
    @Transactional
    public void unassignSupervisor(int employeeId) {
        try {
            Employee employee = find(employeeId);
            Employee prevSupervisor = null;
            if (employee.getSupervisor() != null) {
                prevSupervisor = employee.getSupervisor();
            }
            employee.setSupervisor(null);
            entityManager.merge(employee);  
            
            if (prevSupervisor != null) {
                //remove the previous supervisor as the employee's ts approver
                unassignTimesheetApprover(prevSupervisor.
                    getEmployeeId(), employeeId);
            }
            
        } catch (NoResultException e) {
            return;
        }        
    }
    
    /**
     * Assigns a timesheet approver to an employee.
     * 
     * @param tsApproverId the id of the timesheet approver.
     * @param employeeId the id of the subject employee.
     */
    @Transactional
    public void assignTimesheetApprover(int tsApproverId, int employeeId) {
        try {
            String query = "INSERT IGNORE INTO TimesheetApproverEmployee "
                + "VALUES (?, ?)";
                
            entityManager.createNativeQuery(query).
                setParameter(1, tsApproverId).
                setParameter(2, employeeId).
                executeUpdate();
        } catch (NoResultException e) {
            return;
        }
    }
    
    /**
     * Unassigns a timesheet approver to an employee.
     * Will not allow the unassignment of the supervisor as ts approver.
     * 
     * @param tsApproverId the id of the timesheet approver.
     * @param employeeId the id of the subject employee.
     */
    @Transactional
    public void unassignTimesheetApprover(int tsApproverId, int employeeId) {
        try {
            //checks the employee supervisor is not the tsApp to be removed,
            //will not allow you to unassign the supervisor as the ts approver
            Employee employee = find(employeeId);
            if (employee.getSupervisor() != null && employee.getSupervisor().
                    getEmployeeId() == tsApproverId) {
                System.out.println("Cant unassign supervisor as ts approver");
                return;
            }
            
            String query = "DELETE FROM TimesheetApproverEmployee WHERE "
                + "timesheetApproverEmployeeId = ?1 AND employeeId = ?2";
                
            entityManager.createNativeQuery(query).
                setParameter(1, tsApproverId).
                setParameter(2, employeeId).
                executeUpdate();
            
        } catch (NoResultException e) {
            return;
        }
    }
    
    /**
     * Unassigns all timesheet approvers for an employee.
     * The employee's supervisor will remain as timesheet approver.
     * 
     * @param employeeId the id of the subject employee.
     */
    @Transactional
    public void unassignAllTimesheetApprovers(int employeeId) {
        try {
            //remove all timesheet approvers for this employee
            String query = "DELETE FROM TimesheetApproverEmployee WHERE "
                + "employeeId = ?1";
                
            entityManager.createNativeQuery(query).
                setParameter(1, employeeId).
                executeUpdate();
            
            //adds back the supervisor as the timesheet approver
            Employee supervisor = find(employeeId).getSupervisor();
            if (supervisor != null) {
                assignTimesheetApprover(supervisor.getEmployeeId(), employeeId);
            }
        } catch (NoResultException e) {
            return;
        }
    }

    /**
     * Gets all the employees assigned to the timesheet approver
     * with the specified employee id.
     *
     * @param approverId the employee id of the approver
     * @return the list of employees assigned to the approver
     */
    @Transactional
    public Set<Integer> getEmployeesAssignedToApprover(int approverId) {
        Query query = entityManager.createNativeQuery(
            "SELECT e.employeeId "
                + "FROM Employee e "
                + "JOIN TimesheetApproverEmployee tae ON "
                + "e.employeeId = tae.employeeId "
                + "WHERE tae.timesheetApproverEmployeeId = ?1"
        );
        query.setParameter(1, approverId);
        return new HashSet<>(query.getResultList());
    }
}
