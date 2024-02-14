package ca.bcit.infosys.snowsoftware.util;

import jakarta.faces.application.Application;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;

import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Provides custom messages for validation. Messages are stored
 * in the context until the message is needed by the component.
 *
 * @author Betty Nguyen
 * @version 1.0
 */
public class Message {

    /**
     * New message for component.
     *
     * @param component  component
     * @param bundleName bundle name
     * @param resourceId resource id
     * @param params     object array of params
     */
    public static void getMessage(String component, String bundleName,
                                  String resourceId, Object[] params) {
        FacesContext context = FacesContext.getCurrentInstance();
        Application app = context.getApplication();
        String appBundle = app.getMessageBundle();
        String summary = getString(component, appBundle, bundleName,
            resourceId, params);
        if (summary == null) {
            summary = "???" + resourceId + "???";
        }
        String detail = getString(component, appBundle, bundleName,
            resourceId + "_detail", params);
        UIComponent messageComponent = context.getViewRoot().
            findComponent(component);
        // creates new error message to display in the front-end
        FacesMessage errorMessage = new FacesMessage(
            FacesMessage.SEVERITY_ERROR, summary, detail);
        context.addMessage(messageComponent.getClientId(context), errorMessage);
    }

    /**
     * Formats date string.
     *
     * @param component  component
     * @param bundle1    first bundle
     * @param bundle2    second bundle
     * @param resourceId resource id
     * @param params     object array of params
     * @return           message format with date time
     */
    public static String getString(String component, String bundle1,
                                   String bundle2, String resourceId,
                                   Object[] params) {
        if (component == null) {
            return null;
        }
        String resource = null;
        ResourceBundle bundle;

        if (bundle1 != null) {
            bundle = ResourceBundle.getBundle(bundle1);
            if (bundle != null) {
                try {
                    resource = bundle.getString(resourceId);
                } catch (MissingResourceException ex) {
                    // do nothing
                }
            }
        }

        if (resource == null) {
            bundle = ResourceBundle.getBundle(bundle2);
            if (bundle != null) {
                try {
                    resource = bundle.getString(resourceId);
                } catch (MissingResourceException ex) {
                    // do nothing
                }
            }
        }

        if (resource == null) {
            return null;
        }
        if (params == null) {
            return resource;
        }
        MessageFormat formatter = new MessageFormat(resource);
        return formatter.format(params);
    }
}
