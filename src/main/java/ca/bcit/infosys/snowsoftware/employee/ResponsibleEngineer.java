package ca.bcit.infosys.snowsoftware.employee;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * This class represents a Responsible Engineer in the Snow Software
 * Solutions enterprise system.
 * It inherits from the Employee class.
 *
 * @author Brandon Chan
 * @version 1.0
 */
@Entity
@DiscriminatorValue("ResponsibleEngineer")
public class ResponsibleEngineer extends Employee {
}
