package ca.bcit.infosys.snowsoftware.state;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * This class represents the UI state of the application.
 * It is responsible for storing and providing access to the UI state data.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("UiState")
@SessionScoped()
public class UiState implements Serializable {

    /**
     * This variable represents a list of strings that stores messages.
     * Messages are used to communicate information or updates within the application.
     */
    private List<String> message;

    /**
     * Retrieves the list of messages stored in the UI state.
     *
     * @return the list of messages.
     */
    public List<String> getMessage() {
        return message;
    }

    /**
     * Sets the message in the UI state.
     *
     * @param message a list of strings representing the message to be set.
     */
    public void setMessage(List<String> message) {
        this.message = message;
    }
}
