package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Console;
import java.io.Serial;
import java.io.Serializable;

/**
 * The Login class represents a login session for the user.
 *
 * @author Brandon Chan
 * @version 1.0
 */
@Named
@SessionScoped
public class Login implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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

//    @Inject
//    private EmployeeData employeeData;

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
     * Login function.
     * @return Index
     */
    public String login() {
        System.out.println("Username: " + getUsername() + "\nPassword: " + getPassword());
        if (this.username == null || this.username.isEmpty()) {
            return "failure";
        }

        Employee employee = employeeEntityManager.findByUsername(this.username);
        if (employee != null && employee.getPassword().equals(this.password)) {
            loggedIn = true;
//            employeeData.setCurrentEmployee(temp);
            return "success";
        } else {
            System.out.println("failure");
            return "failure";
        }
    }

    public String loginCheck() {
        if (loggedIn) {
            return "login";
        } else {
            return "failure";
        }
    }

    public String logout() {
//        employeeData.setCurrentEmployee(null);
        loggedIn = false;
        return "success";
    }
}
