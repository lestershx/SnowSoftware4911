package ca.bcit.infosys.snowsoftware.bean.project;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;

import ca.bcit.infosys.snowsoftware.access.project.PersonDayEntityManager;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
  * Stores the labour grade rates for all grades.
  * @author Buck Sin
  * @version 1.0   
  */
@ApplicationScoped
public class LabourGradeRatesData implements Serializable {
    
    @Serial
    private static final long serialVersionUID = 1L;
    
    /**
     * Entity manager used to retrieve labour rates data.
     */
    @Inject
    private PersonDayEntityManager personDaysEntityManager;
    
    /**
     * Labour grade rate for the DS grade.
     */
    private BigDecimal dS;
    
    /**
     * Labour grade rate for the DS grade.
     */
    private BigDecimal jS;
    
    /**
     * Labour grade rate for the P1 grade.
     */
    private BigDecimal p1;
    
    /**
     * Labour grade rate for the P2 grade.
     */
    private BigDecimal p2;
    
    /**
     * Labour grade rate for the P3 grade.
     */
    private BigDecimal p3;
    
    /**
     * Labour grade rate for the P4 grade.
     */
    private BigDecimal p4;
    
    /**
     * Labour grade rate for the P5 grade.
     */
    private BigDecimal p5;
    
    /**
     * Labour grade rate for the P6 grade.
     */
    private BigDecimal p6;

    /**
     * Getter for the rate for the DS grade.
     * @return DS the rate value.
     */
    public BigDecimal getDS() {
        return dS;
    }
    
    /**
     * Setter for the rate for the DS grade.
     * @param newDS the rate value to be set.
     */
    public void setDS(BigDecimal newDS) {
        this.dS = newDS;
    }
    
    /**
     * Getter for the rate for the JS grade.
     * @return JS the rate value.
     */
    public BigDecimal getJS() {
        return jS;
    }

    /**
     * Setter for the rate for the JS grade.
     * @param newJS the rate value to be set.
     */
    public void setJS(BigDecimal newJS) {
        this.jS = newJS;
    }

    /**
     * Getter for the rate for the P1 grade.
     * @return P1 the rate value.
     */
    public BigDecimal getP1() {
        return p1;
    }

    /**
     * Setter for the rate for the P1 grade.
     * @param p1 the rate value to be set.
     */
    public void setP1(BigDecimal p1) {
        this.p1 = p1;
    }

    /**
     * Getter for the rate for the P3 grade.
     * @return P3 the rate value.
     */
    public BigDecimal getP3() {
        return p3;
    }

    /**
     * Setter for the rate for the P3 grade.
     * @param p3 the rate value to be set.
     */
    public void setP3(BigDecimal p3) {
        this.p3 = p3;
    }

    /**
     * Getter for the rate for the P4 grade.
     * @return P4 the rate value.
     */
    public BigDecimal getP4() {
        return p4;
    }

    /**
     * Setter for the rate for the P4 grade.
     * @param p4 the rate value to be set.
     */
    public void setP4(BigDecimal p4) {
        this.p4 = p4;
    }

    /**
     * Getter for the rate for the P2 grade.
     * @return P2 the rate value.
     */
    public BigDecimal getP2() {
        return p2;
    }

    /**
     * Setter for the rate for the P2 grade.
     * @param p2 the rate value to be set.
     */
    public void setP2(BigDecimal p2) {
        this.p2 = p2;
    }
    
    /**
     * Getter for the rate for the P5 grade.
     * @return P5 the rate value.
     */
    public BigDecimal getP5() {
        return p5;
    }

    /**
     * Setter for the rate for the P5 grade.
     * @param p5 the rate value to be set.
     */
    public void setP5(BigDecimal p5) {
        this.p5 = p5;
    }

    /**
     * Getter for the rate for the P6 grade.
     * @return P6 the rate value.
     */
    public BigDecimal getP6() {
        return p6;
    }

    /**
     * Setter for the rate for the P6 grade.
     * @param p6 the rate value to be set.
     */
    public void setP6(BigDecimal p6) {
        this.p6 = p6;
    }
    
