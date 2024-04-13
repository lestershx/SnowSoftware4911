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
    /**
     * The minimum length required for a passphrase.
     */
    private static final int PASSHPHRASE_MIN_LENGTH = 12;

    /**
     * The maximum length allowed for a passphrase.
     */
    private static final int PASSPHRASE_MAX_LENGTH = 30;

    /**
     * Represents a key management system used for managing encryption
     * passphrases.
     */
    @Inject
    private KeyManagementSystem keyManagementSystem;

    /**
     * Represents the employee data used for getting the current employee.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * The passphrase entered by the user.
     */
    private String passphrase;

    /**
     * The passphrase entered by the user to confirm the passphrase.
     */
    private String confirmPassphrase;

    /**
     * Retrieves the passphrase used for encryption.
     *
     * @return The passphrase for encryption.
     */
    public String getPassphrase() {
        return passphrase;
    }

    /**
     * Sets the passphrase used for encryption.
     *
     * @param passphrase The new passphrase to set.
     */
    public void setPassphrase(String passphrase) {
        this.passphrase = passphrase;
    }

    /**
     * Retrieves the confirm passphrase.
     *
     * @return The confirm passphrase.
     */
    public String getConfirmPassphrase() {
        return confirmPassphrase;
    }

    /**
     * Sets the confirm passphrase for encryption.
     *
     * @param confirmPassphrase The confirm passphrase to set.
     */
    public void setConfirmPassphrase(String confirmPassphrase) {
        this.confirmPassphrase = confirmPassphrase;
    }

    /**
     * Confirms the passphrase for encryption and performs key generation if
     * the passphrase is valid.
     *
     * @return The redirect page if the passphrase is confirmed successfully.
     * @throws Exception if an error occurs during the process.
     */
    public String confirmPassphrase() throws Exception {
        List<String> errors = isValidPassphrase(passphrase);

        // Retrieve the resource bundle using ResourceBundle.getBundle()
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                FacesContext.getCurrentInstance().getViewRoot().getLocale());

        if (!passphrase.equals(confirmPassphrase)) {
            String errorMessage = bundle.getString("passphraseMismatch");
            errors.add(errorMessage);
        }

        if (!errors.isEmpty()) {
            // Stay on the same page and display the errors
            for (String error : errors) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "Error", error));
            }
            return null;
        }

        // Proceed with passphrase confirmation and key generation
        keyManagementSystem.createUserCryptoMaterials(
            employeeData.getCurrentEmployee(), passphrase);

        return "timesheetList?faces-redirect=true";
    }

    /**
     * Determines if a given passphrase is valid.
     *
     * @param enteredPassphrase The passphrase string to be validated.
     * @return A list of error messages indicating the invalid conditions
     *      found in the passphrase.
     */
    private List<String> isValidPassphrase(String enteredPassphrase) {
        List<String> errors = new ArrayList<>();
        ResourceBundle bundle = ResourceBundle.getBundle("messages",
                FacesContext.getCurrentInstance().getViewRoot().getLocale());

        String upperCaseChars = "(.*[A-Z].*)";
        String lowerCaseChars = "(.*[a-z].*)";
        String numbers = "(.*[0-9].*)";
        String specialChars = "(.*[!@#$%].*)";

        if (enteredPassphrase.length() < PASSHPHRASE_MIN_LENGTH) {
            errors.add(bundle.getString("passphraseMinLengthError"));
        }
        if (enteredPassphrase.length() > PASSPHRASE_MAX_LENGTH) {
            errors.add(bundle.getString("passphraseMaxLengthError"));
        }
        if (!enteredPassphrase.matches(upperCaseChars)) {
            errors.add(bundle.getString("passphraseUppercaseError"));
        }
        if (!enteredPassphrase.matches(lowerCaseChars)) {
            errors.add(bundle.getString("passphraseLowercaseError"));
        }
        if (!enteredPassphrase.matches(numbers)) {
            errors.add(bundle.getString("passphraseNumberError"));
        }
        if (!enteredPassphrase.matches(specialChars)) {
            errors.add(bundle.getString("passphraseSpecialCharacterError"));
        }

        return errors;
    }
}
