package ca.bcit.infosys.snowsoftware.model.timesheet;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 * THIS IS A STUB TEMPLATE.
 */
@Entity
public class TimesheetRow {
    private Long id;

    public TimesheetRow(Timesheet timesheet) {
    }

    public TimesheetRow() {

    }

    public void setId(Long id) {
        this.id = id;
    }

    @Id
    public Long getId() {
        return id;
    }
}
