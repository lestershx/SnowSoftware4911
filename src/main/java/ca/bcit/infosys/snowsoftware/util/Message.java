package ca.bcit.infosys.snowsoftware.util;

import jakarta.faces.application.Application;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIViewRoot;
import jakarta.faces.context.FacesContext;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Provides custom messages for validation. Messages are stored
 * in the context until the message is needed by the component.
 *
 * @author Betty Nguyen and Lester Shun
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

    /**
     * Creates new messages used in validation.
     *
     * @param bundleName bundle name
     * @param resourceId resource id
     * @param params object array of params
     * @return a constructed FacesMessage
     */
    public static FacesMessage getMessage(String bundleName, String resourceId,
                                          Object[] params) {
        FacesContext context = FacesContext.getCurrentInstance();
        Application app = context.getApplication();
        String appBundle = app.getMessageBundle();
        Locale locale = getLocale(context);
        ClassLoader loader = getClassLoader();
        String summary = getString(appBundle, bundleName, resourceId,
            locale, loader, params);
        if (summary == null) {
            summary = "???" + resourceId + "???";
        }
        String detail = getString(appBundle, bundleName, resourceId + "_detail",
            locale, loader, params);
        return new FacesMessage(summary, detail);
    }

    /**
     * Retrieves a formatted string message from the specified
     * resource bundles and formats it using the provided parameters.
     *
     * @param bundle1  the base name of the first resource bundle
     * @param bundle2  the base name of the second resource bundle
     * @param resourceId  the key identifying the desired message in the
     *                    resource bundles
     * @param locale  the locale for which to retrieve the message
     * @param loader  the class loader to use to load the resource bundles,
     *                or null to use the default class loader
     * @param params  an array of objects to be used as arguments in the
     *                message formatting
     * @return the formatted string message, or null if no matching message
     *         was found.
     */
    public static String getString(String bundle1, String bundle2,
                                   String resourceId, Locale locale,
                                   ClassLoader loader, Object[] params) {
        String resource = null;
        ResourceBundle bundle;

        if (bundle1 != null) {
            bundle = ResourceBundle.getBundle(bundle1, locale, loader);
            if (bundle != null) {
                try {
                    resource = bundle.getString(resourceId);
                } catch (MissingResourceException ex) {
                }
            }
        }

        if (resource == null) {
            bundle = ResourceBundle.getBundle(bundle2, locale, loader);
            if (bundle != null) {
                try {
                    resource = bundle.getString(resourceId);
                } catch (MissingResourceException ex) {
                }
            }
        }

        if (resource == null) {
            return null;
        }
        if (params == null) {
            return resource;
        }

        MessageFormat formatter = new MessageFormat(resource, locale);
        return formatter.format(params);
    }

    /**
     * Retrieves the locale associated with the current FacesContext.
     * If the locale is not explicitly set at the view root level,
     * the default locale of the application is returned.
     *
     * @param context  the FacesContext object representing the
     *                 current JSF request
     * @return the locale associated with the current request, or the
     *          default locale if not explicitly set.
     */
    public static Locale getLocale(FacesContext context) {
        Locale locale = null;
        UIViewRoot viewRoot = context.getViewRoot();
        if (viewRoot != null) {
            locale = viewRoot.getLocale();
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return locale;
    }

    /**
     * Retrieves the ClassLoader associated with the current thread.
     * If the ClassLoader is not set for the thread,
     * it defaults to the system ClassLoader.
     *
     * @return the ClassLoader associated with the current thread
     */
    public static ClassLoader getClassLoader() {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        if (loader == null) {
            loader = ClassLoader.getSystemClassLoader();
        }
        return loader;
    }
}
