package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.project.BudgetEntityManager;
import ca.bcit.infosys.snowsoftware.model.budget.BudgetRow;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The BudgetTable class represents the data related to the budget table.
 * It provides methods to manage the budget table data, such as adding,
 * editing, and deleting budget table data.
 *
 * @author Greg Song
 * @version 1.0
 */
@Named("budgetData")
@SessionScoped
public class BudgetData implements Serializable {

    /**
     * The serial version UID.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The budget record for the project.
     */
    private PersonDay currentPersonDay;

    /**
     * The budget entity manager to access the budget records.
     */
    @Inject
    private BudgetEntityManager budgetEntityManager;

    /**
     * The rows variable represents a list of budget table rows.
     */
    private List<BudgetRow> rows;

    private List<Float> personDays;
    private List<String> labourGrades;
    private List<Float> labourRates;

    /**
     * Represents a total amount of person days for all labour grades.
     */
    private float totalPersonDays;

    /**
     * Represents a total cost for all labour grades. Calculated as the sum
     * of costs for all labour grades.
     */
    private float totalCosts;

    /**
     * The BudgetTable constructor initializes the budget table data.
     */
    public BudgetData() {

    }

    /**
     * The BudgetTable constructor initializes the budget table data.
     * Creates a list of budget table rows with default values.
     */
    @PostConstruct
    public void init() {
        rows = new ArrayList<>();
        labourGrades = Arrays.asList("JS", "DS", "P1", "P2", "P3", "P4", "P5",
                "P6");
        for (String labourGrade : labourGrades) {
            rows.add(new BudgetRow(labourGrade, 1.0f,
                    0.0f));
        }
        calculateTotals();
    }

    public void save() {
        for (int i = 0; i < labourGrades.size(); i++) {
            currentPersonDay.setJSPersonDays(rows.get(i).getPersonDays());
            currentPersonDay.setDSPersonDays(rows.get(i).getPersonDays());
            currentPersonDay.setP1PersonDays(rows.get(i).getPersonDays());
            currentPersonDay.setP2PersonDays(rows.get(i).getPersonDays());
            currentPersonDay.setP3PersonDays(rows.get(i).getPersonDays());
            currentPersonDay.setP4PersonDays(rows.get(i).getPersonDays());
            currentPersonDay.setP5PersonDays(rows.get(i).getPersonDays());
            currentPersonDay.setP6PersonDays(rows.get(i).getPersonDays());
        }
    }

    public PersonDay getCurrentPersonDay() {
        return this.currentPersonDay;
    }

    public void setCurrentPersonDay(PersonDay pd) {
        currentPersonDay = pd;
    }

    /**
     * The load method loads the budget record from the database.
     *
     * @param personDayId the primary key of the budget record
     */
    public void load(int personDayId) {
//        personDay = budgetEntityManager.find(personDayId);
//        if (personDay == null) {
//            personDay = new PersonDay();
//        }
    }

    /**
     * Gets the rows of the budget table.
     *
     * @return a list of budget table rows
     */
    public List<BudgetRow> getRows() {
        return rows;
    }

    /**
     * Sets the rows of the budget table.
     *
     * @param rows a list of budget table rows.
     */
    public void setRows(List<BudgetRow> rows) {
        this.rows = rows;
    }

    /**
     * Returns a total amount of person days for all rows.
     *
     * @return a total amount of person days for all rows.
     */
    public float getTotalPersonDays() {
        return totalPersonDays;
    }

    /**
     * Sets a total amount of person days for all rows.
     *
     * @param totalPersonDays a total amount of person days for all rows.
     */
    public void setTotalPersonDays(float totalPersonDays) {
        this.totalPersonDays = totalPersonDays;
    }

    /**
     * Returns a total cost for all rows.
     *
     * @return a total cost for all rows.
     */
    public float getTotalCosts() {
        return totalCosts;
    }

    /**
     * Sets a total cost for all rows.
     *
     * @param totalCosts a total cost for all rows.
     */
    public void setTotalCosts(float totalCosts) {
        this.totalCosts = totalCosts;
    }

    /**
     * Calculates the total amount of person days and the total cost for
     * all rows.
     */
    public void calculateTotals() {
        this.totalPersonDays = 0.0f;
        this.totalCosts = 0.0f;
        for (BudgetRow row : rows) {
            this.totalPersonDays += row.getPersonDays();
            this.totalCosts += row.getCost();
        }
    }
}

