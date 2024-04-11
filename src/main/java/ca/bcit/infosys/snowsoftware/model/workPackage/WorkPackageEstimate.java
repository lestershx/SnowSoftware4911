package ca.bcit.infosys.snowsoftware.model.workPackage;

import ca.bcit.infosys.snowsoftware.model.budget.PersonDay;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


import java.io.Serializable;
import java.util.Objects;

/**
 * The WorkPackageEstimate class represents the budget assigned to a specific
 * work package.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Entity
@Table(name = "WorkPackageEstimate")
public class WorkPackageEstimate implements Serializable {

    /**
     * The workPackageId variable represents the identifier of a work package.
     */
    @Id
    @Column(name = "workPackageId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String workPackageId;

    /**
     * The workPackage variable represents the work package associated with a
     * WorkPackageEstimate object.
     */
    @OneToOne
    @JoinColumn(name = "workPackageId", referencedColumnName = "workPackageId")
    private WorkPackage workPackage;

    /**
     * The personDayId variable represents the identifier of
     * a personDay assigned to a Work Package.
     */
    @Column(name = "personDayId")
    private int personDayId;

    /**
     * The personDay variable represents the PersonDay associated with a
     * WorkPackageEstimate object.
     */
    @OneToOne
    @JoinColumn(name = "personDayId", referencedColumnName = "personDayId", insertable = false, updatable = false)
    private PersonDay personDay;

    /**
     * Retrieves the identifier of a work package.
     *
     * @return The identifier of the work package.
     */
    public String getWorkPackageId() {
        return workPackageId;
    }

    /**
     * Sets the work package identifier for this WorkPackageEstimate object.
     *
     * @param workPackageId The identifier of the work package.
     */
    public void setWorkPackageId(String workPackageId) {
        this.workPackageId = workPackageId;
    }

    /**
     * Retrieves the work package associated with
     * this WorkPackageEstimate object.
     *
     * @return The work package associated with
     *     this WorkPackageEstimate object.
     */
    public WorkPackage getWorkPackage() {
        return workPackage;
    }

    /**
     * Sets the work package associated with this WorkPackageEstimate object.
     *
     * @param workPackage The work package to be set.
     */
    public void setWorkPackage(WorkPackage workPackage) {
        this.workPackage = workPackage;
    }

    /**
     * Retrieves the identifier of the personDay assigned to a work package.
     *
     * @return The identifier of the personDay assigned to a work package.
     */
    public int getPersonDayId() {
        return personDayId;
    }

    /**
     * Sets the identifier of the personDay assigned to a work package.
     *
     * @param personDayId The identifier of
     *                    the personDay assigned to a work package.
     */
    public void setPersonDayId(int personDayId) {
        this.personDayId = personDayId;
    }

    /**
     * Getter of PersonDay object.
     * @return PersonDay Object
     */
    public PersonDay getPersonDay() {
        return personDay;
    }

    /**
     * Setter of PersonDay object.
     * @param personDay personDay
     */
    public void setPersonDay(PersonDay personDay) {
        this.personDay = personDay;
    }

    /**
     * Compares this WorkPackageEstimate object with
     * another object for equality.
     * Two WorkPackageEstimate objects are considered equal
     * if they have the same personDayId,
     * workPackageId, and workPackage.
     *
     * @param o the object to compare with this WorkPackageEstimate
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkPackageEstimate that = (WorkPackageEstimate) o;
        return personDayId == that.personDayId
                && Objects.equals(workPackageId, that.workPackageId)
                && Objects.equals(workPackage, that.workPackage);
    }

    /**
     * Generates a hash code for this WorkPackageEstimate object.
     * The hash code is based on workPackageId, workPackage, and personDayId.
     *
     * @return a hash code value for this WorkPackageEstimate object
     */
    @Override
    public int hashCode() {
        return Objects.hash(workPackageId, workPackage, personDayId);
    }

    /**
     * Returns a string representation of this WorkPackageEstimate object.
     * The string contains the values of workPackageId,
     * workPackage, and personDayId.
     *
     * @return a string representation of this WorkPackageEstimate object
     */
    @Override
    public String toString() {
        return "WorkPackageEstimate{"
                + "workPackageId='" + workPackageId + '\''
                + ", workPackage=" + workPackage
                + ", personDayId=" + personDayId + '}';
    }
}
