package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * The Login class represents a login session for the user.
 */
@ApplicationScoped
public class Login {
    private EmployeeEntityManager employeeEntityManager;

    public String login() {
        return "Success";
    }

    public String loginCheck() {
        return "login";
    }

    public String logout() {
        return "success";
    }
}
