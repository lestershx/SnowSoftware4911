package ca.bcit.infosys.snowsoftware.bean.employee;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.html.HtmlForm;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.inject.Inject;
import org.mindrot.jbcrypt.BCrypt;
import org.primefaces.PrimeFaces;
import org.primefaces.util.LangUtils;

import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.ResourceBundle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Arrays;
import java.util.Objects;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * The EmployeeData class represents the data related to Employees that will
 * be used in the frontend.
 *
 * @author Brandon Chan, Amedeo Romano, Betty Nguyen
 * @version 1.0
 */
@Named("EmployeeData")
@SessionScoped
public class EmployeeData implements Serializable {

    /**
     * Represents the Junior Manager pay grade level.
     */
    public static final int JS = 1;

    /**
     * Represents the Director Manager pay grade level.
     */
    public static final int DS = 2;

    /**
     * Represents the pay grade level 1.
     */
    public static final int P1 = 3;

    /**
     * Represents the pay grade level 2.
     */
    public static final int P2 = 4;

    /**
     * Represents the pay grade level 3.
     */
    public static final int P3 = 5;

    /**
     * Represents the pay grade level 4.
     */
    public static final int P4 = 6;

    /**
     * Represents the pay grade level 5.
     */
    public static final int P5 = 7;

    /**
     * Represents the pay grade level 6.
     */
    public static final int P6 = 8;

    /**
     * The employeeEntityManager variable is an instance of the
     * EmployeeEntityManager class.
     * It handles CRUD functionality for the Employee entity.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * Represents the currently logged in employee.
     */
    private Employee currentEmployee;

    /**
     * Represents employee to edit.
     */
    private Employee employeeToEdit = new Employee();

    /**
     * Represents the labour grade of an employee to edit.
     */
    private Employee.LabourGrade employeeToEditLabourGrade;

    /**
     * Represents a selected role for an employee to edit.
     * They can be HR or SA or none.
     */
    private String employeeToEditSelectedRole;

    /**
     * The string value of what a user selects in
     * the supervisor search bar.
     */
    private String searchSupervisorText;

    /**
     * Represents a list of active employees visible for Human
     * Resources and System Admin Users.
     */
    private List<Employee> activeEmployeeList;

    /**
     * Represents a list of active employees that have
     * gotten filtered by the search.
     */
    private List<Employee> filteredActiveEmployeeList;

    /**
     * Represents a list of un active employees visible for Human
     * Resources and System Admin Users.
     */
    private List<Employee> unActiveEmployeeList;

    /**
     * Represents a list of un active employees
     * that have gotten filtered by the search.
     */
    private List<Employee> filteredUnActiveEmployeeList;

    /**
     * The current active filter tab for filtering employees.
     */
    private int activeIndex;

    /**
     * Used to check if should render archive employee
     * list or not.
     */
    private boolean showArchiveEmployeeList;

    /**
     * Getter for the currentEmployee.
     *
     * @return currentEmployee
     */
    public Employee getCurrentEmployee() {
        return currentEmployee;
    }

    /**
     * Setter for the currentEmployee.
     *
     * @param currentEmployee to be set
     */
    public void setCurrentEmployee(Employee currentEmployee) {
        this.currentEmployee = currentEmployee;
    }

    /**
     * Getter for the employeeToEdit.
     *
     * @return employeeToEdit
     */
    public Employee getEmployeeToEdit() {
        if (employeeToEdit != null) {
            setLabourGradeEnum(employeeToEdit.getLabourGradeId());
        }
        return employeeToEdit;
    }

    /**
     * Setter for the employeeToEdit.
     *
     * @param employeeToEdit to be set
     */
    public void setEmployeeToEdit(
            Employee employeeToEdit) {
        this.employeeToEdit = employeeToEdit;
    }

    /**
     * Getter for the employeeToEditLabourGrade.
     *
     * @return employeeToEditLabourGrade
     */
    public Employee.LabourGrade getEmployeeToEditLabourGrade() {
        return employeeToEditLabourGrade;
    }

