package ca.bcit.infosys.snowsoftware.access.project;

import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import javax.management.Query;

/**
 * Handles CRUD operations for the Budget class.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Dependent
@Stateless
public class PersonDaysEntityManager implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents an instance of the EntityManager to use JPA methods.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * Find a budget from the database.
     *
     * @param budgetId primary key of the Budget record
     * @return the Budget with the key = budgetId, null if not found
     */
    public PersonDay find(int budgetId) {
        return entityManager.find(PersonDay.class, budgetId);
    }

    /**
     * Persist Budget record into the database. Budget ID must be unique.
     *
     * @param personDay the record to be persisted
     */
    public void persist(PersonDay personDay) {
        entityManager.persist(personDay);
        entityManager.flush();
    }

    /**
     * Merge Budget record fields into existing database record.
     *
     * @param personDay the record to be merged
     */
    public void merge(PersonDay personDay) {
        entityManager.merge(personDay);
    }

    /**
     * Remove Budget record from the database.
     *
     * @param personDayId primary key of the Budget record
     */
    public void remove(int personDayId) {
        PersonDay budget = find(personDayId);
        entityManager.remove(personDayId);
    }

    /**
     * Get all Budget records from the database.
     *
     * @return a list of all Budgets
     */
    public List<PersonDay> getAllBudgets() {
        String queryString = "SELECT b FROM PersonDay b";
        TypedQuery<PersonDay> query = entityManager.
            createQuery(queryString, PersonDay.class);
        return query.getResultList();
    }
    
    /**
     * Get all labour grade rates from the database.
     * 
     * @return a list of objects with the labour grade and associated rate.
     */
    public List<Object[]> getLabourGradeRates() {
        
        String query = "SELECT labourGrade, rate FROM LabourGradeRate";
        @SuppressWarnings("unchecked")
        List<Object[]> result = entityManager.createNativeQuery(query)
        .getResultList();
                
        return result;
    }
}
