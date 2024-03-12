package ca.bcit.infosys.snowsoftware.model.employee;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

@FacesConverter("employeeConverter")
public class EmployeeConverter implements Converter<Employee> {
    @Inject
    private EmployeeEntityManager employeeEntityManager; // Assuming you have an EmployeeService to retrieve Employee objects

    @Override
    public Employee getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        try {
            int employeeId = Integer.parseInt(value);
            return employeeEntityManager.find(employeeId); // Assuming you have a method to retrieve Employee by ID
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid employee ID: " + value, e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Employee value) {
        if (value == null) {
            return "";
        }
        return String.valueOf(value.getEmployeeId());
    }
}
