package ca.bcit.infosys.snowsoftware.model.budget;

import jakarta.enterprise.context.Dependent;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * Represents a PersonDay in the Snow Software Solution enterprise system.
 * Handles the number of person-days for each P-level which is used for
 * project management and calculation of charges.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Dependent
@Entity
@Table(name = "PersonDay")
public class PersonDay implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The personDay id.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "personDayId")
    private int personDayId;

    /**
     * The date the personDay was last modified.
     */
    @Column(name = "modifiedDate")
    private LocalDate modifiedDate;

    /**
     * The name of the person who last modified the personDay.
     * <p>
     * Note: Future improvements can be made by linking this to the actual
     * Employee using the employeeId.
     */
    @Column(name = "modifiedBy")
    private String modifiedBy;

    /**
     * The name of the person who created the personDay.
     * <p>
     * Note: Future improvements can be made by linking this to the actual
     * Employee using the employeeId.
     */
    @Column(name = "createdBy")
    private String createdBy;

    /**
     * The date the personDay was created.
     */
    @Column(name = "createdDate")
    private LocalDate createdDate;

    /**
     * Number of P1 level person days.
     */
    @Column(name = "P1PersonDays")
    private float p1PersonDays;

    /**
     * Number of P2 level person days.
     */
    @Column(name = "P2PersonDays")
    private float p2PersonDays;

    /**
     * Number of P3 level person days.
     */
    @Column(name = "P3PersonDays")
    private float p3PersonDays;

    /**
     * Number of P4 level person days.
     */
    @Column(name = "P4PersonDays")
    private float p4PersonDays;

    /**
     * Number of P5 level person days.
     */
    @Column(name = "P5PersonDays")
    private float p5PersonDays;

    /**
     * Number of P6 level person days.
     */
    @Column(name = "P6PersonDays")
    private float p6PersonDays;

    /**
     * Number of JS level person days.
     */
    @Column(name = "JSPersonDays")
    private float jsPersonDays;

    /**
     * Number of DS level person days.
     */
    @Column(name = "DSPersonDays")
    private float dsPersonDays;

    /**
     * No argument constructor.
     */
    public PersonDay() {
    }

    /**
     * Constructor with parameters for days worked at each labour grade.
     * @param js Days worked at Labour Grade JS
     * @param ds Days worked at Labour Grade DS
     * @param p1 Days worked at Labour Grade P1
     * @param p2 Days worked at Labour Grade P2
     * @param p3 Days worked at Labour Grade P3
     * @param p4 Days worked at Labour Grade P4
     * @param p5 Days worked at Labour Grade P5
     * @param p6 Days worked at Labour Grade P6
     */
    public PersonDay(
            float js, float ds, float p1, float p2,
            float p3, float p4, float p5, float p6
    ) {
        this.jsPersonDays = js;
        this.dsPersonDays = ds;
        this.p1PersonDays = p1;
        this.p2PersonDays = p2;
        this.p3PersonDays = p3;
        this.p4PersonDays = p4;
        this.p5PersonDays = p5;
        this.p6PersonDays = p6;
    }

    /**
     * Getter for the personDay id.
     *
     * @return personDayId
     */
    public int getPersonDayId() {
        return personDayId;
    }

    /**
     * Setter for the personDay id.
     *
     * @param personDayId to set
     */
    public void setPersonDayId(int personDayId) {
        this.personDayId = personDayId;
    }

    /**
     * Getter for the date modified.
     *
     * @return modifiedDate
     */
    public LocalDate getModifiedDate() {
        return modifiedDate;
    }

    /**
     * Setter for the date modified.
     *
     * @param modifiedDate to set
     */
    public void setModifiedDate(LocalDate modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    /**
     * Getter for the name of the person who last modified the personDay.
     *
     * @return modifiedBy
     */
    public String getModifiedBy() {
        return modifiedBy;
    }

    /**
     * Setter for the name of the person who last modified the personDay.
     *
     * @param modifiedBy the person to set
     */
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    /**
     * Getter for the name of the person who created the personDay.
     *
     * @return createdBy
     */
    public String getCreatedBy() {
        return createdBy;
    }

    /**
     * Setter for the name of the person who created the personDay.
     *
     * @param createdBy the person to set
     */
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Getter for the date created.
     *
     * @return createdDate
     */
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    /**
     * Setter for the date created.
     *
     * @param createdDate to set
     */
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Getter for the number of P1 level person days.
     *
     * @return P1PersonDays
     */
    public float getP1PersonDays() {
        return p1PersonDays;
    }

    /**
     * Setter for the number of P1 level person days.
     *
     * @param p1PD to set
     */
    public void setP1PersonDays(float p1PD) {
        this.p1PersonDays = p1PD;
    }

    /**
     * Getter for the number of P2 level person days.
     *
     * @return P2PersonDays
     */
    public float getP2PersonDays() {
        return p2PersonDays;
    }

    /**
     * Setter for the number of P2 level person days.
     *
     * @param p2PD to set
     */
    public void setP2PersonDays(float p2PD) {
        this.p2PersonDays = p2PD;
    }

    /**
     * Getter for the number of P3 level person days.
     *
     * @return P3PersonDays
     */
    public float getP3PersonDays() {
        return p3PersonDays;
    }

    /**
     * Setter for the number of P3 level person days.
     *
     * @param p3PD to set
     */
    public void setP3PersonDays(float p3PD) {
        this.p3PersonDays = p3PD;
    }

    /**
     * Getter for the number of P4 level person days.
     *
     * @return P4PersonDays
     */
    public float getP4PersonDays() {
        return p4PersonDays;
    }

    /**
     * Setter for the number of P4 level person days.
     *
     * @param p4PD to set
     */
    public void setP4PersonDays(float p4PD) {
        this.p4PersonDays = p4PD;
    }

    /**
     * Getter for the number of P5 level person days.
     *
     * @return P5PersonDays
     */
    public float getP5PersonDays() {
        return p5PersonDays;
    }

    /**
     * Setter for the number of P5 level person days.
     *
     * @param p5PD to set
     */
    public void setP5PersonDays(float p5PD) {
        this.p5PersonDays = p5PD;
    }

    /**
     * Getter for the number of P6 level person days.
     *
     * @return P6PersonDays
     */
    public float getP6PersonDays() {
        return p6PersonDays;
    }

    /**
     * Setter for the number of P6 level person days.
     *
     * @param p6PD to set
     */
    public void setP6PersonDays(float p6PD) {
        this.p6PersonDays = p6PD;
    }

    /**
     * Getter for the number of JS level person days.
     *
     * @return JSPersonDays
     */
    public float getJSPersonDays() {
        return jsPersonDays;
    }

    /**
     * Setter for the number of JS level person days.
     *
     * @param jsPD to set
     */
    public void setJSPersonDays(float jsPD) {
        this.jsPersonDays = jsPD;
    }

    /**
     * Getter for the number of DS level person days.
     *
     * @return DSPersonDays
     */
    public float getDSPersonDays() {
        return dsPersonDays;
    }

    /**
     * Setter for the number of DS level person days.
     *
     * @param dsPD to set
     */
    public void setDSPersonDays(float dsPD) {
        this.dsPersonDays = dsPD;
    }

    /**
     * Set all PersonDay property to the input's value.
     * @param pd input person day
     */
    public void setAll(PersonDay pd) {
        this.setDSPersonDays(pd.getDSPersonDays());
        this.setJSPersonDays(pd.getJSPersonDays());
        this.setP3PersonDays(pd.getP3PersonDays());
        this.setP2PersonDays(pd.getP2PersonDays());
        this.setP4PersonDays(pd.getP4PersonDays());
        this.setP6PersonDays(pd.getP6PersonDays());
        this.setP5PersonDays(pd.getP5PersonDays());
    }

    @Override
    public String toString() {
        return "PersonDay{"
                + "personDayId=" + personDayId
                + ", modifiedDate=" + modifiedDate
                + ", modifiedBy='" + modifiedBy + '\''
                + ", createdBy='" + createdBy + '\''
                + ", createdDate=" + createdDate
                + ", p1PersonDays=" + p1PersonDays
                + ", p2PersonDays=" + p2PersonDays
                + ", p3PersonDays=" + p3PersonDays
                + ", p4PersonDays=" + p4PersonDays
                + ", p5PersonDays=" + p5PersonDays
                + ", p6PersonDays=" + p6PersonDays
                + ", jsPersonDays=" + jsPersonDays
                + ", dsPersonDays=" + dsPersonDays
                + '}';
    }
}
