package ca.bcit.infosys.snowsoftware.model.project;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "WorkPackageEmployee")
@IdClass(WorkPackageEmployeeId.class)
public class WorkPackageEmployee implements Serializable {

    @Id
    @Column(name = "workPackageId")
    private String workPackageId;

    @Id
    @Column(name = "employeeId")
    private int employeeId;

    @Column(name = "associatedType")
    private String associatedType;

    @ManyToOne
    @JoinColumn(name = "workPackageId", insertable = false, updatable = false)
    private WorkPackage workPackage;

    @ManyToOne
    @JoinColumn(name = "employeeId", insertable = false, updatable = false)
    private Employee employee;

    public String getWorkPackageId() {
        return workPackageId;
    }

    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getAssociatedType() {
        return associatedType;
    }

    public void setAssociatedType(String associatedType) {
        this.associatedType = associatedType;
    }

    public WorkPackage getWorkPackage() {
        return workPackage;
    }

    public void setWorkPackage(WorkPackage workPackage) {
        this.workPackage = workPackage;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}

class WorkPackageEmployeeId implements Serializable {
    private String workPackageId;
    private int employeeId;

    public String getWorkPackageId() {
        return workPackageId;
    }

    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WorkPackageEmployeeId that = (WorkPackageEmployeeId) o;
        return employeeId == that.employeeId && Objects.equals(workPackageId, that.workPackageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(workPackageId, employeeId);
    }
}
