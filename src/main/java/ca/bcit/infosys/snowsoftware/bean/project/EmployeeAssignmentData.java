package ca.bcit.infosys.snowsoftware.bean.project;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

@Named
@RequestScoped
public class EmployeeAssignmentData implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Inject
    private EmployeeEntityManager employeeEntityManager;

    @Inject
    private ProjectData projectData;

    private DualListModel<Employee> employees;

    @PostConstruct
    public void init() {
        //TODO: After supervisee list, change getAllEmployees() to get employee that the
        // current user is supervising over
        List<Employee> employeesSource = employeeEntityManager.getAllEmployees();
        List<Employee> employeesTarget = projectData.getAssignedEmployees();

        Employee projectManager = projectData.getProjectManager();
        employeesSource.remove(projectManager);
        employeesSource.removeAll(employeesTarget);

        employees = new DualListModel<>(employeesSource, employeesTarget);
    }

    public DualListModel<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(DualListModel<Employee> employees) {
        this.employees = employees;
    }

    public void assignEmployees() {
        List<Employee> employeesToAdd = employees.getTarget();
        for (Employee e : employeesToAdd) {
            projectData.assignEmployee(e.getEmployeeId());
        }
    }

//    public void onTransfer(TransferEvent event) {
//        StringBuilder builder = new StringBuilder();
//        for (Object item : event.getItems()) {
//            builder.append(((Country) item).getName()).append("<br />");
//        }
//
//        FacesMessage msg = new FacesMessage();
//        msg.setSeverity(FacesMessage.SEVERITY_INFO);
//        msg.setSummary("Items Transferred");
//        msg.setDetail(builder.toString());
//
//        FacesContext.getCurrentInstance().addMessage(null, msg);
//    }
//
//    public void onSelect(SelectEvent<Country> event) {
//        FacesContext context = FacesContext.getCurrentInstance();
//        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Item Selected", event.getObject().getName()));
//    }
//
//    public void onUnselect(UnselectEvent<Country> event) {
//        FacesContext context = FacesContext.getCurrentInstance();
//        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Item Unselected", event.getObject().getName()));
//    }
//
//    public void onReorder() {
//        FacesContext context = FacesContext.getCurrentInstance();
//        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "List Reordered", null));
//    }
}
