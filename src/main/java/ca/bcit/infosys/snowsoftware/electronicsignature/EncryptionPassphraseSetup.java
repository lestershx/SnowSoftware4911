package ca.bcit.infosys.snowsoftware.electronicsignature;

import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

/**
 * This class represents the setup for an encryption passphrase.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("encryptionPassphraseSetup")
@RequestScoped
public class EncryptionPassphraseSetup {

    @Inject
    private KeyManagementSystem keyManagementSystem;

    @Inject
    private EmployeeData employeeData;

    private static final int PASSWORD_MIN_LENGTH = 12;
    private static final int PASSWORD_MAX_LENGTH = 30;
    private String passphrase;
    private String confirmPassphrase;

    // Getters and setters
    public String getPassphrase() {
        return passphrase;
    }

    public void setPassphrase(String passphrase) {
        this.passphrase = passphrase;
    }

    public String getConfirmPassphrase() {
        return confirmPassphrase;
    }

    public void setConfirmPassphrase(String confirmPassphrase) {
        this.confirmPassphrase = confirmPassphrase;
    }

    public String confirmPassphrase() throws Exception {
        List<String> errors = isValidPassword(passphrase);
        if (!passphrase.equals(confirmPassphrase)) {
            errors.add(FacesContext.getCurrentInstance().getApplication().getResourceBundle(FacesContext.getCurrentInstance(), "messages").getString("passwordMismatch"));
        }

        if (!errors.isEmpty()) {
            // Stay on the same page and display the errors
            errors.forEach(error -> FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", error)));
            return null;
        }

        // Proceed with passphrase confirmation and key generation
        keyManagementSystem.createUserCryptoMaterials(employeeData.getCurrentEmployee(), passphrase);

        return "timesheetList?faces-redirect=true";
    }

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
}
