package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.component.InputField;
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
@Named
@SessionScoped
public class LoginBean implements Serializable {

    /**
     * List of input fields for the form.
     */
    private List<InputField> inputFields;

    /**
     * Instantiates the required input fields for the login form.
     */
    @PostConstruct
    public void init() {
        inputFields = new ArrayList<>();
        inputFields.add(new InputField("usernameLoginInputField", "Username", "",
            true, "text"));
        inputFields.add(new InputField("passwordLoginInputField", "Password", "",
            true, "password"));
    }

    /**
     * Gets the input fields for the form.
     *
     * @return the list of input fields required for the form
     */
    public List<InputField> getInputFields() {
        return inputFields;
    }

    /**
     * Sets the input fields for the form.
     *
     * @param inputFields the list of input fields
     */
    public void setInputFields(List<InputField> inputFields) {
        this.inputFields = inputFields;
    }

    /**
     * Handles the login form and authenticates the user.
     *
     * @return page redirection if successful login, else renders error messages
     */
    public String login() {
        FacesContext context = FacesContext.getCurrentInstance();
        // retrieves request parameters from the external context and stores as key value pairs
        Map<String, String> params = context.getExternalContext().getRequestParameterMap();

        /* iterates through all the input fields and for each, retrieves the input values
         * entered by the user in the login form. The input field is identified by the id
         * of the form and the id of the input field. The input field value is updated with
         * the value taken from input value in the login form.
         */
        for (InputField inputField : inputFields) {
            String clientId = "loginForm:" + inputField.getId();
            String value = params.get(clientId);
            inputField.setValue(value);
            // this print method can be removed after
            System.out.println(inputField.getLabel() + ": " + inputField.getValue());
        }

        // TODO: need to add login authentication logic?
        // TODO: add page redirection
        return null;
    }
}
