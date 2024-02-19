package ca.bcit.infosys.snowsoftware.bean;

import java.io.Serializable;
import java.util.Objects;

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
     * Represents a cost for each labour grade. Calculated as personDays * labourRate.
     */
    private float cost;

    /**
     * The BudgetTableRow constructor initializes the budget table data.
     */
    public BudgetTableRow() {

    }

    /**
     * The BudgetTableRow constructor initializes the budget table data. It sets the labour grade, labour rate, person days, and cost. The cost is calculated as personDays * labourRate.
     *
     * @param labourGrade
     * @param labourRate
     * @param personDays
     */
    public BudgetTableRow(String labourGrade, float labourRate, Float personDays) {
        this.labourGrade = labourGrade;
        this.labourRate = labourRate;
        this.personDays = personDays;
        this.cost = calculateCost();
    }

    public String getLabourGrade() {
        return labourGrade;
    }

    public void setLabourGrade(String labourGrade) {
        this.labourGrade = labourGrade;
    }

    public float getLabourRate() {
        return labourRate;
    }

    public void setLabourRate(float labourRate) {
        this.labourRate = labourRate;
        setCost(calculateCost());
    }

    public float getPersonDays() {
        return personDays;
    }

    public void setPersonDays(Float personDays) {
        this.personDays = personDays;
        setCost(calculateCost());
    }

    public float getCost() {
        return cost;
    }

    public void setCost(Float cost) {
        this.cost = cost;
    }


    /**
     * Helper method to calculate the cost for each labour grade.
     *
     * @return labourGrade
     */
    private float calculateCost() {
        cost = personDays * labourRate;
        return cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BudgetTableRow that = (BudgetTableRow) o;
        return Float.compare(labourRate, that.labourRate) == 0 && Float.compare(personDays, that.personDays) == 0 && Float.compare(cost, that.cost) == 0 && Objects.equals(labourGrade, that.labourGrade);
    }

    @Override
    public int hashCode() {
        return Objects.hash(labourGrade, labourRate, personDays, cost);
    }

    @Override
    public String toString() {
        return "BudgetTableRow{" +
                "labourGrade='" + labourGrade + '\'' +
                ", labourRate=" + labourRate +
                ", personDays=" + personDays +
                ", cost=" + cost +
                '}';
    }
}
