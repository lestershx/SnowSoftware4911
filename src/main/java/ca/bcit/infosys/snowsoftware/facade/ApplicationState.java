package ca.bcit.infosys.snowsoftware.facade;

import ca.bcit.infosys.snowsoftware.employee.EmployeeData;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 * Facade for the Data classes to interact with each other.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Named
@RequestScoped
public class ApplicationState implements Serializable {

    /**
     * The username input.
     */
    private String username;

    /**
     * The password input.
     */
    private String password;

    /**
     * The password input used to confirm the new password.
     */
    private String confirmPassword;

    /**
     * Holds employee data.
     */
    private EmployeeData employeeData;

    /**
     * Provides login functionality.
     */
    private Login login;

    @PostConstruct
    public void init() {
    }

    /**
     * Gets the username.
     * @return the username from the input
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username.
     * @param username the username value to be set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the password.
     * @return the password from the input
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password.
     * @param password the password value to be set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public EmployeeData getEmployeeData() {
        return employeeData;
    }

    public void setEmployeeData(EmployeeData employeeData) {
        this.employeeData = employeeData;
    }

    public Login getLogin() {
        return login;
    }

    public void setLogin(Login login) {
        this.login = login;
    }
}
