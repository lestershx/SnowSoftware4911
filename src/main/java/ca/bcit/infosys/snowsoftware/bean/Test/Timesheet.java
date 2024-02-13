package ca.bcit.infosys.snowsoftware.bean.Test;

import java.io.Serializable;

public class Timesheet implements Serializable {
    private String project;
    private String workPackage;
    private double totalHours;
    private double sat;
    private double sun;
    private double mon;
    private double tues;
    private double wen;
    private double thur;
    private double fri;
    private String notes;

    // Default constructor
    public Timesheet() {
    }

    // Constructor with parameters
    public Timesheet(String project, String workPackage, double totalHours, double sat, double sun, double mon,
            double tues, double wen, double thur, double fri, String notes) {
        this.project = project;
        this.workPackage = workPackage;
        this.totalHours = totalHours;
        this.sat = sat;
        this.sun = sun;
        this.mon = mon;
        this.tues = tues;
        this.wen = wen;
        this.thur = thur;
        this.fri = fri;
        this.notes = notes;
    }

    // Getters and setters
    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public String getWorkPackage() {
        return workPackage;
    }

    public void setWorkPackage(String workPackage) {
        this.workPackage = workPackage;
    }

    public double getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(double totalHours) {
        this.totalHours = totalHours;
    }

    public double getSat() {
        return sat;
    }

    public void setSat(double sat) {
        this.sat = sat;
    }

    public double getSun() {
        return sun;
    }

    public void setSun(double sun) {
        this.sun = sun;
    }

    public double getMon() {
        return mon;
    }

    public void setMon(double mon) {
        this.mon = mon;
    }

    public double getTues() {
        return tues;
    }

    public void setTues(double tues) {
        this.tues = tues;
    }

    public double getWen() {
        return wen;
    }

    public void setWen(double wen) {
        this.wen = wen;
    }

    public double getThur() {
        return thur;
    }

    public void setThu(double thur) {
        this.thur = thur;
    }

    public double getFri() {
        return fri;
    }

    public void setFri(double fri) {
        this.fri = fri;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

}
