package ca.bcit.infosys.snowsoftware.bean.employee;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.faces.context.FacesContext;
import jakarta.faces.application.FacesMessage;
import org.mindrot.jbcrypt.BCrypt;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

/**
 * The ChangePassword class is a request-scoped component that allows users
 * to change their passwords.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("ChangePassword")
@RequestScoped
public class NewPasswordData implements Serializable {

    /**
     * The minimum length required for a password.
     */
    static final int PASSWORD_MIN_LENGTH = 12;

    /**
     * Represents the maximum length allowed for a password.
     */
    static final int PASSWORD_MAX_LENGTH = 30;

    /**
     * Handles CRUD functionality for the Employee entity.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * The currentPassword variable represents the current password of an
     * employee.
     */
    private String currentPassword;

    /**
     * The newPassword variable represents the new password for an employee.
     */
    private String newPassword;

    /**
     * The confirmPassword variable represents the confirm password
     * used for changing the password.
     */
    private String confirmPassword;

    /**
     * Confirm that password changed successful.
     */
    private boolean passwordChangedSuccessfully;

    /**
     * Retrieves the current password for the employee.
     *
     * @return The current password.
     */
    public String getCurrentPassword() {
        return currentPassword;
    }

    /**
     * Sets the current password for the employee.
     *
     * @param currentPassword The current password to be set.
     */
    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    /**
     * Retrieves the new password for the employee.
     *
     * @return The new password.
     */
    public String getNewPassword() {
        return newPassword;
    }

    /**
     * Sets the new password for the employee.
     *
     * @param newPassword The new password to be set.
     */
    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    /**
     * Retrieves the confirm password for changing the password.
     *
     * @return The confirm password.
     */
    public String getConfirmPassword() {
        return confirmPassword;
    }

    /**
     * Sets the confirm password for changing password.
     *
     * @param confirmPassword the confirm password to be set.
     */
    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    /**
     * Checks if a password meets the required complexity criteria.
     *
     * @param password The password to validate.
     * @return A list of error messages, if any. An empty list indicates that
     *         the password is valid.
     */
    private List<String> isValidPassword(String password) {
        List<String> errors = new ArrayList<>();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                FacesContext.getCurrentInstance().getViewRoot().getLocale());

        String upperCaseChars = "(.*[A-Z].*)";
        String lowerCaseChars = "(.*[a-z].*)";
        String numbers = "(.*[0-9].*)";
        String specialChars = "(.*[!@#$%].*)";

        if (password.length() < PASSWORD_MIN_LENGTH) {
            errors.add(bundle.getString("passwordMinLengthError"));
        }
        if (password.length() > PASSWORD_MAX_LENGTH) {
            errors.add(bundle.getString("passwordMaxLengthError"));
        }
        if (!password.matches(upperCaseChars)) {
            errors.add(bundle.getString("passwordUppercaseError"));
        }
        if (!password.matches(lowerCaseChars)) {
            errors.add(bundle.getString("passwordLowercaseError"));
        }
        if (!password.matches(numbers)) {
            errors.add(bundle.getString("passwordNumberError"));
        }
        if (!password.matches(specialChars)) {
            errors.add(bundle.getString("passwordSpecialCharacterError"));
        }

        return errors;
    }

    /**
     * Changes the password of the currently logged-in employee.
     * This method validates the current password, the new password, and the
     * password complexity.
     * If any validation fails, error messages are added to the FacesContext.
     * If all validations pass, the password is changed using the
     * employeeData object.
     * If the password change is successful, a success message is added to
     * the FacesContext.
     */
    public void changePassword() {
        FacesContext context = FacesContext.getCurrentInstance();

        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                context.getViewRoot().getLocale());

        Employee currentEmployee = employeeData.getCurrentEmployee();
        if (currentEmployee == null) {
            FacesMessage message = new FacesMessage(bundle.getString(
                    "noEmployeeLoggedIn"));
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            context.addMessage(null, message);
            return;
        }

        if (!BCrypt.checkpw(currentPassword, currentEmployee.getPassword())) {
            FacesMessage message = new FacesMessage(bundle.getString(
                    "currentPasswordIncorrect"));
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            context.addMessage("changePasswordForm:currentPasswordInputField",
                    message);

            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            FacesMessage message = new FacesMessage(bundle.getString(
                    "passwordMismatch"));
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            context.addMessage(
                "changePasswordForm:confirmNewPasswordInputField",
                    message);

            return;
        }

        // Check if the new password is the same as the current password
        if (newPassword.equals(currentPassword)) {
            FacesMessage message = new FacesMessage(bundle.getString(
                    "passwordSameAsCurrent"));
            message.setSeverity(FacesMessage.SEVERITY_ERROR);
            context.addMessage("changePasswordForm:newPasswordInputField",
                    message);

            return;
        }

        List<String> complexityErrors = isValidPassword(newPassword);

        if (!complexityErrors.isEmpty()) {
            for (String errorMessage : complexityErrors) {
                context.addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                errorMessage, null));
            }

            // Return early to prevent the password change attempt
            return;
        }

        boolean success = employeeData.changePassword(newPassword);
        if (success) {
            passwordChangedSuccessfully = true;
            PrimeFaces.current().executeScript(
                "PF('changePasswordDialog').hide()");
            PrimeFaces.current().executeScript(
                "PF('successDialog').show()");
        }
    }



    /**
     * Hides the success dialog when the user clicks on the "OK" button.
     */
    public void hideSuccessDialog() {
        passwordChangedSuccessfully = false;
    }

    /**
     * Sets the status of password change success.
     *
     * @param passwordChangedSuccessfully The status of password change success.
     */
    public void setPasswordChangedSuccessfully(
        boolean passwordChangedSuccessfully) {
        this.passwordChangedSuccessfully = passwordChangedSuccessfully;
    }

    /**
     * Retrieves the status of password change success.
     *
     * @return The status of password change success.
     */
    public boolean isPasswordChangedSuccessfully() {
        return passwordChangedSuccessfully;
    }

}
