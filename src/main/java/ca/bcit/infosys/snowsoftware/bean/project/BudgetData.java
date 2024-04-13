package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.project.PersonDayEntityManager;
import ca.bcit.infosys.snowsoftware.model.budget.BudgetRow;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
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
     * The index of the P3 labour grade in the rows list.
     */
    final int p3Index = 3;

    /**
     * The index of the P4 labour grade in the rows list.
     */
    final int p4Index = 4;

    /**
     * The index of the P5 labour grade in the rows list.
     */
    final int p5Index = 5;

    /**
     * The index of the P6 labour grade in the rows list.
     */
    final int p6Index = 6;

    /**
     * The index of the P7 labour grade in the rows list.
     */
    final int p7Index = 7;

    /**
     * The budget entity manager to access the budget records.
     */
    @Inject
    private PersonDayEntityManager personDayEntityManager;

    /**
     * The budget record for the project.
     */
    private PersonDay currentPersonDay;

    /**
     * The rows variable represents a list of budget table rows.
     */
    private List<BudgetRow> rows;

    /**
     * Represents a total amount of person days for all labour grades.
     */
    private float totalPersonDays;

    /**
     * Represents a total cost for all labour grades. Calculated as the sum
     * of costs for all labour grades.
     */
    private BigDecimal totalCosts;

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
        initPersonDay();
        List<Object[]> labourGradeRates = personDayEntityManager.
            getLabourGradeRates();

        rows = new ArrayList<>();
        for (var labourGradeRate : labourGradeRates) {
            String labourGrade = (String) labourGradeRate[0];
            Integer rate = (Integer) labourGradeRate[1];
            rows.add(new BudgetRow(labourGrade, BigDecimal.valueOf(rate),
                    0.0f));
        }

        calculateTotals();
    }

    /**
     * The initPersonDay method initializes the current person day.
     */
    private void initPersonDay() {
        currentPersonDay = new PersonDay();
        currentPersonDay.setJSPersonDays(0.0f);
        currentPersonDay.setDSPersonDays(0.0f);
        currentPersonDay.setP1PersonDays(0.0f);
        currentPersonDay.setP2PersonDays(0.0f);
        currentPersonDay.setP3PersonDays(0.0f);
        currentPersonDay.setP4PersonDays(0.0f);
        currentPersonDay.setP5PersonDays(0.0f);
        currentPersonDay.setP6PersonDays(0.0f);
    }

    /**
     * Saves the data set in the BudgetRows to the currentPersonDay object.
     */
    public void save() {
        currentPersonDay.setJSPersonDays(rows.get(0).getPersonDays());
        currentPersonDay.setDSPersonDays(rows.get(1).getPersonDays());
        currentPersonDay.setP1PersonDays(rows.get(2).getPersonDays());
        currentPersonDay.setP2PersonDays(rows.get(p3Index).getPersonDays());
        currentPersonDay.setP3PersonDays(rows.get(p4Index).getPersonDays());
        currentPersonDay.setP4PersonDays(rows.get(p5Index).getPersonDays());
        currentPersonDay.setP5PersonDays(rows.get(p6Index).getPersonDays());
        currentPersonDay.setP6PersonDays(rows.get(p7Index).getPersonDays());
    }

    /**
     * Loads the PersonDay object into the currentPersonDay object and
     * calculates totals for the budget table.
     *
     * @param personDay the PersonDay object to load
     */
    public void load(PersonDay personDay) {
        currentPersonDay = personDay;
        rows.get(0).setPersonDays(personDay.getJSPersonDays());
        rows.get(1).setPersonDays(personDay.getDSPersonDays());
        rows.get(2).setPersonDays(personDay.getP1PersonDays());
        rows.get(p3Index).setPersonDays(personDay.getP2PersonDays());
        rows.get(p4Index).setPersonDays(personDay.getP3PersonDays());
        rows.get(p5Index).setPersonDays(personDay.getP4PersonDays());
        rows.get(p6Index).setPersonDays(personDay.getP5PersonDays());
        rows.get(p7Index).setPersonDays(personDay.getP6PersonDays());
        calculateTotals();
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
    public BigDecimal getTotalCosts() {
        return totalCosts;
    }

    /**
     * Sets a total cost for all rows.
     *
     * @param totalCosts a total cost for all rows.
     */
    public void setTotalCosts(BigDecimal totalCosts) {
        this.totalCosts = totalCosts;
    }

    /**
     * Saves the data in the BudgetRows to the currentPersonDay object and
     * returns it.
     *
     * @return the current person day
     */
    public PersonDay getCurrentPersonDay() {
        save();
        return this.currentPersonDay;
    }

    /**
     * Sets the current person day.
     *
     * @param pd the current person day
     */
    public void setCurrentPersonDay(PersonDay pd) {
        currentPersonDay = pd;
    }

    /**
     * Calculates the total amount of person days and the total cost for
     * all rows.
     */
    public void calculateTotals() {
        this.totalPersonDays = 0.0f;
        this.totalCosts = new BigDecimal("0.0");
        for (BudgetRow row : rows) {
            this.totalPersonDays += row.getPersonDays();
            this.totalCosts = this.totalCosts.add(row.getCost());
        }
    }
}
