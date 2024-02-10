package ca.bcit.infosys.snowsoftware.timesheetrow;

import ca.bcit.infosys.snowsoftware.timesheet.Timesheet;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


import java.io.Serializable;

/**
 * A class representing a single row of a Timesheet.
 *
 * @author Stanley Chow
 * @version 1.0
 *
 */
@Dependent
@Entity
@Table(name = "TimesheetRow")
public class TimesheetRow implements Serializable {

    /**
     * Timesheet that the row belongs to.
     */
    @MapsId("timesheetId")
    @ManyToOne
    @JoinColumn(name = "timesheetID", updatable = false, insertable = false)
    private Timesheet timesheet;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "timesheetRowId")
    private int timesheetRowId;


}
