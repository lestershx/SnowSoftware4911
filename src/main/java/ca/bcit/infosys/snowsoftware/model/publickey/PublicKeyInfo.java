package ca.bcit.infosys.snowsoftware.model.publickey;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.enterprise.context.Dependent;
import jakarta.persistence.*;

import java.io.Serial;
import java.time.Instant;

/**
 * Represents a public key and related information stored in the database.
 * @author Amedeo Romano
 * @version 1.0
 */
@Dependent
@Entity
@Table(name = "PublicKeyInfo")
public class PublicKeyInfo {

    /**
     * The serialization version ID for the class.
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Represents the employee ID associated with a public key stored in the database.
     */
    @Id
    @Column(name = "employeeId")
    private int employeeId;

    /**
     * Represents the public key stored in the database.
     */
    @Column(name = "publicKey", nullable = false, columnDefinition = "TEXT")
    private String publicKey;

    /**
     * The timestamp of a record representing when it was created.
     */
    @Column(name = "timestamp", nullable = false)
    private Instant timestamp;

    /**
     * Employee object associated with this PublicKeyInfo object.
     */
    @OneToOne
    @MapsId
    @JoinColumn(name = "employeeId")
    private Employee employee;

    /**
     * Retrieves the Employee object associated with this PublicKeyInfo object.
     *
     * @return the Employee object
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Sets the Employee object associated with this PublicKeyInfo object.
     *
     * @param employee the Employee object to be set
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    /**
     * Retrieves the employee ID associated with a public key stored in the database.
     *
     * @return the employee ID
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets the employee ID associated with a public key stored in the database.
     *
     * @param employeeId the employee ID to be set
     */
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Retrieves the public key stored in the database.
     *
     * @return the public key as a string
     */
    public String getPublicKey() {
        return publicKey;
    }

    /**
     * Sets the public key associated with a PublicKeyInfo object.
     *
     * @param publicKey the public key to be set
     */
    public void setPublicKey(String publicKey) {
        this.publicKey = publicKey;
    }

    /**
     * Retrieves the timestamp of a record representing when it was created.
     *
     * @return the timestamp as an Instant object
     */
    public Instant getTimestamp() {
        return timestamp;
    }

    /**
     * Sets the timestamp of a record representing when it was created.
     *
     * @param timestamp the timestamp to be set
     */
    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }


}
