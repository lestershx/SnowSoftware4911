package ca.bcit.infosys.snowsoftware.bean.project;

import java.io.Serializable;
import java.util.Objects;

/**
 * The BudgetTableRow class represents the data related to the budget table row.
 *
 * @author Greg Song
 * @version 1.0
 */
public class BudgetTableRow implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * The labourGrades variable represents a list of labour grades.
     */
    private String labourGrade;

    /**
     * Represents a labour rate, in $/day for each labour grade.
     */
    private float labourRate;

    /**
     * Represents an amount of person days for each labour grade.
     */
    private float personDays;

    /**
     * Represents a cost for each labour grade. Calculated as personDays *
     * labourRate.
     */
    private float cost;

    /**
     * The BudgetTableRow constructor initializes the budget table data.
     */
    public BudgetTableRow() {

    }

    /**
     * The BudgetTableRow constructor initializes the budget table data. It
     * sets the labour grade, labour rate, person days, and cost. The cost is
     * calculated as personDays * labourRate.
     *
     * @param labourGrade the labour grade.
     * @param labourRate the labour rate of the labour grade.
     * @param personDays the amount of person days for the labour grade.
     */
    public BudgetTableRow(String labourGrade, float labourRate,
                          float personDays) {
        this.labourGrade = labourGrade;
        this.labourRate = labourRate;
        this.personDays = personDays;
        calculateCost();
    }

    /**
     * The getLabourGrade method returns the labour grade.
     *
     * @return labourGrade
     */
    public String getLabourGrade() {
        return labourGrade;
    }

    /**
     * The setLabourGrade method sets the labour grade.
     *
     * @param labourGrade the labour grade.
     */
    public void setLabourGrade(String labourGrade) {
        this.labourGrade = labourGrade;
    }

    /**
     * The getLabourRate method returns the labour rate.
     *
     * @return labourRate
     */
    public float getLabourRate() {
        return labourRate;
    }

    /**
     * The setLabourRate method sets the labour rate.
     *
     * @param labourRate the labour rate.
     */
    public void setLabourRate(float labourRate) {
        this.labourRate = labourRate;
        calculateCost();
    }

    /**
     * The getPersonDays method returns the amount of person days.
     *
     * @return personDays
     */
    public float getPersonDays() {
        return personDays;
    }

    /**
     * The setPersonDays method sets the amount of person days.
     *
     * @param personDays the amount of person days.
     */
    public void setPersonDays(float personDays) {
        this.personDays = (personDays != 0.0f) ? personDays : 0.0f;
        calculateCost();
    }

    /**
     * The getCost method returns the cost.
     *
     * @return cost
     */
    public float getCost() {
        return cost;
    }

    /**
     * The setCost method sets the cost.
     * @param cost the cost.
     */
    public void setCost(float cost) {
        this.cost = cost;
    }


    /**
     * Helper method to calculate the cost for each labour grade.
     */
    public void calculateCost() {
        this.cost = this.personDays * this.labourRate;
    }

    /**
     * The equals method compares two BudgetTableRow objects.
     * @param o the object to compare.
     * @return true if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BudgetTableRow that = (BudgetTableRow) o;
        return Float.compare(labourRate, that.labourRate) == 0
                && Float.compare(personDays, that.personDays) == 0
                && Float.compare(cost, that.cost) == 0
                && Objects.equals(labourGrade, that.labourGrade);
    }

    /**
     * The hashCode method returns the hash code of the BudgetTableRow object.
     * @return the hash code of the BudgetTableRow object.
     */
    @Override
    public int hashCode() {
        return Objects.hash(labourGrade, labourRate, personDays, cost);
    }

    /**
     * The toString method returns the string representation of the
     * BudgetTableRow object.
     * @return the string representation of the BudgetTableRow object.
     */
    @Override
    public String toString() {
        return "BudgetTableRow{"
                + "labourGrade='" + labourGrade + '\''
                + ", labourRate=" + labourRate
                + ", personDays=" + personDays
                + ", cost=" + cost + '}';
    }
}
