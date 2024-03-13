package ca.bcit.infosys.snowsoftware.model.employee;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;

/**
 * EmployeeConverter is used to convert String to/from Employee
 * object for PickList.
 *
 * @author Lester Shun
 * @version 1.0
 */
@Named
@RequestScoped
public class EmployeeConverter implements Converter, Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** Injected EmployeeEntityManager to look up the Employee.*/
    @Inject
    private EmployeeEntityManager employeeEntityManager;

    @Override
    public Employee getAsObject(FacesContext context,
                                UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        try {
            int employeeId = Integer.parseInt(value);
            return employeeEntityManager.find(employeeId);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid employee ID: "
                + value, e);
        }
    }

    @Override
    public String getAsString(FacesContext context,
                              UIComponent component, Object value) {
        if (value == null) {
            return "";
        }
        return String.valueOf(((Employee) value).getEmployeeId());
    }
}
