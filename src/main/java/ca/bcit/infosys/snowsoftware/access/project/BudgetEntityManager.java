package ca.bcit.infosys.snowsoftware.access.project;

import ca.bcit.infosys.snowsoftware.model.project.Budget;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * Handles CRUD operations for the Budget class.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Dependent
@Stateless
public class BudgetEntityManager implements Serializable {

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
    public Budget find(int budgetId) {
        return entityManager.find(Budget.class, budgetId);
    }

    /**
     * Persist Budget record into the database. Budget ID must be unique.
     *
     * @param budget the record to be persisted
     */
    public void persist(Budget budget) {
        entityManager.persist(budget);
        entityManager.flush();
    }

    /**
     * Merge Budget record fields into existing database record.
     *
     * @param budget the record to be merged
     */
    public void merge(Budget budget) {
        entityManager.merge(budget);
    }

    /**
     * Remove Budget record from the database.
     *
     * @param budgetId primary key of the Budget record
     */
    public void remove(int budgetId) {
        Budget budget = find(budgetId);
        entityManager.remove(budget);
    }

    /**
     * Get all Budget records from the database.
     *
     * @return a list of all Budgets
     */
    public List<Budget> getAllBudgets() {
        String queryString = "SELECT b FROM Budget b";
        TypedQuery<Budget> query = entityManager.
            createQuery(queryString, Budget.class);
        return query.getResultList();
    }
}
