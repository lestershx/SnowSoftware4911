package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.budget.BudgetRow;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import ca.bcit.infosys.snowsoftware.util.Message;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;
import org.primefaces.PrimeFaces;
import org.primefaces.component.datatable.DataTable;
import org.primefaces.event.CellEditEvent;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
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
@Named("budgetTable")
@SessionScoped
public class BudgetData implements Serializable {
    private static final long serialVersionUID = 1L;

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
        // Initialize items with default values
        for (String labourGrade : Arrays.asList("JS", "DS", "P1", "P2", "P3",
                "P4", "P5", "P6")) {
            rows.add(new BudgetRow(labourGrade, 0.0f, 0.0f));
        }
        calculateTotals();
    }

    /**
     * Gets the rows of the budget table.
     * @return a list of budget table rows
     */
    public List<BudgetRow> getRows() {
        return rows;
    }

    /**
     * Sets the rows of the budget table.
     * @param rows a list of budget table rows.
     */
    public void setRows(List<BudgetRow> rows) {
        this.rows = rows;
    }

    /**
     * Returns a total amount of person days for all rows.
     * @return a total amount of person days for all rows.
     */
    public float getTotalPersonDays() {
        return totalPersonDays;
    }

    /**
     * Sets a total amount of person days for all rows.
     * @param totalPersonDays a total amount of person days for all rows.
     */
    public void setTotalPersonDays(float totalPersonDays) {
        this.totalPersonDays = totalPersonDays;
    }

    /**
     * Returns a total cost for all rows.
     * @return a total cost for all rows.
     */
    public float getTotalCosts() {
        return totalCosts;
    }

    /**
     * Sets a total cost for all rows.
     * @param totalCosts a total cost for all rows.
     */
    public void setTotalCosts(float totalCosts) {
        this.totalCosts = totalCosts;
    }

    //    public void onCellEdit(CellEditEvent event) {
    //        Object oldValue = event.getOldValue();
    //        Object newValue = event.getNewValue();
    //
    //        if (newValue != null && !newValue.equals(oldValue)) {
    //            FacesMessage msg =
    //            new FacesMessage(FacesMessage.SEVERITY_INFO,
    //            "Cell Changed", "Old: " + oldValue + ", New:" + newValue);
    //            FacesContext.getCurrentInstance().addMessage(null, msg);
    //        }
    //        calculateTotals();
    //    }

    /**
     * The onCellEdit method is called when a cell is edited in
     * the budget table.
     * TODO: currently not triggering updates in the browser.
     * @param event a cell edit event.
     */
    public void onCellEdit(CellEditEvent event) {
        DataTable dataTable = (DataTable) event.getSource();
        BudgetRow editedRow = (BudgetRow) dataTable.getRowData();
        // Recalculate the cost
        editedRow.calculateCost();
        // Update the edited row in the browser
        // RequestContext.getCurrentInstance().update("budgetTable:" +
        // dataTable.getRowIndex());
        // Recalculate totals
        calculateTotals();
        // Update the totals in the browser
        // PrimeFaces.current().ajax().update(":budgetTable:totals");
    }

    /**
     * Calculates the total amount of person days and the total cost for
     * all rows.
     */
    private void calculateTotals() {
        this.totalPersonDays = 0.0f;
        this.totalCosts = 0.0f;
        for (BudgetRow row : rows) {
            this.totalPersonDays += row.getPersonDays();
            this.totalCosts += row.getCost();
        }
    }

    /**
     * The ProjectBean class represents a backing bean for any Project information
     * that needs to be displayed onto the front-end Views.
     *
     * @author Lester Shun
     * @version 1.0
     */
    @Named("ProjectBean")
    @RequestScoped
    public static class ProjectBean implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;

        /** The project's ID as a String. */
        private String projectId;

        /** The project's name as a String. */
        private String projectName;

        /** The project's description as a String. */
        private String description;

        /** The project's creation date as a LocalDate. */
        private LocalDate createdDate;

        /** The project's budget as a BigDecimal. */
        private BigDecimal projectBudget;

        /** The project's status as an ProjectStatus enumerated type. */
        private Project.ProjectStatus projectStatus;

        /** The project manager of the current project as an Employee.*/
        private Employee projectManager;

        /** Injected EmployeeData to get the currentUser. */
        @Inject
        private EmployeeData employeeData;

        /** Injected ProjectData to CRUD Project information.*/
        @Inject
        private ProjectData projectData;

        /**
         * Initializing function to retrieve the current employee and assign
         * it as a project manager.
         */
        @PostConstruct
        public void init() {
            projectManager = employeeData.getCurrentEmployee();
        }

        /**
         * Getter for the project Id.
         *
         * @return projectId - the project id as a String.
         */
        public String getProjectId() {
            return projectId;
        }

        /**
         * Setter for the project Id.
         *
         * @param projectId the project's new Id as a String.
         */
        public void setProjectId(String projectId) {
            this.projectId = projectId;
        }

        /**
         * Getter for the project name.
         *
         * @return projectName - the project's name as a String
         */
        public String getProjectName() {
            return projectName;
        }

        /**
         * Setter for the project name.
         *
         * @param projectName the project's new name as a String
         */
        public void setProjectName(String projectName) {
            this.projectName = projectName;
        }

        /**
         * Getter for the project description.
         *
         * @return description - the project's description as a String
         */
        public String getDescription() {
            return description;
        }

        /**
         * Setter for the project description.
         * @param description the project's description as a String
         */
        public void setDescription(String description) {
            this.description = description;
        }

        /**
         * Getter for the project's creation date.
         * @return createdDate - the project's creation date as a LocalDate.
         */
        public LocalDate getCreatedDate() {
            return createdDate;
        }

        /**
         * Setter for the project's creation date.
         * @param date - the project's creation date as a LocalDate.
         */
        public void setCreatedDate(LocalDate date) {
            this.createdDate = date;
        }

        /**
         * Getter for the project's budget.
         * @return projectBudget as a BigDecimal.
         */
        public BigDecimal getProjectBudget() {
            return projectBudget;
        }

        /**
         * Setter for the project's budget.
         * @param projectBudget - the project's budget as a BigDecimal
         */
        public void setProjectBudget(BigDecimal projectBudget) {
            this.projectBudget = projectBudget;
        }

        /**
         * Getter for the project's manager.
         * @return projectManager - the project's manager as an Employee type.
         */
        public Employee getProjectManager() {
            return projectManager;
        }

        /**
         * Adds a new Project into the database.
         */
        @Transactional
        public void addProject() {
            Project newProject = new Project();
            newProject.setProjectId(projectId);
            newProject.setCreatedDate(LocalDate.now());
            newProject.setModifiedDate(LocalDate.now());
            newProject.setCreatedBy(projectManager.getFirstName());
            newProject.setModifiedBy(projectManager.getFirstName());
            newProject.setProjectName(projectName);
            newProject.setProjectDescription(description);
            newProject.setProjectStatus(Project.ProjectStatus.OPEN);
            newProject.setBudget(projectBudget);

            String result = projectData.addProject(newProject);
            if (result.equals("success")) {
                clearFields();
                PrimeFaces.current().executeScript("PF('newProjectDialog').hide()");
            }
        }

        /**
         * Clear the fields after project is successfully added.
         */
        public void clearFields() {
            projectId = "";
            projectName = "";
            description = "";
            projectBudget = null;
        }

        /**
         * Checks to see if the project id is unique.
         *
         * @param context   The FacesContext instance for the current request.
         * @param component The UIComponent being validated.
         * @param value     The value of the component being validated.
         * @throws ValidatorException If the project ID is not unique,
         *      a ValidatorException is thrown containing an error message.
         */
        public void validateProjectIdUnique(FacesContext context,
                                            UIComponent component, Object value) {
            String id = (String) value;

            if (projectData.doesProjectExist(id)) {
                FacesMessage message = Message.getMessage(
                    "messages", "projectIdUnique", null);
                message.setSeverity(FacesMessage.SEVERITY_ERROR);
                throw new ValidatorException(message);
            }
        }
    }
}