    /**
     * Setter for the employeeToEditLabourGrade.
     *
     * @param labourGrade to be set
     */
    public void setEmployeeToEditLabourGrade(
            Employee.LabourGrade labourGrade) {
        this.employeeToEditLabourGrade = labourGrade;
    }

    /**
     * Getter for employeeToEditSelectedRole.
     *
     * @return employeeToEditSelectedRole
     */
    public String getEmployeeToEditSelectedRole() {
        return employeeToEditSelectedRole;
    }

    /**
     * Setter for employeeToEditSelectedRole.
     *
     * @param employeeToEditSelectedRole as a string
     */
    public void setEmployeeToEditSelectedRole(
            String employeeToEditSelectedRole) {
        this.employeeToEditSelectedRole = employeeToEditSelectedRole;
    }

    /**
     * Getter for searchSupervisorText.
     *
     * @return searchSupervisorText
     */
    public String getSearchSupervisorText() {
        return searchSupervisorText;
    }

    /**
     * Setter for searchSupervisorText.
     *
     * @param searchSupervisorText as a string
     */
    public void setSearchSupervisorText(String searchSupervisorText) {
        this.searchSupervisorText = searchSupervisorText;
    }

    /**
     * Returns all active employees required in view based on role.
     *
     * @return List of Employees
     */
    public List<Employee> getAllActiveEmployees() {
        this.activeEmployeeList = employeeEntityManager.getAllActiveEmployees();
        return activeEmployeeList;
    }

    /**
     * Returns all un active employees required in view based on role.
     *
     * @return List of Employees
     */
    public List<Employee> getAllUnActiveEmployees() {
        this.unActiveEmployeeList = employeeEntityManager.
            getAllUnActiveEmployees();
        return unActiveEmployeeList;
    }

    /**
     * Gets the current active filter tab index.
     *
     * @return the active filter tab index
     */
    public int getActiveIndex() {
        return activeIndex;
    }

    /**
     * Sets the current active filter tab index.
     *
     * @param activeIndex to set
     */
    public void setActiveIndex(int activeIndex) {
        this.activeIndex = activeIndex;
    }

    /**
     * Gets showArchiveEmployeeList value.
     *
     * @return boolean if to show archive employee list
     */
    public boolean isShowArchiveEmployeeList() {
        return showArchiveEmployeeList;
    }

    /**
     * Sets the showArchiveEmployeeList value.
     *
     * @param showArchiveEmployeeList to set
     */
    public void setShowArchiveEmployeeList(boolean showArchiveEmployeeList) {
        this.showArchiveEmployeeList = showArchiveEmployeeList;
    }

    /**
     * Used to select which employee list to view.
     *
     * @param showArchiveEmpList to set showArchiveEmployeeList
     * @param activeInd as the index to set
     * @return success string to reload the page
     */
    public String changeEmployeeList(
        boolean showArchiveEmpList, int activeInd) {
        setActiveIndex(activeInd);
        setShowArchiveEmployeeList(showArchiveEmpList);
        return "success";
    }

    /**
     * Returns all employees who are project managers.
     * That means that the employees have created projects.
     * 
     * @return List of Employees
     */
    public List<Employee> getAllProjectManagers() {
        return employeeEntityManager.getAllProjectManagers();
    }

    /**
     * Checks if the current employee is a project manager.
     * A project manager is an employee who has created projects.
     * 
     * @return true if the current employee
     *         is a project manager, false otherwise
     */
    public boolean isCurrentEmployeeProjectManager() {
        return employeeEntityManager.
            checkIfProjectManager(currentEmployee.getEmployeeId());
    }

    /**
     * Checks if the current employee is a supervisor.
     * 
     * @return true if the current employee is a supervisor, false otherwise
     */
    public boolean isCurrentEmployeeSupervisor() {
        return employeeEntityManager.
            checkIfSupervisor(currentEmployee.getEmployeeId());
    }

    /**
     * Checks if the current employee is a timesheet approver.
     * 
     * @return true if the current employee is
     *         a timesheet approver, false otherwise
     */
    public boolean isCurrentEmployeeTimesheetApprover() {
        return employeeEntityManager.
            checkIfTimesheetApprover(currentEmployee.getEmployeeId());
    }

