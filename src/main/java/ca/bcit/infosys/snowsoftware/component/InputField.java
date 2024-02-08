package ca.bcit.infosys.snowsoftware.component;

import java.io.Serializable;

/**
 * Represents a reusable input field component.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
public class InputField implements Serializable {

    /**
     * The id of the input field.
     */
    private String id;

    /**
     * The label of the input field.
     */
    private String label;

    /**
     * The value of the input field.
     */
    private String value;

    /**
     * States whether the input field is required.
     */
    private boolean required;

    /**
     * The type of the input field.
     */
    private String type;

    /**
     * Constructor that initializes the input field properties.
     * @param id the id
     * @param label the label
     * @param value the value
     * @param required whether it is required
     */
    public InputField(String id, String label, String value, boolean required, String type) {
        this.id = id;
        this.label = label;
        this.value = value;
        this.required = required;
        this.type = type;
    }

    /**
     * Gets the id.
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id.
     * @param id the new id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the label.
     * @return the label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label.
     * @param label the new label
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Gets the value.
     * @return the value
     */
    public String getValue() {
        return value;
    }

    /**
     * Sets the value.
     * @param value the new value
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Gets if it is required.
     * @return true if required, else false
     */
    public boolean isRequired() {
        return required;
    }

    /**
     * Sets the new required value.
     * @param required true if required, else false
     */
    public void setRequired(boolean required) {
        this.required = required;
    }

    /**
     * Gets the type.
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type.
     * @param type the new type
     */
    public void setType(String type) {
        this.type = type;
    }
}
