package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ca.bcit.infosys.snowsoftware.bean.BudgetTableRow;
import org.primefaces.event.CellEditEvent;

/**
 * The BudgetTable class represents the data related to the budget table.
 * It provides methods to manage the budget table data, such as adding, editing, and deleting budget table data.
 *
 * @author Greg Song
 * @version 1.0
 */
@Named
@SessionScoped
public class BudgetTable implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * The rows variable represents a list of budget table rows.
     */
    private List<BudgetTableRow> rows;
    private float totalPersonDays;
    private float totalCosts;

    @PostConstruct
    public void init() {
        rows = new ArrayList<>();
        // Initialize items with default values
        for (String labourGrade : Arrays.asList("JS", "DS", "P1", "P2", "P3", "P4", "P5", "P6")) {
            rows.add(new BudgetTableRow(labourGrade, 0.0f, 0.0f));
        }
        calculateTotals();
    }

    public List<BudgetTableRow> getRows() {
        return rows;
    }

    public float getTotalPersonDays() {
        return totalPersonDays;
    }

    public float getTotalCosts() {
        return totalCosts;
    }

    public void onCellEdit(CellEditEvent event) {
        Object oldValue = event.getOldValue();
        Object newValue = event.getNewValue();

        if (newValue != null && !newValue.equals(oldValue)) {
            FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Cell Changed", "Old: " + oldValue + ", New:" + newValue);
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
        calculateTotals();
    }

    private void calculateTotals() {
        totalPersonDays = 0.0f;
        totalCosts = 0.0f;
        for (BudgetTableRow row : rows) {
            totalPersonDays += row.getPersonDays();
            totalCosts += row.getCost();
        }
    }
}