    /**
     * Check if the current employee is a responsible engineer.
     * 
     * @return true if the current employee is
     *         a responsible engineer, false otherwise
     */
    public boolean isCurrentEmployeeResponsibleEngineer() {
        return employeeEntityManager.
            checkIfResponsibleEngineer(currentEmployee.getEmployeeId());
    }

    /**
     * Edits an Employee record in the database.
     *
     * @return a string for navigation
     */
    public String editEmployee() {
        FacesContext context = FacesContext.getCurrentInstance();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                context.getViewRoot().getLocale());
        checkUsernameAlreadyExists(context, bundle,
                employeeToEdit.getUsername());
        if (context.isValidationFailed()) {
            return "failure";
        }

        String passwordInDb = employeeEntityManager.find(
            employeeToEdit.getEmployeeId()).getPassword();

        //if passwordInDb != password in input field
        // the password was changed so need to hash
        if (!Objects.equals(passwordInDb, employeeToEdit.getPassword())) {
            String unhashed = employeeToEdit.getPassword();
            String hashed = BCrypt.hashpw(unhashed, BCrypt.gensalt());
            employeeToEdit.setPassword(hashed);
        }

        employeeToEdit.setHumanResource(Objects.
                equals(employeeToEditSelectedRole, "HUMAN_RESOURCES"));
        employeeToEdit.setSystemAdmin(Objects.
                equals(employeeToEditSelectedRole, "SYSTEM_ADMIN"));

        employeeToEdit.setIsArchived(false);

        // TODO: need to fix message for no labour grade selected
        switch (employeeToEditLabourGrade) {
            case JS -> employeeToEdit.setLabourGradeId(JS);
            case DS -> employeeToEdit.setLabourGradeId(DS);
            case P1 -> employeeToEdit.setLabourGradeId(P1);
            case P2 -> employeeToEdit.setLabourGradeId(P2);
            case P3 -> employeeToEdit.setLabourGradeId(P3);
            case P4 -> employeeToEdit.setLabourGradeId(P4);
            case P5 -> employeeToEdit.setLabourGradeId(P5);
            case P6 -> employeeToEdit.setLabourGradeId(P6);
            default -> System.out.println("No labour grade selected");
        }

