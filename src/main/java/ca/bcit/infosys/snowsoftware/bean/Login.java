package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.util.Message;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;


/**
 * The Login class represents a login session for the user.
 *
 * @author Brandon Chan and Lester Shun
 * @version 1.0
 */
@Named("Login")
@SessionScoped
public class Login implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * An injected instance of the EmployeeEntityManager to query the databae.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;
    
    /**
     * Represents the username inputted in the login page from the frontend.
     */
    private String username;

    /**
     * Represents the password inputted in the login page from the frontend.
     */
    private String password;

    /**
     * An instance of the EmployeeData class used to hold Employee state for
     * the frontend.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * Represents status of the user, logged in or not.
     */
    private boolean loggedIn;

    /**
     * Getter for the username.
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Setter for the username.
     * @param username to be set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Getter for the password.
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Setter for the password.
     * @param password to be set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Takes username and password entered in frontend, and verifies with
     * records in the database.
     * @return String for navigation in the frontend
     */
    public String login() {
        if (this.username.isBlank()) {
            return null;
        }
        Employee employee = employeeEntityManager.findByUsername(this.username);
        if (employee != null && employee.getPassword().equals(this.password)) {
            loggedIn = true;
            employeeData.setCurrentEmployee(employee);
            return "success";
        } else {
            Message.getMessage("loginForm",
                "messages", "loginError", null);
            return null;
        }
    }

    /**
     * Checks is a user is logged in for access to restricted pages.
     * @return String for navigation in the frontend
     */
    public String loginCheck() {
        if (loggedIn) {
            return "login";
        } else {
            return "failure";
        }
    }

    /**
     * Logs out the user.
     * @return String for navigation in the frontend
     */
    public String logout() {
        employeeData.setCurrentEmployee(null);
        loggedIn = false;
        //TODO: possibly destroy session bean instance here
        return "login";
    }
    
    /**
     * Determines if the currently logged in user is an HR role.
     * @return boolean
     */
    public Boolean isHR() {
        if (loggedIn && employeeData.getCurrentEmployee() != null) {
    	    return employeeData.getCurrentEmployee().isHumanResource();
    	}
    	return false;
    }
    
    /**
     * Determines if the currently logged in user is a systems admin role.
     * @return boolean
     */
    public Boolean isSA() {
        if (loggedIn && employeeData.getCurrentEmployee() != null) {
    	    return employeeData.getCurrentEmployee().isSystemAdmin();
    	}
    	return false;
    }
}
