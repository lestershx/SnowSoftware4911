package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.PersonDayEntityManager;
import ca.bcit.infosys.snowsoftware.access.project.WorkPackageEntityManager;
import ca.bcit.infosys.snowsoftware.access.timesheet.TimesheetRowEntityManager;
import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.TimesheetRow;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage;
import ca.bcit.infosys.snowsoftware.model.workPackage.WorkPackage.WorkPackageStatus;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import org.primefaces.PrimeFaces;
import org.primefaces.context.PrimeRequestContext;
import org.primefaces.event.NodeExpandEvent;
import org.primefaces.event.NodeSelectEvent;
import org.primefaces.event.RowEditEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.TreeNode;

/**
 * The WorkPackageData class represents the data related to work packages.
 * It provides methods to manage work package data, such as adding, editing,
 * and deleting work packages.
 * <p>
 * This class extends Prime Faces Lazy Data Model to lazy load data into the
 * data tables.
 *
 * @author Amedeo Romano, Betty Nguyen
 * @version 1.0
 */
@Named("WorkPackageData")
@SessionScoped
public class WorkPackageData extends LazyDataModel<WorkPackage>
        implements Serializable {

    /**
     * The first index of the first row for the dataset.
     */
    private static final int FIRST_INDEX = 0;

    /**
     * The number 1.
     */
    private static final int ONE = 1;

    /**
     * The number 2.
     */
    private static final int TWO = 2;

    /**
     * The number 3.
     */
    private static final int THREE = 3;

    /**
     * The number 4.
     */
    private static final int FOUR = 4;

    /**
     * The number 5.
     */
    private static final int FIVE = 5;

    /**
     * The number 6.
     */
    private static final int SIX = 6;

    /**
     * The number 7.
     */
    private static final int SEVEN = 7;

    /**
     * The number of set pages for pagination.
     */
    private static final int PAGE_SIZE = 10;

    /**
     * The number of labour grades. Used to initialize an array.
     */
    private static final int NUM_LABOUR_GRADES = 8;

    /**
     * The WorkPackageEntityManager class is responsible for managing work
     * package entities. It provides methods to perform operations on work
     * package entities, such as adding, editing, and deleting work packages.
     */
    @Inject
    private WorkPackageEntityManager workPackageEntityManager;

    /**
     * The TimesheetRowEntityManager class is responsible for managing
     * TimesheetRow entities. It provides methods to perform operations on
     * timesheeetRows, such as adding, editing, and deleting timesheetRows.
     */
    @Inject
    private TimesheetRowEntityManager timesheetRowEntityManager;

    /**
     * The BudgetEntityManager class is responsible for managing budgets
     * for work packages.
     * It provides methods to add, edit, and retrieve budget information.
     */
    @Inject
    private PersonDayEntityManager personDaysEntityManager;

    /**
     * The EmployeeEntityManager that handles CRUD operations
     * for the Employee table.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * The ProjectData class that stores Project related
     * information.
     */
    @Inject
    private ProjectData projectData;

    /**
     * The WorkPackageData class that stores WorkPackage related
     * information.
     */
    @Inject
    private NewWorkPackageData newWorkPackageData;

    /**
     * The WorkPackageData class that stores WorkPackage related
     * information.
     */
    @Inject
    private EditWorkPackageData editWorkPackageData;

    /**
     * The WorkPackageData class that stores WorkPackage related
     * information.
     */
    @Inject
    private LabourGradeRatesData labourGradeRatesData;

    /**
     * The root node of the tree created from the list
     * of work packages.
     */
    private TreeNode<WorkPackage> workPackageNode;

    /**
     * The list of work packages that are a part
     * of the selected project.
     */
    private List<WorkPackage> workPackageList;

    /**
     * The list of all WorkPackages that are associated with the currently
     * logged in Employee.
     */
    private List<WorkPackage> employeeWorkPackageList;

    /**
     * The currentWorkPackage variable represents the currently selected
     * work package.
     */
    private WorkPackage currentWorkPackage;

    /**
     * The newWorkPackage variable represents a new work package that is being
     * added or edited.
     * <p>
     * Work packages are entities that contain information and data related to
     * different tasks or activities.
     * <p>
     * This variable is used within the WorkPackageData class to hold the new
     * work package before it is added or saved.
     */
    private WorkPackage newWorkPackage;


    /**
     * The selectedNode variable represents the currently selected node in
     * the tree. Used to get the selected work package from the TreeTable in
     * the WorkPackageList view.
     */
    private TreeNode<WorkPackage> selectedNode;

    /**
     * Post construct method that initializes the lists of work packages.
     */
    @PostConstruct
    public void init() {
        workPackageList = new ArrayList<>();
        workPackageNode = new DefaultTreeNode<>();
        employeeWorkPackageList = new ArrayList<>();
        selectedNode = new DefaultTreeNode<>();
        currentWorkPackage = null;
    }

    /**
     * Getter for newWorkPackageDate.
     * @return newWorkPackageData is the newWorkPackageData object to get.
     */
    public NewWorkPackageData getNewWorkPackageData() {
        return newWorkPackageData;
    }

    /**
     * Setter for newWorkPackageData.
     * @param newWorkPackageData the object to set
     */
    public void setNewWorkPackageData(NewWorkPackageData newWorkPackageData) {
        this.newWorkPackageData = newWorkPackageData;
    }

    /**
     * Getter for editWorkPackageData.
     * @return editWorkPackageData is the editWorkPackageData object to get.
     */
    public EditWorkPackageData getEditWorkPackageData() {
        return editWorkPackageData;
    }

    /**
     * Setter for editWorkPackageData.
     * @param editWorkPackageData is the editWorkPackageData object to set.
     */
    public void setEditWorkPackageData(EditWorkPackageData editWorkPackageData) {
        this.editWorkPackageData = editWorkPackageData;
    }

    /**
     * Used to handle NodeSelectEvent in the TreeTable in the WorkPackageList
     * view.
     *
     * @param event the NodeSelectEvent
     */
    // public void onNodeSelect(NodeSelectEvent event) {
    //     System.out.println("NodeSelectEvent: " + event.getTreeNode().getData());
    //     if (event.getTreeNode().getData() != null) {
    //         WorkPackage wp = (WorkPackage) event.getTreeNode().getData();
    //         setCurrentWorkPackage(wp);
    //         // creates list to hold wpids from root to selected node
    //         List<String> path = new ArrayList<>();
    //         TreeNode<WorkPackage> node = event.getTreeNode();
    //         while (node != null) {
    //             WorkPackage curr = node.getData();
    //             if (curr != null) {
    //                 path.add(unpackWorkPackageId(curr));
    //             }
    //             node = node.getParent();
    //         }
    //         Collections.reverse(path);
    //         // load the current data for the selected work package
    //         newWorkPackageData.loadCurrentData(currentWorkPackage, path);
    //     }
    // }

    /**
     * Takes a WorkPackage and unpacks the work package ID if there is a
     * parent work package ID.
     *
     * @param workPackage the work package of the workPackageId to unpack
     * @return the unpacked work package ID, or the work package ID if there
     * is no parent work package ID.
     */
    public String unpackWorkPackageId(WorkPackage workPackage) {
        String wpid = workPackage.getWorkPackageId();
        String parentWpid = workPackage.getParentWorkPackageId();

        if (parentWpid == null || parentWpid.isEmpty()) {
            return wpid;
        }
        // To check if work package ID and parent work package ID are the same
        if (wpid.equals(parentWpid)) {
            return wpid;
        }
        // To check if work package ID starts with parent work package ID,
        // then return the rest of the work package ID
        if (wpid.startsWith(parentWpid)) {
            return wpid.substring(parentWpid.length());
        }

        return "default";
    }

    /**
     * The addWorkPackage method is used to add a new work package to the list
     * of work packages.
     * <p>
     * A work package is an entity that contains information and data related
     * to different tasks or activities.
     *
     * @return A string representing the status of the operation.
     */
    public String addWorkPackage() {
        workPackageList.add(newWorkPackage);
        refreshList(projectData.getCurrentProject().getProjectId());
        return null;
    }

    /**
     * Edits a given work package.
     *
     * @param workPackage The work package to be edited.
     * @return A string representing the status of the operation.
     */
    public String editWorkPackage(WorkPackage workPackage) {
        refreshList(projectData.getCurrentProject().getProjectId());
       PrimeFaces.current().ajax().update("workPackageTable" +
               ":workPackageList");
        return null;
    }

    /**
     * Deletes a work package with the specified ID.
     *
     * @param workPackageId The ID of the work package to be deleted.
     * @return A string representing the status of the operation.
     */
    public String deleteWorkPackage(String workPackageId) {
        refreshList(projectData.getCurrentProject().getProjectId());
        return null;
    }


    /**
     * Saves the changes made to the current work package.
     *
     * @return A string representing the status of the operation.
     */
    public String save() {
        return null;
    }

    /**
     * Refreshes the list of work packages for the specified project.
     * <p>
     * This method updates the list of work packages displayed in the user
     * interface to reflect any changes made to the work packages of the
     * specified project.
     *
     * @param projectId projectId
     **/
    public void refreshList(String projectId) {
        workPackageList = load(FIRST_INDEX, PAGE_SIZE, null, null);
        // createWorkPackageNodes();

    }

    /**
     * Adds the person day to the work package.
     * <p>
     * A person day is the financial resources allocated to the work package.
     *
     * @return A string representing the status of the operation.
     */
    public String addPersonDay() {
        return null;
    }

    /**
     * Edits the person day of a given work package.
     * This method updates the budget information of the specified work package.
     *
     * @param personDay person day object representing
     *                  the updated budget information.
     * @return A string representing the status of the operation.
     */
    public String editPersonDay(PersonDay personDay) {
        return null;
    }

    /**
     * Returns the selected node in the tree.
     */
    public TreeNode<WorkPackage> getSelectedNode() {
        return selectedNode;
    }

    /**
     * Sets the selected node in the tree.
     *
     * @param selectedNode the selected node to set
     */
    public void setSelectedNode(TreeNode<WorkPackage> selectedNode) {
        this.selectedNode = selectedNode;
    }

    /**
     * Returns the current work package.
     *
     * @return The current work package.
     */
    public WorkPackage getCurrentWorkPackage() {
        return currentWorkPackage;
    }

    /**
     * Sets the current work package.
     *
     * @param currentWorkPackage work package to set
     */
    public void setCurrentWorkPackage(WorkPackage currentWorkPackage) {

        System.out.println("Current Work Package: ");
        this.currentWorkPackage = currentWorkPackage;
    }

    /**
     * Retrieves a new work package.
     *
     * @return The new work package.
     */
    public WorkPackage getNewWorkPackage() {
        return newWorkPackage;
    }

    /**
     * Sets a new work package.
     * <p>
     * This method sets the provided work package as the new work package.
     *
     * @param newWorkPackage The work package object to be set.
     */
    public void setNewWorkPackage(WorkPackage newWorkPackage) {
        this.newWorkPackage = newWorkPackage;
    }

    /**
     * Retrieves the list of work packages that belong to the
     * specified project identified by project ID.
     *
     * @return The list of work packages in the project.
     */
    public List<WorkPackage> getWorkPackageList() {
        workPackageList = load(FIRST_INDEX, PAGE_SIZE, null, null);
        return workPackageList;
    }

    /**
     * Sets the list of work packages.
     *
     * @param workPackageList to set
     */
    public void setWorkPackageList(List<WorkPackage> workPackageList) {
        this.workPackageList = workPackageList;
    }

    /**
     * Gets the budget id from the join table WorkPackageBudget.
     *
     * @param wpid the work package id.
     * @return the budget id linked to the work package.
     */
    public int getWorkPackagePersonDayId(String wpid) {
        return workPackageEntityManager.getPersonDayIdByWorkPackage(wpid);
    }

    /**
     * Gets the estimated budget id from the join table WorkPackageEstimate.
     *
     * @param wpid the work package id.
     * @return the estimate budget id linked to the work package.
     */
    public int getWorkPackageEstimatedBudgetId(String wpid) {
        return workPackageEntityManager.getEstimatedBudgetIdByWorkPackage(wpid);
    }

    /**
     * Gets the Responsible Engineer's name who manages the work
     * package for the project.
     *
     * @param wpid the work package id
     * @return the name of the Responsible Engineer managing the
     * work package, otherwise returns a message stating
     * no assigned Responsible Engineer for work package
     */
    public String getWorkPackageResponsibleEngineer(String wpid) {
        int responsibleEngineerId = workPackageEntityManager.
                getResponsibleEngineerId(wpid);
        if (responsibleEngineerId == -1) {
            return "None assigned";
        } else {
            Employee re = getResponsibleEngineer(responsibleEngineerId);
            return re.getFirstName();
        }
    }

    /**
     * Get the Responsible Engineer who is an Employee
     * by Employee ID.
     *
     * @param reid the employee id of the Responsible Engineer.
     * @return the Employee who manages the work package.
     */
    public Employee getResponsibleEngineer(int reid) {
        return employeeEntityManager.find(reid);
    }

    /**
     * Assigns an employee to the a work package.
     *
     * @param wpid the work package id
     * @param eid  the employee id
     */
    public void assignEmployee(String wpid, int eid) {
        workPackageEntityManager.assignEmployee(wpid, eid);
    }

    /**
     * Opens the "Assign Employees" Dialog on the WorkPackageList View.
     *
     * @param wp the Work Package to open the dialog for.
     */
    public void showAssignEmployeesWPDialog(WorkPackage wp) {
        PrimeFaces.current().executeScript(
                "PF('assignEmployeesWPDialog').show();");
        // Trigger the action method
        setCurrentWorkPackage(wp);
    }

    /**
     * Assigns a responsible engineer to the a work package
     * Replaces current responsible engineer if there is one.
     *
     * @param wpid the work package id
     * @param eid  the employee id
     */
    public void assignResponsibleEngineer(String wpid, int eid) {
        workPackageEntityManager.assignResponsibleEngineer(wpid, eid);
    }

    /**
     * Unassigns an employee from a work package.
     *
     * @param wpid the work package id
     * @param eid  the employee id
     */
    public void unassign(String wpid, int eid) {
        workPackageEntityManager.unassignEmployee(wpid, eid);
    }

    /**
     * Gets the work package root node for the PrimeFaces TreeTable.
     *
     * @return the root node of the work package tree
     */
    public TreeNode<WorkPackage> getWorkPackageNode() {
        workPackageNode = createWorkPackageNodes();
        return workPackageNode;
    }

    /**
     * Sets the work package root node for the PrimeFaces TreeTable.
     *
     * @param workPackageNode the root node of the work package tree
     */
    public void setWorkPackageNode(TreeNode<WorkPackage> workPackageNode) {
        this.workPackageNode = workPackageNode;
    }

    /**
     * Creates a PrimeFaces TreeTable of work packages
     * using the work package list.
     *
     * @return the root node containing the work package tree
     */
    public TreeNode<WorkPackage> createWorkPackageNodes() {
        workPackageList = getWorkPackageList();
        workPackageNode = new DefaultTreeNode<>();
        Map<String, TreeNode<WorkPackage>> allNodes = new HashMap<>();

        // Create nodes for each work package
        for (WorkPackage wp : workPackageList) {
            TreeNode<WorkPackage> node = new DefaultTreeNode<>(wp, null);
            allNodes.put(wp.getWorkPackageId(), node);
        }

        //Build the tree structure using the nodes
        for (WorkPackage wp : workPackageList) {
            String wpid = wp.getWorkPackageId();
            String parentWpid = wp.getParentWorkPackageId();

            // If a work package's parentWorkPackageId is null, empty, or
            // refers to its own workPackageId, add it to the root node
            if (parentWpid == null || parentWpid.isEmpty()
                    || parentWpid.equals(wp.getWorkPackageId())) {

                workPackageNode.getChildren().add(allNodes.get(wpid));
            } else {
                // Add the work package node to an existing node as a child
                TreeNode<WorkPackage> parentNode = allNodes.get(parentWpid);
                if (parentNode != null) {
                    parentNode.getChildren().add(allNodes.get(wpid));
                }
            }
        }
        return workPackageNode;
    }

    /**
     * Action method. Used when a workpackage is selected in wplist UI.
     * @param wp - the work package to be set as the current.
     */
    public void onWPSelect(WorkPackage wp) {
        setCurrentWorkPackage(wp);
    }
    
    /**
     * Action method. Used when a parent wp is selcted in wplist UI
     * when user wants to go up the hierarchy.
     */
    public void onParentSelect() {
        WorkPackage wp = workPackageEntityManager
        		.find(currentWorkPackage.getParentWorkPackageId());
        setCurrentWorkPackage(wp);
    }
    
    /**
     * Action method. Used when a new project is selected in the project list.
     */
    public void removeCurrentWorkPackage() {
        setCurrentWorkPackage(null);
    }
    
    /**
     * Verifies if work package is the one currently selected.
     * Used in UI to support conditional rendering.
     * @param wp - the work package to verify.
     * @return boolean, true if the wp is current, false if not.
     */
    public boolean isCurrent(WorkPackage wp) {
        if (currentWorkPackage == null || wp == null) {
            return false;
        }
        return currentWorkPackage.getWorkPackageId()
        		.equals(wp.getWorkPackageId());
    }
    
    /**
     * Checks if there is a work package currently selected.
     * @return boolean, true if there is a currently selected one.
     */
    public boolean hasCurrent() {
        return currentWorkPackage != null;
    }

    /**
     * Returns a css class if the param work package is the current wp.
     * Used in the work package list tables to highlight parent wp.
     * @param wp - the workpackage to verify
     * @return string that represents css class "parent-row"
     */
    public String getParentRowClass(WorkPackage wp) {
        if (currentWorkPackage == null) {
            return "";
        }
        if (this.isCurrent(wp)) {
            return "parent-row";
        }
        return "";
    }

    /**
     * Checks UI state condition and returns boolean.
     * Used to check whether or not to render the back button in wplist.
     * @return boolean, true if condition checks out.
     */
    public boolean showWPBackButton() {
        return currentWorkPackage != null && currentWorkPackage
        		.getParentWorkPackageId() != null;
    }

    /**
     * Getter for the employeeWorkPackageList.
     *
     * @return employeeWorkPackageList
     */
    public List<WorkPackage> getEmployeeWorkPackageList() {
        return employeeWorkPackageList;
    }

    /**
     * Setter for the employeeWorkPackageList.
     *
     * @param employeeWorkPackageList to set
     */
    public void setEmployeeWorkPackageList(
            List<WorkPackage> employeeWorkPackageList) {
        this.employeeWorkPackageList = employeeWorkPackageList;
    }

    /**
     * Retrieves all workPackages belonging to an Employee from the database.
     * Work packages must be of open status.
     *
     * @param employeeId of the employee
     */
    public void getEmployeeWorkPackages(int employeeId) {
        employeeWorkPackageList = workPackageEntityManager.
                getWorkPackagesByEmployeeId(employeeId, FIRST_INDEX, PAGE_SIZE)
                .stream()
                .filter(wp -> wp.getWpStatus().equals(WorkPackageStatus.OPEN))
                .collect(Collectors.toList());
        /*
        Manually add the Time-off special wps that are not associated with
        any employee (common to all employees)
         */
        WorkPackage flex = workPackageEntityManager.find("FLEX");
        if (flex != null) {
            employeeWorkPackageList.add(flex);
        }
        WorkPackage stat = workPackageEntityManager.find("STAT");
        if (stat != null) {
            employeeWorkPackageList.add(stat);
        }
        WorkPackage vacn = workPackageEntityManager.find("VACN");
        if (vacn != null) {
            employeeWorkPackageList.add(vacn);
        }
        WorkPackage sick = workPackageEntityManager.find("SICK");
        if (sick != null) {
            employeeWorkPackageList.add(sick);
        }
    }

    /**
     * Remove all currently "ASSIGNED" Employees from the current project.
     */
    public void resetAssignedEmployees() {
        workPackageEntityManager.removeAllEmployeesFromWP(
                currentWorkPackage.getWorkPackageId());
    }

    /**
     * Gets the list of employees assigned to the specified
     * work package.
     *
     * @return the list of employees assigned to the specified WP
     */
    public List<Employee> getEmployeesAssignedToWorkPackage() {
        List<Employee> employees = new ArrayList<>();

        if (currentWorkPackage != null) {
            employees = workPackageEntityManager.getEmployeesByWorkPackage(
                    currentWorkPackage.getWorkPackageId());
        }
        return employees;
    }

    /**
     * Gets the list of employees that are not assigned to the specified
     * work package.
     *
     * @return the list of employees not assigned to the specified WP
     */
    public List<Employee> getEmployeesNotAssignedToWorkPackage() {
        List<Employee> nonWorkPackageEmployees = new ArrayList<>();

        for (Employee pe : projectData.getAllAssignedEmployees()) {
            boolean isAssigned = false;
            for (Employee wpe : getEmployeesAssignedToWorkPackage()) {
                if (pe.equals(wpe)) {
                    isAssigned = true;
                    break;
                }
            }
            if (!isAssigned) {
                nonWorkPackageEmployees.add(pe);
            }
        }
        return nonWorkPackageEmployees;
    }

    /**
     * Override count method returns the number of entries in the
     * work package dataset.
     *
     * @param map A map containing filter metadata (not used in this method).
     * @return The total number of work packages in the project.
     */
    @Override
    public int count(Map<String, FilterMeta> map) {
        return workPackageEntityManager.countWorkPackagesInProject();
    }

    /**
     * Loads a list of work packages based on pagination
     * settings, sorting, and filtering criteria.
     *
     * @param first    The index of the first record to load.
     * @param pageSize The maximum number of records to load.
     * @param map      A map containing sorting metadata
     *                 (not used in this method).
     * @param map1     A map containing filter metadata
     *                 (not used in this method).
     * @return A list of work packages loaded according to the
     * specified pagination settings.
     */
    @Override
    public List<WorkPackage> load(
            int first, int pageSize, Map<String, SortMeta> map,
            Map<String, FilterMeta> map1) {
        List<WorkPackage> workPackages = workPackageEntityManager.
                getWorkPackagesInProject(
                        projectData.getCurrentProject().getProjectId(), first,
                         pageSize
                );
        setRowCount(workPackageEntityManager.countWorkPackagesInProject());

        System.out.println("Project ID: " + projectData.getCurrentProject().
            getProjectId());
        String currentProjectId = projectData.getCurrentProject().
        		getProjectId();
        
        //modified by bsin to return only the current workpackage's children
        if (currentWorkPackage == null) {
            List<WorkPackage> filteredWorkPackages = workPackages.stream().
                filter(wp -> wp.getParentWorkPackageId() == null).
                collect(Collectors.toList());

            return filteredWorkPackages;
        } else {
            List<WorkPackage> filteredWorkPackages = workPackages.stream().
                filter(wp -> wp.getParentWorkPackageId() != null 
                && (wp.getParentWorkPackageId().equals(currentWorkPackage.
                		getWorkPackageId()))).
                        collect(Collectors.toList());

            filteredWorkPackages.add(currentWorkPackage);
            filteredWorkPackages.
                sort(Comparator.comparing(WorkPackage::getWorkPackageId));

            return filteredWorkPackages;
        }

        // return workPackages;
    }

    /**
     * Calculates the amount of PersonDays for a Work Package.
     *
     * @param workPackage to convert to PersonDays
     * @return PersonDay object for the Work Package
     */
    public PersonDay calculateExpense(WorkPackage workPackage, LocalDate d) {
        TimesheetRow[] associatedTSRows = timesheetRowEntityManager.
                findByWorkPackageId(workPackage.getWorkPackageId());

        /*
        Integer array of size 8. Initialized to 0. Follows same order that is in
        the LabourGradeRate table. element 0 == LabourGradeId 1 (JS),
        element 1 == LabourGradeId 2 (DS) etc.
        */
        float[] hoursPerLGrade = new float[NUM_LABOUR_GRADES];
        for (TimesheetRow tsRow : associatedTSRows) {
        	
        	//if tsRow was authored before the input date, then ignore this row
        	if(tsRow.getTimesheet().getCreatedDate().isAfter(d)) {
        		continue;
        	}
        	
            // grade is based on the IDs of the LabourGradeRate table.
            int grade = tsRow.getTimesheet().getEmployee().getLabourGradeId();
            switch (grade) {
                // represents JS
                case ONE:
                    hoursPerLGrade[0] += tsRow.calculateRowTotalHours();
                    break;
                // represents DS
                case TWO:
                    hoursPerLGrade[ONE] += tsRow.calculateRowTotalHours();
                    break;
                // represents P1
                case THREE:
                    hoursPerLGrade[TWO] += tsRow.calculateRowTotalHours();
                    break;
                // represents P2
                case FOUR:
                    hoursPerLGrade[THREE] += tsRow.calculateRowTotalHours();
                    break;
                // represents P3
                case FIVE:
                    hoursPerLGrade[FOUR] += tsRow.calculateRowTotalHours();
                    break;
                // represents P4
                case SIX:
                    hoursPerLGrade[FIVE] += tsRow.calculateRowTotalHours();
                    break;
                // represents P5
                case SEVEN:
                    hoursPerLGrade[SIX] += tsRow.calculateRowTotalHours();
                    break;
                // represents P6
                case NUM_LABOUR_GRADES:
                    hoursPerLGrade[SEVEN] += tsRow.calculateRowTotalHours();
                    break;
                default:
                    break;
            }
        }

        // convert hours to days (8 hours per day)
        for (int i = 0; i < hoursPerLGrade.length; i++) {
            hoursPerLGrade[i] /= NUM_LABOUR_GRADES;
        }

        return new PersonDay(
                hoursPerLGrade[0], hoursPerLGrade[ONE], hoursPerLGrade[TWO],
                hoursPerLGrade[THREE], hoursPerLGrade[FOUR],
                hoursPerLGrade[FIVE], hoursPerLGrade[SIX], hoursPerLGrade[SEVEN]
        );
    }

    /**
     * Sets the status of the work package to the opposite state.
     *
     * @param workPackage is the item to be changed
     */
    public void toggleWorkPackageStatus(WorkPackage workPackage) {
    	WorkPackageStatus status = null;
        if (workPackage.getWpStatus() == WorkPackageStatus.OPEN) {
            status = WorkPackageStatus.CLOSED;
        } else {
            status = WorkPackageStatus.OPEN;
        }
        this.setChildrenWorkPackageStatus(workPackage, status);       
    }
    
    /**
     * Sets the status of a work package and all its decendents recursively.
     * @param workPackage - the wp to set status.
     * @param status - enum either open or closed.
     */
    public void setChildrenWorkPackageStatus(WorkPackage workPackage, 
    		WorkPackageStatus status) {

        //set status
    	workPackage.setWpStatus(status);
        workPackageEntityManager.merge(workPackage);
    	//get children
        List<WorkPackage> level = workPackageEntityManager.
        		getAllWorkPackagesByParentId(
        		workPackage.getWorkPackageId());
        if (!level.isEmpty()) {
            for (WorkPackage child : level) {
            	child.setWpStatus(status);
                workPackageEntityManager.merge(child);
                setChildrenWorkPackageStatus(child, status);
            }
        }
    }

    /**
     * Gets the dollar value of the work package's budget.
     * @param wp - the workpackage to get the budget from,
     * @return string of the dollar value of the budget.
     */
    public String getBudgetValue(WorkPackage wp) {
        return labourGradeRatesData.getDollarAmountString(wp.getBudget());  
    }

    /**
     * Gets the dollar value of the work package's init estimate.
     * @param wp - the workpackage to the get the est. from.
     * @return string of the dollar value of the estimate.
     */
    public String getInitEstimateValue(WorkPackage wp) {
        if (wp.getInitialEstimate() == null) {
            return "No Initial Estimate";
        }
        return labourGradeRatesData.
        		getDollarAmountString(wp.getInitialEstimate());  
    }

    /**
     * Gets the dollar value of the work package's init estimate.
     * @param wp - the workpackage to the get the est. from.
     * @return string of the dollar value of the estimate.
     */
    public String getActualEffortValue(WorkPackage wp) {
        PersonDay pd = calculateExpense(wp, LocalDate.now());
        return labourGradeRatesData.
        		getDollarAmountString(pd);  
    }

    /**
     * Gets the total allocated budget for a work package.
     * @param wp - the workpackage to get the budget from.
     * @return string of the dollar value of the budget.
     */
    public String getAllocatedBudgetValue(WorkPackage wp) {

        //get children
        List<WorkPackage> children = workPackageEntityManager.
        		getAllWorkPackagesByParentId(
        		wp.getWorkPackageId());
        BigDecimal allocatedBudget = new BigDecimal("0.00");
        //recursively get children's budget
        for (WorkPackage child : children) {
            BigDecimal childBudget = getChildrenAllocatedBudget(child);
            allocatedBudget = allocatedBudget.add(childBudget);
        }
        return "$" + allocatedBudget.toString();
    }

    /**
     * Recursive method to get the allocated budget of a work package.
     * Traverses all the decendents of the work package to get the total.
     * @param wp - the workpackage to the get the allocated budget from.
     * @return BigDecimal representing the dollar value.
     */
    public BigDecimal getChildrenAllocatedBudget(WorkPackage wp) {

        //get children
        List<WorkPackage> children = workPackageEntityManager.
        		getAllWorkPackagesByParentId(
        		wp.getWorkPackageId());

        if (children.isEmpty()) {
            return labourGradeRatesData.getDollarAmount(wp.getBudget());
        }
        BigDecimal allocatedBudget = new BigDecimal("0.00");
        for (WorkPackage child : children) {
            allocatedBudget = allocatedBudget.
            		add(getChildrenAllocatedBudget(child));
        }

        return allocatedBudget.max(labourGradeRatesData.
        		getDollarAmount(wp.getBudget()));
    }
}
