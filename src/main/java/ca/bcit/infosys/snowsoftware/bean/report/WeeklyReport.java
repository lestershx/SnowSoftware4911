package ca.bcit.infosys.snowsoftware.bean.report;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

/**
 * WeeklyReport backing bean to perform operations on the weekly report.
 *
 * @author Lester Shun
 * @version 1.0
 */
@Named("WeeklyReport")
@RequestScoped
public class WeeklyReport implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /** The amount of weekly periods the report will generate as an int.*/
    private final int periodCount = 15;

    /** ArrayList of LocalDates representing the periods for the report.*/
    private List<LocalDate> reportPeriods = new ArrayList<LocalDate>();

    /**
     * Initializing method for the WeeklyReport backing bean to generate
     * the report periods.
     */
    @PostConstruct
    public void init() {
        LocalDate currentDate = LocalDate.now();
        LocalDate startDate = currentDate.minusWeeks(periodCount);
        LocalDate endDate = currentDate;

        LocalDate previousFriday = startDate.with(
            TemporalAdjusters.previousOrSame(DayOfWeek.FRIDAY));
        while (previousFriday.isBefore(endDate)) {
            reportPeriods.add(previousFriday);
            previousFriday = previousFriday.plusWeeks(1);
        }
        Collections.reverse(reportPeriods);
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
     * Getter for reportPeriods ArrayList.
     *
     * @return reportPeriods - the ArrayList of report periods.
     */
    public List<LocalDate> getReportPeriods() {
        return this.reportPeriods;
    }
}
