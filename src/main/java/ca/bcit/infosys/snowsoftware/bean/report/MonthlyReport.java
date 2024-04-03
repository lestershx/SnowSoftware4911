package ca.bcit.infosys.snowsoftware.bean.report;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * MonthlyReport backing bean to perform operations on the monthly report.
 *
 * @author Anh Nguyen
 * @version 1.0
 */
@Named("MonthlyReport")
@RequestScoped
public class MonthlyReport implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  /**
   * The amount of monthly periods the report will generate as an int.
   */
  private final int periodCount = 15;

  /**
   * ArrayList of LocalDates representing the periods for the report.
   */
  private List<LocalDate> reportPeriods = new ArrayList<>();
  /**
   * Date time format
   */
  private DateTimeFormatter dateFormatter;

  /**
   * Initializing method for the MonthlyReport backing bean to generate
   * the report periods.
   */
  @PostConstruct
  public void init() {
    dateFormatter = DateTimeFormatter.ofPattern("MM/yyyy");
    LocalDate currentDate = LocalDate.now();
    LocalDate startDate = currentDate.minusMonths(periodCount);
    LocalDate endDate = currentDate;

    LocalDate lastFridayOfMonth = startDate.with(TemporalAdjusters.lastInMonth(DayOfWeek.FRIDAY));
    while (lastFridayOfMonth.isBefore(endDate) || lastFridayOfMonth.isEqual(endDate)) {
      reportPeriods.add(lastFridayOfMonth);
      lastFridayOfMonth = lastFridayOfMonth.plusMonths(1).with(TemporalAdjusters.lastInMonth(DayOfWeek.FRIDAY));
    }
    Collections.reverse(reportPeriods);
  }

  /**
   * Getter for reportPeriods ArrayList.
   *
   * @return reportPeriods - the ArrayList of report periods.
   */
  public List<LocalDate> getReportPeriods() {
    return this.reportPeriods;
  }

  /**
   * Setter for reportPeriods ArrayList.
   *
   * @param reportPeriods ArrayList of LocalDates
   */
  public void setReportPeriods(List<LocalDate> reportPeriods) {
    this.reportPeriods = reportPeriods;
  }

  /**
   * Formats the given LocalDate period into a string representation.
   *
   * @param period the LocalDate period to format
   * @return the formatted string representation of the period
   */
  public String formatPeriod(LocalDate period) {
    return dateFormatter.format(period);
  }
}
