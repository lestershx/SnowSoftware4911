package ca.bcit.infosys.snowsoftware.bean.employee;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.electronicsignature.KeyManagementSystem;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.util.Message;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpSession;
import org.mindrot.jbcrypt.BCrypt;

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
public class LoginData implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * An injected instance of the EmployeeEntityManager to query the database.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    /**
     * This class is responsible for managing cryptographic keys and related
     * operations.
     */
    @Inject private KeyManagementSystem keyManagementSystem;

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
     *
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Setter for the username.
     *
     * @param username to be set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Getter for the password.
     *
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Setter for the password.
     *
     * @param password to be set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Checks if a user is currently logged in.
     *
     * @return true if the user is logged in, false otherwise
     */
    public boolean isLoggedIn() {
        return loggedIn;
    }

    /**
     * Sets the logged in status for the user.
     *
     * @param loggedIn The new logged in status for the user.
     */
    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    /**
     * Takes username and password entered in frontend, and verifies with
     * records in the database.
     *
     * @return String for navigation in the frontend
     */
    public String login() throws Exception {
        if (this.username.isBlank()) {
            return null;
        }
        Employee employee = employeeEntityManager.findByUsername(this.username);
        if (employee != null
                && BCrypt.checkpw(this.password, employee.getPassword())
        ) {
            if (employee.isArchived()) {
                Message.getMessage("loginForm",
                    "messages", "loginError", null);
                return null;
            }
            loggedIn = true;
            employeeData.setCurrentEmployee(employee);

            // Key pair generation
            // If the encrypted private key is null, it has never been
            // generated before
            if (loggedIn && employee.getEncryptedPrivateKey() == null) {
                // TODO:
                // Prompt user to enter a passphrase to generate a key pair
                // Do not let the user access the system until they have done so

                // HARDCODED PASSPHRASE FOR TESTING PURPOSES
//                keyManagementSystem.createUserCryptoMaterials(employee,
//                        "password");

                System.out.println("Passphrase not yet set... redirecting to passphrase setup page.");

                return "confirmPassphrase?faces-redirect=true";
            }

            return "success";
        } else {
            Message.getMessage("loginForm",
                    "messages", "loginError", null);
            return null;
        }
    }

    /**
     * Checks is a user is logged in for access to restricted pages.
     *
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
     *
     * @return String for navigation in the frontend
     */
    public String logout() {
        employeeData.setCurrentEmployee(null);
        employeeData.clearActiveEmployeeList();
        employeeData.clearUnActiveEmployeeList();
        loggedIn = false;
        HttpSession session = (HttpSession) FacesContext.
                getCurrentInstance().
                getExternalContext().
                getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "login";
    }
}
