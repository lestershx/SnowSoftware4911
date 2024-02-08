package ca.bcit.infosys.snowsoftware.models;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.util.List;

@Named("UiState")
@SessionScoped()
public class UiState {
    private List<String> message;

    public List<String> getMessage() {
        return message;
    }

    public void setMessage(List<String> message) {
        this.message = message;
    }
}