    /**
     * Retrieves the labour rate data.
     */
    @PostConstruct
    public void getRates() {
        
        List<Object[]> rates = personDaysEntityManager.getLabourGradeRates();
        
        for (Object[] row : rates) {
            switch (row[0].toString()) {
                case "DS": this.dS = new BigDecimal((int) row[1]);
                break;
                case "JS": this.jS = new BigDecimal((int) row[1]);
                break;
                case "P1": this.p1 = new BigDecimal((int) row[1]);
                break;
                case "P2": this.p2 = new BigDecimal((int) row[1]);
                break;
                case "P3": this.p3 = new BigDecimal((int) row[1]);
                break;
                case "P4": this.p4 = new BigDecimal((int) row[1]);
                break;
                case "P5": this.p5 = new BigDecimal((int) row[1]);
                break;
                case "P6": this.p6 = new BigDecimal((int) row[1]);
                break;
                default: break;
            }
        }
        
        System.out.println("--getting labour rates--");
        System.out.println("DS: " + this.dS);
        System.out.println("JS: " + this.jS);
        System.out.println("P1: " + this.p1);
        System.out.println("P2: " + this.p2);
        System.out.println("P3: " + this.p3);
        System.out.println("P4: " + this.p4);
        System.out.println("P5: " + this.p5);
        System.out.println("P6: " + this.p6);
    }
    
    /**
     * calculates the dollar amount of a PersonDay object using this 
     * class's labour rates.
     * 
     * @param pdObj person days object
     * @return total the total dollar amount as a BigDecimal object
     */
    public BigDecimal getDollarAmount(PersonDay pdObj) {
        
        BigDecimal total = new BigDecimal(0.0);
        
        if (!((Float) pdObj.getDSPersonDays() == null)) {
            BigDecimal pdDS = new BigDecimal(pdObj.getDSPersonDays());
            total = total.add(pdDS.multiply(this.dS));
        }

        if (!((Float) pdObj.getJSPersonDays() == null)) {
            BigDecimal pdJS = new BigDecimal(pdObj.getDSPersonDays());
            total = total.add(pdJS.multiply(this.jS));
        }
        
        if (!((Float) pdObj.getP1PersonDays() == null)) {
            BigDecimal pdP1 = new BigDecimal(pdObj.getP1PersonDays());
            total = total.add(pdP1.multiply(this.p1));
        }
        
        if (!((Float) pdObj.getP2PersonDays() == null)) {
            BigDecimal pdP2 = new BigDecimal(pdObj.getP2PersonDays());
            total = total.add(pdP2.multiply(this.p2));
        }

        if (!((Float) pdObj.getP3PersonDays() == null)) {
            BigDecimal pdP3 = new BigDecimal(pdObj.getP3PersonDays());
            total = total.add(pdP3.multiply(this.p3));
        }
        
        if (!((Float) pdObj.getP4PersonDays() == null)) {
            BigDecimal pdP4 = new BigDecimal(pdObj.getP4PersonDays());
            total = total.add(pdP4.multiply(this.p4));
        }
        
        if (!((Float) pdObj.getP5PersonDays() == null)) {
            BigDecimal pdP5 = new BigDecimal(pdObj.getP5PersonDays());
            total = total.add(pdP5.multiply(this.p5));
        }
        
        if (!((Float) pdObj.getP6PersonDays() == null)) {
            BigDecimal pdP6 = new BigDecimal(pdObj.getP6PersonDays());
            total = total.add(pdP6.multiply(this.p6));
        };
        
        
        return total;
    }
    
    /**
     * calculates the dollar amount of a PersonDay object using this 
     * class's labour rates.
     * 
     * @param pdObj the person days object to convert to a dollar amount
     * @return total the total dollar amount as a string
     */
    public String getDollarAmountString(PersonDay pdObj) {
        BigDecimal total = this.getDollarAmount(pdObj);
        return NumberFormat.getCurrencyInstance().format(total);
    }

}
