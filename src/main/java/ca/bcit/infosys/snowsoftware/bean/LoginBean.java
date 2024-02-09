package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Handles the login process and authenticates the user.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
@Named("login")
@SessionScoped
public class LoginBean implements Serializable {

    /**
     * The username input.
     */
    private String username;

    /**
     * The password input.
     */
    private String password;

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

    /**
     * Handles the login form and authenticates the user.
     *
     * @return page redirection if successful login, else renders error messages
     */
    public String login() {
        System.out.println("Username: " + getUsername() + "\nPassword: "  + getPassword());
        // TODO: need to add login authentication logic
        // TODO: add page redirection
        return null;
    }
}