        // do a try-catch to handle issues with merging to db
        try {
            employeeEntityManager.merge(employeeToEdit);
        // catching exception violates checkstyle rule
        } catch (Exception e) {
            return "failure";
        }
        refreshList();
        PrimeFaces.current().executeScript("PF('manageProductDialog').hide()");
        return "employeeList.xhtml";
    }

    /**
     * Deletes an Employee record from the database.
     *
     * @return a string for navigation
     */
    public String deleteEmployee() {
        if (employeeToEdit != null) {
            // Retrieve the managed entity or reattach it if detached
            Employee managedEmployee = employeeEntityManager.
                    find(employeeToEdit.getEmployeeId());
            // Remove the entity
            employeeEntityManager.remove(managedEmployee);
            // Clear the reference to avoid accidental use
            employeeToEdit = null;
            // Refresh or update any necessary data
            refreshList();

            return "success";
        } else {
            return null;
        }
    }

    /**
     * Archives an Employee record from the database.
     *
     * @return a string for navigation
     */
    public String archiveEmployee() {
        if (employeeToEdit != null) {
            // Retrieve the managed entity or reattach it if detached
            Employee managedEmployee = employeeEntityManager.
                find(employeeToEdit.getEmployeeId());
            // Archive the entity
            employeeEntityManager.archive(managedEmployee);

            if (managedEmployee.getSubordinates() != null) {
                for (Employee emp: managedEmployee.getSubordinates()) {
                    unassignSupervisor(emp.getEmployeeId());
                    assignSupervisor(currentEmployee.getEmployeeId(),
                        emp.getEmployeeId());
                }
            }

            // Clear the reference to avoid accidental use
            employeeToEdit = null;
            // Refresh or update any necessary data
            refreshList();

            return "success";
        } else {
            return null;
        }
    }


    /**
     * Returns all employees required in view based on role.
     */
    public void refreshList() {
        employeeEntityManager.getAllActiveEmployees();
    }

    /**
     * Changes the current employee's password.
     *
     * @param newPassword the employee's new password.
     * @return string for navigation.
     */
    public boolean changePassword(String newPassword) {
        if (currentEmployee != null) {
            String hashed = BCrypt.hashpw(newPassword, BCrypt.gensalt());
            currentEmployee.setPassword(hashed);
            employeeEntityManager.merge(currentEmployee);
            return true;
        }
        return false;
    }

    /**
     * Clears the list of active employees.
     */
    public void clearActiveEmployeeList() {
        if (activeEmployeeList == null) {
            return;
        }
        activeEmployeeList.clear();
    }

    /**
     * Clears the list unactive of employees.
     */
    public void clearUnActiveEmployeeList() {
        if (unActiveEmployeeList == null) {
            return;
        }
        unActiveEmployeeList.clear();
    }

    /**
     * Gets the labour grade enum code from the given labour
     * grade id value.
     *
     * @param labourGrade the integer value representing the
     *                    labour grade.
     * @return the labour grade enum code
     */
    public Employee.LabourGrade getLabourGradeEnum(int labourGrade) {
        return Arrays.stream(Employee.LabourGrade.values()).
                filter(grade -> grade.ordinal() == labourGrade - 1).
                findFirst().
                orElse(null);
    }

    /**
     * Sets the labour grade.
     *
     * @param labourGrade of the employee to edit
     */
    public void setLabourGradeEnum(int labourGrade) {
        setEmployeeToEditLabourGrade(getLabourGradeEnum(labourGrade));
    }

    /**
     * Assigns a supervisor to an employee.
     * New supervisor will be set as a timesheet approver.
     * Previous supervisor will be unassigned as timesheet approver.
     *
     * @param supervisorId id of the supervisor
     * @param employeeId   id of the employee being supervised
     */
    public void assignSupervisor(int supervisorId, int employeeId) {
        employeeEntityManager.assignSupervisor(supervisorId, employeeId);
    }

    /**
     * Assigns a supervisor to an employee - overloaded method.
     * New supervisor will be set as a timesheet approver.
     * Previous supervisor will be unassigned as timesheet approver.
     *
     * @param supervisor as an employee object
     * @param employee   as an employee object
     */
    public void assignSupervisor(Employee supervisor, Employee employee) {
        employeeEntityManager.assignSupervisor(supervisor.getEmployeeId(),
                employee.getEmployeeId());
    }

    /**
     * Unassigns a supervisor to an employee.
     * Supervisor will be removed as the timesheet approver.
     * Employee will be left with null supervisor.
     *
     * @param employeeId id of the subject employee
     */
    public void unassignSupervisor(int employeeId) {
        employeeEntityManager.unassignSupervisor(employeeId);
    }

    /**
     * Checks to see if the current employee is a supervisor.
     *
     * @return true if current employee has subordinates, false otherwise.
     */
    public boolean isSupervisor() {
        return !currentEmployee.getSubordinates().isEmpty();
    }

    /**
     * Assigns a timesheet approver to an employee.
     *
     * @param tsAppId    id of the ts approver
     * @param employeeId id of the subject employee
     */
    public void assignTimesheetApprover(int tsAppId, int employeeId) {
        employeeEntityManager.assignTimesheetApprover(tsAppId, employeeId);
    }

    /**
     * Assigns a timesheet approver to an employee - overloaded method.
     *
     * @param tsApp    timesheet approver as an employee object
     * @param employee as an employee object
     */
    public void assignTimesheetApprover(Employee tsApp, Employee employee) {
        employeeEntityManager.assignTimesheetApprover(tsApp.getEmployeeId(),
            employee.getEmployeeId());
    }

    /**
     * Unsssigns a timesheet approver to an employee.
     * It will not allow the supervisor to be unassigned.
     *
     * @param tsAppId    id of the ts approver
     * @param employeeId id of the subject employee
     */
    public void unassignTimesheetApprover(int tsAppId, int employeeId) {
        employeeEntityManager.unassignTimesheetApprover(tsAppId, employeeId);
    }

    /**
     * Unsssigns all timesheet approvers to an employee except supervisor.
     *
     * @param employeeId id of the subject employee
     */
    public void unassignAllTimesheetApprovers(int employeeId) {
        employeeEntityManager.unassignAllTimesheetApprovers(employeeId);
    }

    /**
     * Extracts the user id from the select supervisor dropdown menu.
     *
     * @param input as a string
     * @return the extracted employee id
     */
    public int extractIdFromDropDownString(String input) {
        Pattern pattern = Pattern.compile("(\\d+)\\s+-\\s+\\w+\\s+\\w+");

        Matcher matcher = pattern.matcher(input);

        if (matcher.find()) {
            String idString = matcher.group(1);
            return Integer.parseInt(idString);
        } else {
            throw new IllegalArgumentException(
                    "ID not found in the input string."
            );
        }
    }

    /**
     * Gets a list of supervisors for the Supervisor search bar.
     *
     * @param supervisorName as the supervisor they are looking up.
     * @return a supervisor employee
     */
    public List<String> completeSearchSupervisorText(String supervisorName) {
        String queryLowerCase = supervisorName.toLowerCase();
        List<Employee> employees = employeeEntityManager.
            getAllActiveEmployees();

        // This is to change the output of the list to be:
        // 1 - firstName lastName
        return employees.stream().
                filter(employee -> employee.getFirstName().
                        toLowerCase().startsWith(queryLowerCase)).
                map(employee -> String.format(
                        "%d - %s %s", employee.getEmployeeId(),
                        employee.getFirstName(), employee.getLastName())).
                collect(Collectors.toList());
    }

    /**
     * Concats the employees supervisors firstName and lastName
     * to get the supervisor's full name.
     *
     * @param employee as the employee whose supervisor we want
     * @return the full name of the supervisor
     */
    public String getSupervisorFullName(Employee employee) {
        if (employee != null && employee.getSupervisor() != null) {
            return employee.getSupervisor().getFirstName()
                    + " " + employee.getSupervisor().getLastName();
        } else {
            return "no Supervisor";
        }
    }

    /**
     * Changes an employee's supervisor.
     *
     * @return path to page we want to navigate too
     */
    public String changeEmployeeSupervisor() {
        // Validate if searchSupervisorText is empty
        if (searchSupervisorText == null ||
            searchSupervisorText.isEmpty()) {
            FacesMessage message = new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Validation Error", "Please select a supervisor");
            FacesContext.getCurrentInstance().
                addMessage("form:changeSupervisorTextSearchDropDown", message);
            return null; // Return null to stay on the same page
        }

        // Validate if searchSupervisorText matches the expected format
        if (!searchSupervisorText.
            matches("\\d+ - \\w+ \\w+")) {
            FacesMessage message = new FacesMessage(
                FacesMessage.SEVERITY_ERROR, "Validation Error",
                "Invalid supervisor format. Please select a supervisor from the dropdown.");
            FacesContext.getCurrentInstance().
                addMessage("form:changeSupervisorTextSearchDropDown", message);
            return null; // Return null to stay on the same page
        }

        // Extract supervisorId from the searchSupervisorText
        int supervisorId = extractIdFromDropDownString(searchSupervisorText);

        // Check if supervisorId exists
        boolean supervisorExists = false;
        for (Employee e : employeeEntityManager.getAllActiveEmployees()) {
            if (e.getEmployeeId() == supervisorId) {
                supervisorExists = true;
                break;
            }
        }

        if (supervisorExists) {
            // Assign supervisor
            employeeEntityManager.assignSupervisor(
                supervisorId, employeeToEdit.getEmployeeId());
            searchSupervisorText = "";
            refreshList();
            return "employeeList.xhtml";
        } else {
            // Display error message for invalid supervisor
            FacesMessage message = new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Validation Error", "Invalid Supervisor");
            FacesContext.getCurrentInstance().
                addMessage("form:changeSupervisorTextSearchDropDown", message);
            return null; // Return null to stay on the same page
        }
    }

    /**
     * Adds error message to context if username already exists.
     *
     * @param context  the current context
     * @param bundle   the resource bundle
     * @param username the username to check
     */
    public void checkUsernameAlreadyExists(FacesContext context,
                                           ResourceBundle bundle,
                                           String username) {
        // Get the current component and check if it is the Edit Employee form.
        UIComponent component = UIComponent.getCurrentComponent(context);
        while (component != null && !(component instanceof HtmlForm)) {
            component = component.getParent();
        }
        boolean isEditing = component != null
                && "editEmployee".equals(component.getId());

        FacesMessage message = new FacesMessage(
                bundle.getString("usernameAlreadyExists"));
        message.setSeverity(FacesMessage.SEVERITY_ERROR);

        // Check if the username exists in the
        // database when adding a new employee.
        if (usernameAlreadyExists(username) && !isEditing) {
            context.addMessage("addEmployeeForm:usernameRegisterInputField",
                    message);

            context.validationFailed();
        }

        // Check if the username exists in the database
        // when editing an employee.
        if (usernameAlreadyExists(username, employeeToEdit.getEmployeeId())
                && isEditing) {
            context.addMessage("editEmployee:usernameEditInputField", message);

            context.validationFailed();
        }
    }

    /**
     * Checks if a given username already exists in the employee database.
     *
     * @param inputUsername The username to check.
     * @return true if the username already exists , false otherwise.
     */
    public boolean usernameAlreadyExists(String inputUsername) {
        Employee employee = employeeEntityManager.findByUsername(inputUsername);

        return employee != null;
    }

    /**
     * Checks if a given username already exists in the employee database
     * and is not the employee being edited.
     *
     * @param inputUsername The username to check.
     * @param employeeId    The id of the employee being edited.
     * @return true if the username already exists and is not the employee
     *         being edited, false otherwise.
     */
    public boolean usernameAlreadyExists(String inputUsername, int employeeId) {
        Employee employee = employeeEntityManager.findByUsername(inputUsername);

        return employee != null && employee.getEmployeeId() != employeeId;
    }

    /**
     * Checks if the employee ID is unique for a new employee.
     *
     * @param eid the employee id to check for uniqueness
     * @return true if the employee id is unique, otherwise false
     */
    public boolean checkEmployeeIDUnique(int eid) {
        List<Integer> employeeIDs = new ArrayList<>();
        boolean isUnique = true;
        for (Employee e : employeeEntityManager.getAllActiveEmployees()) {
            employeeIDs.add(e.getEmployeeId());
        }
        for (int id : employeeIDs) {
            if (id == eid) {
                isUnique = false;
                break;
            }
        }
        return isUnique;
    }

    /**
     * Gets employees assigned to a timesheet approver.
     *
     * @param empId as the approver's employee Id that
     *              we want the timesheet approvees of
     * @return the employees assigned to a timesheet approver.
     */
    public List<Employee> getEmployeesAssignedToApprover(int empId) {
        return employeeEntityManager.
            getEmployeesAssignedToApprover(empId);
    }

    /**
     * Gets approvers assigned to a employee.
     *
     * @param empId as the employee Id that
     *              we want the timesheet approvers of
     * @return the employees assigned to a timesheet approver.
     */
    public List<Employee> getApproversAssignedToEmployee(int empId) {
        return employeeEntityManager.
            getApproversAssignedToEmployee(empId);
    }

    /**
     * Gets list of timesheet approvers that are unassigned to a user.
     *
     * @param empnum employee id of the employee whose timesheet
     *               approvers we want to filter
     * @return list of unassigned timesheet approvers for the employee
     */
    public List<Employee> filterUnassignedTimesheetApprovers(int empnum) {
        List<Employee> unassignedTimesheetApprovers = new ArrayList<>();
        List<Employee> allActiveEmployees =
            getAllActiveEmployees();
        List<Employee> assignedTimesheetApprovers =
            getApproversAssignedToEmployee(empnum);

        // Create a set to store employee
        Set<Integer> assignedEmployeeIds = new HashSet<>();
        for (Employee ae : assignedTimesheetApprovers) {
            assignedEmployeeIds.add(ae.getEmployeeId());
        }

        // Iterate over all active employees
        for (Employee e : allActiveEmployees) {
            if (!assignedEmployeeIds.contains(e.getEmployeeId())) {
                unassignedTimesheetApprovers.add(e);
            }
        }

        return unassignedTimesheetApprovers;
    }

    /**
     * Getter for filtered Employee List.
     *
     * @return the filtered employee List
     */
    public List<Employee> getFilteredActiveEmployeeList() {
        return filteredActiveEmployeeList;
    }

    /**
     * Setter for filtered active Employee List.
     *
     * @param filteredActiveEmployeeList the list that we want
     *                                   the filtered list to be
     */
    public void setFilteredActiveEmployeeList(
        List<Employee> filteredActiveEmployeeList) {
        this.filteredActiveEmployeeList = filteredActiveEmployeeList;
    }

    /**
     * Getter for filtered un active Employee List.
     *
     * @return the filtered employee List
     */
    public List<Employee> getFilteredUnActiveEmployeeList() {
        return filteredUnActiveEmployeeList;
    }

    /**
     * Setter for filtered un active Employee List.
     *
     * @param filteredUnActiveEmployeeList the list that we want
     *                                   the filtered list to be
     */
    public void setFilteredUnActiveEmployeeList(
        List<Employee> filteredUnActiveEmployeeList) {
        this.filteredUnActiveEmployeeList = filteredUnActiveEmployeeList;
    }

    /**
     * Filter function used to return whether an
     * employee matches the text in the input box.
     *
     * @param value text for employee to match
     * @param filter Employees that match
     * @param locale locale if we need to specify
     * @return boolean if employee matches the text value
     */
    public boolean globalFilterFunction(Object value,
                                        Object filter, Locale locale) {
        String filterText = (filter == null) ? null
            : filter.toString().trim().toLowerCase();
        if (LangUtils.isBlank(filterText)) {
            return true;
        }

        Employee employee = (Employee) value;

        // Convert employee ID to string for comparison
        String employeeIdString = String.valueOf(employee.getEmployeeId());

        return matchesLabourGradeId(filterText, employee.getLabourGradeId())
            || employeeIdString.contains(filterText)
            || employee.getFirstName().toLowerCase().contains(filterText)
            || employee.getLastName().toLowerCase().contains(filterText)
            || (employee.getFirstName() + " " + employee.getLastName()).
            toLowerCase().contains(filterText)
            || employee.getSupervisor().getFirstName().toLowerCase().
            contains(filterText)
            || employee.getSupervisor().getLastName().toLowerCase().
            contains(filterText)
            || (employee.getSupervisor().getFirstName() + " "
            + employee.getSupervisor().getLastName()).
            toLowerCase().contains(filterText);
    }

    /**
     * Helper function for globalFilterFunction to match the text for
     * labour grade.
     *
     * @param filterText as the text we want to match
     * @param labourGradeId labourGrade id of the employee to match
     * @return boolean if the filterText matches the employee labourGradeId
     */
    public boolean matchesLabourGradeId(String filterText, int labourGradeId) {
        return switch (filterText.toLowerCase()) {
            case "js" -> labourGradeId == JS;
            case "ds" -> labourGradeId == DS;
            case "p1" -> labourGradeId == P1;
            case "p2" -> labourGradeId == P2;
            case "p3" -> labourGradeId == P3;
            case "p4" -> labourGradeId == P4;
            case "p5" -> labourGradeId == P5;
            case "p6" -> labourGradeId == P6;
            default -> false;
        };
    }

    /**
     * Gets the list of subordinates from an employee who isArchived
     * value is false.
     *
     * @param employee as the employee whose subordinates list we want
     * @return the employee's list of subordinates
     */
    public List<Employee> getEmployeeActiveSubordinates(Employee employee) {
        List<Employee> subordinates = employee.getSubordinates();
        if (subordinates == null) {
            return null;
        }
        return subordinates.stream().
            filter(subordinate -> !subordinate.isArchived()).
            collect(Collectors.toList());
    }

}
