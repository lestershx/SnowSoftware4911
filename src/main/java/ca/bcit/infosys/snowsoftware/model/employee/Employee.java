package ca.bcit.infosys.snowsoftware.model.employee;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 * THIS IS A STUB TEMPLATE.
 */
@Entity
public class Employee {
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    @Id
    public Long getId() {
        return id;
    }
}
