package ca.bcit.infosys.snowsoftware.model.employee;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "TimesheetApproverEmployee")
public class TimesheetApproverEmployee implements Serializable {
    @EmbeddedId
    private TimesheetApproverEmployeeId compositeId;

    @ManyToOne
    @JoinColumn(name = "timesheetApproverEmployeeId", insertable = false, updatable = false)
    private Employee approver;

    @ManyToOne
    @JoinColumn(name = "employeeId", insertable = false, updatable = false)
    private Employee employee;

    public TimesheetApproverEmployee() {

    }

    public TimesheetApproverEmployee(TimesheetApproverEmployeeId compKey) {
        compositeId = compKey;
    }

    public int getTimesheetApproverEmployeeId() {
        return compositeId.getTimesheetApproverEmployeeId();
    }

    public void setTimesheetApproverEmployeeId(int timesheetApproverEmployeeId) {
        compositeId.setTimesheetApproverEmployeeId(timesheetApproverEmployeeId);
    }

    public int getEmployeeId() {
        return compositeId.getEmployeeId();
    }

    public void setEmployeeId(int timesheetApproverEmployeeId) {
        compositeId.setEmployeeId(timesheetApproverEmployeeId);
    }

    public Employee getApprover() {
        return approver;
    }

    public void setApprover(Employee approver) {
        this.approver = approver;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
