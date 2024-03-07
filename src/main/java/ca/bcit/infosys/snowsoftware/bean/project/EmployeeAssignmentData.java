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

    private DualListModel<Employee> employees;

    @PostConstruct
    public void init() {
        List<Employee> employeesSource = new ArrayList<>();
        List<Employee> employeesTarget = new ArrayList<>();

        employeesSource = employeeEntityManager.getAllEmployees();

        employees = new DualListModel<>(employeesSource, employeesTarget);
    }

    public DualListModel<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(DualListModel<Employee> employees) {
        this.employees = employees;
    }

    public void assignEmployees() {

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
