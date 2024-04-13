package ca.bcit.infosys.snowsoftware.access.employee;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;
import jakarta.persistence.PersistenceException;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Handles CRUD operations for the Employee class.
 *
 * @author Brandon Chan, Betty Nguyen
 * @version 1.0
 */
@Dependent
@Stateless
public class EmployeeEntityManager implements Serializable {

    /**
     * Logger for debugging jpa.
     */
    protected static final Logger LOGGER = LogManager.getLogger();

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
     * Archive the Employee record from the database.
     *
     * @param employee the record to be archived.
     */
    public void archive(Employee employee) {
        // Check if the entity is managed
        if (entityManager.contains(employee)) {
            employee.setIsArchived(true);
        } else {
            Employee mergedEmployee = entityManager.merge(employee);
            mergedEmployee.setIsArchived(true);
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
                "SELECT e FROM Employee e "
                        + "WHERE e.isArchived = false", Employee.class);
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
                    "SELECT e FROM Employee e "
                        + "WHERE e.isArchived = true", Employee.class);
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

    /**
     * Get all Employee records from the database who have created a project.
     *
     * @return a list of all "project manager" Employee Records.
     */
    public List<Employee> getAllProjectManagers() {
        try {
            String queryString = "SELECT DISTINCT e FROM Employee e "
                    + "JOIN ProjectEmployee pe "
                    + "ON e.employeeId = pe.compositeId.employeeId "
                    + "WHERE pe.associatedType = 'CREATED'";
            TypedQuery<Employee> query = entityManager.
                    createQuery(queryString, Employee.class);
            return query.getResultList();
        } catch (PersistenceException e) {
            LOGGER.info(e.getMessage());
            throw new PersistenceException(
                    "An error occurred while fetching project managers", e);
        }
    }

    /**
     * Check if an employee is a project manager. A project manager
     * is an employee who has createed a project.
     * 
     * @param employeeId ethe id of the employee
     * @return true if the employee is a project manager, false otherwise
     */
    public boolean checkIfProjectManager(int employeeId) {
        try {
            String queryString = "SELECT DISTINCT e FROM Employee e "
                + "JOIN ProjectEmployee pe "
                + "ON e.employeeId = pe.compositeId.employeeId "
                + "WHERE pe.compositeId.employeeId = :employeeId "
                + "AND pe.associatedType = 'CREATED'";
            TypedQuery<Employee> query = entityManager.createQuery(
                queryString, Employee.class);
            query.setParameter("employeeId", employeeId);
            return query.getResultList().size() > 0;
        } catch (PersistenceException e) {
            LOGGER.info(e.getMessage());
            return false;
        }
    }

    /**
     * Check if employee is a supervisor for other employees.
     * 
     * @param employeeId the id of the employee
     * @return true if the employee is a supervisor, false otherwise
     */
    public boolean checkIfSupervisor(int employeeId) {
        try {
            String queryString = "SELECT e.subordinates FROM Employee e "
                + "WHERE e.employeeId = :employeeId";
            TypedQuery<Employee> query = entityManager.createQuery(
                queryString, Employee.class);
            query.setParameter("employeeId", employeeId);
            int result = query.getResultList().size();
            LOGGER.info("Supervising " + result + " subordinates");
            return result > 0;
        } catch (PersistenceException e) {
            LOGGER.info(e.getMessage());
            return false;
        }
    }

    /**
     * Check if employee is a timesheet approver for other employees.
     * 
     * @param employeeId the id of the employee
     * @return true if the employee is a timesheet approver, false otherwise
     */
    public boolean checkIfTimesheetApprover(int employeeId) {
        try {
            String queryString = "SELECT tse.approver "
                + "FROM TimesheetApproverEmployee tse "
                + "JOIN Employee e ON"
                + "tse.compositeId.timesheetApproverEmployeeId = e.employeeId "
                + "AND tse.compositeId.timesheetApproverEmployeeId = "
                + ":employeeId";            
                
            TypedQuery<Employee> query = entityManager.createQuery(
                queryString, Employee.class);
            query.setParameter("employeeId", employeeId);
            int result = query.getResultList().size();
            LOGGER.info("Timesheet approver for " + result + " employee(s)");
            return result > 0;
        } catch (PersistenceException e) {
            LOGGER.info(e.getMessage());
            return false;
        }
    }

    /**
     * Check if employee is a responsible engineer for a work package.
     * 
     * @param employeeId the id of the employee
     * @return true if the employee is a responsible engineer, false otherwise
     */
    public boolean checkIfResponsibleEngineer(int employeeId) {
        try {
            String queryString = "SELECT we.employee "
                + "FROM WorkPackageEmployee we "
                + "JOIN Employee e ON we.compositeId.employeeId = "
                + "e.employeeId "
                + "WHERE we.associatedType = 'MANAGED' "
                + "AND we.compositeId.employeeId = :employeeId";
            TypedQuery<Employee> query = entityManager.createQuery(
                queryString, Employee.class);
            query.setParameter("employeeId", employeeId);
            Employee result = query.getSingleResult();
            LOGGER.info("Is responsible engineer? " + (result != null));
            return result != null;
        } catch (PersistenceException e) {
            LOGGER.info(e.getMessage());
            return false;
        }
    }

    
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
     * Gets the timesheet approvers assigned to the specified employee.
     *
     * @param empId the employee id
     * @return the list of timesheet approvers for the given employee
     */
    public List<Employee> getApproversAssignedToEmployee(int empId) {
        String queryString = "SELECT e FROM Employee e "
                + "JOIN TimesheetApproverEmployee tae "
                + "ON e.employeeId = "
                + "tae.compositeId.timesheetApproverEmployeeId "
                + "WHERE tae.compositeId.employeeId = :empId";
        TypedQuery<Employee> query = entityManager.createQuery(
                queryString, Employee.class
        );
        query.setParameter("empId", empId);
        return query.getResultList();
    }

    /**
     * Gets the employees assigned to the specified timesheet approver.
     *
     * @param timesheetApproverId the timesheetApproverId
     * @return the list of employees that are
     *         assigned to the timesheet approver
     */
    public List<Employee> getEmployeesAssignedToApprover(
        int timesheetApproverId) {
        String queryString = "SELECT e FROM Employee e "
            + "JOIN TimesheetApproverEmployee tae "
            + "ON e.employeeId = tae.compositeId.employeeId "
            + "WHERE tae.compositeId.timesheetApproverEmployeeId "
            + " = :timesheetApproverId";

        TypedQuery<Employee> query = entityManager.
            createQuery(queryString, Employee.class);
        query.setParameter("timesheetApproverId", timesheetApproverId);

        return query.getResultList();
    }
}
