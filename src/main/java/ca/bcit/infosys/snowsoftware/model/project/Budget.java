package ca.bcit.infosys.snowsoftware.model.project;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * Need description.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Dependent
@Entity
@Table(name = "Budget")
public class Budget implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The budget id.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budgetId")
    private int budgetId;

    /**
     * The date the budget was last modified.
     */
    @Column(name = "modifiedDate")
    private LocalDate modifiedDate;

    /**
     * The person who last modified the budget.
     *
     * Note: Need to clarify if one employee can modify many budgets or many employees
     * can modify many budgets. If mapping many to many, a collection of budgets need
     * to be added to employee?
     */
    @ManyToOne
    @JoinColumn(name = "employeeId", updatable = false, insertable = false)
    @Column(name = "modifiedBy")
    private Employee modifiedBy;

    /**
     * The person who created the budget.
     */
    @ManyToOne
    @JoinColumn(name = "employeeId", updatable = false, insertable = false)
    @Column(name = "createdBy")
    private Employee createdBy;

    /**
     * The date the budget was created.
     */
    @Column(name = "createdDate")
    private LocalDate createdDate;

    /**
     * Number of P1 level person days.
     */
    @Column(name = "P1PersonDays")
    private float P1PersonDays;

    /**
     * Number of P2 level person days.
     */
    @Column(name = "P2PersonDays")
    private float P2PersonDays;

    /**
     * Number of P3 level person days.
     */
    @Column(name = "P3PersonDays")
    private float P3PersonDays;

    /**
     * Number of P4 level person days.
     */
    @Column(name = "P4PersonDays")
    private float P4PersonDays;

    /**
     * Number of P5 level person days.
     */
    @Column(name = "P5PersonDays")
    private float P5PersonDays;

    /**
     * Number of P6 level person days.
     */
    @Column(name = "P6PersonDays")
    private float P6PersonDays;

    /**
     * Number of JS level person days.
     */
    @Column(name = "JSPersonDays")
    private float JSPersonDays;

    /**
     * Number of DS level person days.
     */
    @Column(name = "DSPersonDays")
    private float DSPersonDays;

    /**
     * No argument constructor.
     */
    public Budget() {
    }

    /**
     * Getter for the budget id.
     * @return budgetId
     */
    public int getBudgetId() {
        return budgetId;
    }

    /**
     * Setter for the budget id.
     * @param budgetId to set
     */
    public void setBudgetId(int budgetId) {
        this.budgetId = budgetId;
    }

    /**
     * Getter for the date modified.
     * @return modifiedDate
     */
    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Setter for the date modified.
     * @param modifiedDate to set
     */
    public void setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    /**
     * Getter for the person who last modified the budget.
     * @return modifiedBy
     */
    public Employee getModifiedBy() {
        return modifiedBy;
    }

    /**
     * Setter for the person who last modified the budget.
     * @param modifiedBy the person to set
     */
    public void setModifiedBy(Employee modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    /**
     * Getter for the person who created the budget.
     * @return createdBy
     */
    public Employee getCreatedBy() {
        return createdBy;
    }

    /**
     * Setter for the person who created the budget.
     * @param createdBy the person to set
     */
    public void setCreatedBy(Employee createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Getter for the date created.
     * @return createdDate
     */
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Setter for the date created.
     * @param createdDate to set
     */
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Getter for the number of P1 level person days.
     * @return P1PersonDays
     */
    public float getP1PersonDays() {
        return P1PersonDays;
    }

    /**
     * Setter for the number of P1 level person days.
     * @param p1PersonDays to set
     */
    public void setP1PersonDays(float p1PersonDays) {
        P1PersonDays = p1PersonDays;
    }

    /**
     * Getter for the number of P2 level person days.
     * @return P2PersonDays
     */
    public float getP2PersonDays() {
        return P2PersonDays;
    }

    /**
     * Setter for the number of P2 level person days.
     * @param p2PersonDays to set
     */
    public void setP2PersonDays(float p2PersonDays) {
        P2PersonDays = p2PersonDays;
    }

    /**
     * Getter for the number of P3 level person days.
     * @return P3PersonDays
     */
    public float getP3PersonDays() {
        return P3PersonDays;
    }

    /**
     * Setter for the number of P3 level person days.
     * @param p3PersonDays to set
     */
    public void setP3PersonDays(float p3PersonDays) {
        P3PersonDays = p3PersonDays;
    }

    /**
     * Getter for the number of P4 level person days.
     * @return P4PersonDays
     */
    public float getP4PersonDays() {
        return P4PersonDays;
    }

    /**
     * Setter for the number of P4 level person days.
     * @param p4PersonDays to set
     */
    public void setP4PersonDays(float p4PersonDays) {
        P4PersonDays = p4PersonDays;
    }

    /**
     * Getter for the number of P5 level person days.
     * @return P5PersonDays
     */
    public float getP5PersonDays() {
        return P5PersonDays;
    }

    /**
     * Setter for the number of P5 level person days.
     * @param p5PersonDays to set
     */
    public void setP5PersonDays(float p5PersonDays) {
        P5PersonDays = p5PersonDays;
    }

    /**
     * Getter for the number of P6 level person days.
     * @return P6PersonDays
     */
    public float getP6PersonDays() {
        return P6PersonDays;
    }

    /**
     * Setter for the number of P6 level person days.
     * @param p6PersonDays to set
     */
    public void setP6PersonDays(float p6PersonDays) {
        P6PersonDays = p6PersonDays;
    }

    /**
     * Getter for the number of JS level person days.
     * @return JSPersonDays
     */
    public float getJSPersonDays() {
        return JSPersonDays;
    }

    /**
     * Setter for the number of JS level person days.
     * @param JSPersonDays to set
     */
    public void setJSPersonDays(float JSPersonDays) {
        this.JSPersonDays = JSPersonDays;
    }

    /**
     * Getter for the number of DS level person days.
     * @return DSPersonDays
     */
    public float getDSPersonDays() {
        return DSPersonDays;
    }

    /**
     * Setter for the number of DS level person days.
     * @param DSPersonDays to set
     */
    public void setDSPersonDays(float DSPersonDays) {
        this.DSPersonDays = DSPersonDays;
    }
}
