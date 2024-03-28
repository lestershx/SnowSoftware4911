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
     * The labour grade rates data to access the labour grade rates.
     */
    @Inject
    private LabourGradeRatesData labourGradeRatesData;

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
        // TODO: replace with actual data from the database
        initPersonDay();

        rows = new ArrayList<>();
        rows.add(new BudgetRow("JS", labourGradeRatesData.getJS(),
                currentPersonDay.getJSPersonDays()));
        rows.add(new BudgetRow("DS", labourGradeRatesData.getDS(),
                currentPersonDay.getDSPersonDays()));
        rows.add(new BudgetRow("P1", labourGradeRatesData.getP1(),
                currentPersonDay.getP1PersonDays()));
        rows.add(new BudgetRow("P2", labourGradeRatesData.getP2(),
                currentPersonDay.getP2PersonDays()));
        rows.add(new BudgetRow("P3", labourGradeRatesData.getP3(),
                currentPersonDay.getP3PersonDays()));
        rows.add(new BudgetRow("P4", labourGradeRatesData.getP4(),
                currentPersonDay.getP4PersonDays()));
        rows.add(new BudgetRow("P5", labourGradeRatesData.getP5(),
                currentPersonDay.getP5PersonDays()));
        rows.add(new BudgetRow("P6", labourGradeRatesData.getP6(),
                currentPersonDay.getP6PersonDays()));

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

//        System.out.println("init: " + "\n" + "JS: " + currentPersonDay
//        .getJSPersonDays() + "\n" +
//                "DS: " + currentPersonDay.getDSPersonDays() + "\n" +
//                "P1: " + currentPersonDay.getP1PersonDays() + "\n" +
//                "P2: " + currentPersonDay.getP2PersonDays() + "\n" +
//                "P3: " + currentPersonDay.getP3PersonDays() + "\n" +
//                "P4: " + currentPersonDay.getP4PersonDays() + "\n" +
//                "P5: " + currentPersonDay.getP5PersonDays() + "\n" +
//                "P6: " + currentPersonDay.getP6PersonDays() + "\n");
    }

    /**
     * The save method saves the budget record to the database.
     */
    public void save() {
        System.out.println("-- BudgetData: save --");
        // TODO: check if working correctly
        currentPersonDay.setJSPersonDays(rows.get(0).getPersonDays());
        currentPersonDay.setDSPersonDays(rows.get(1).getPersonDays());
        currentPersonDay.setP1PersonDays(rows.get(2).getPersonDays());
        currentPersonDay.setP2PersonDays(rows.get(3).getPersonDays());
        currentPersonDay.setP3PersonDays(rows.get(4).getPersonDays());
        currentPersonDay.setP4PersonDays(rows.get(5).getPersonDays());
        currentPersonDay.setP5PersonDays(rows.get(6).getPersonDays());
        currentPersonDay.setP6PersonDays(rows.get(7).getPersonDays());

        System.out.println("save: " + "\n" + "JS: " + currentPersonDay.getJSPersonDays() + "\n" +
                "DS: " + currentPersonDay.getDSPersonDays() + "\n" +
                "P1: " + currentPersonDay.getP1PersonDays() + "\n" +
                "P2: " + currentPersonDay.getP2PersonDays() + "\n" +
                "P3: " + currentPersonDay.getP3PersonDays() + "\n" +
                "P4: " + currentPersonDay.getP4PersonDays() + "\n" +
                "P5: " + currentPersonDay.getP5PersonDays() + "\n" +
                "P6: " + currentPersonDay.getP6PersonDays() + "\n");
        try {
            personDayEntityManager.merge(currentPersonDay);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * The load method loads the budget record from the database.
     *
     * @param personDayId the primary key of the budget record
     */
    public void load(int personDayId) {
        personDayEntityManager.find(personDayId);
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
     * Returns the current person day.
     *
     * @return the current person day
     */
    public PersonDay getCurrentPersonDay() {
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

