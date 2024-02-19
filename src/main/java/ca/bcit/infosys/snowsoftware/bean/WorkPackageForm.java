package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named
@SessionScoped
public class WorkPackageForm implements Serializable {
    private static final long serialVersionUID = 1L;
    private String projectId;
    private int engineerIndex;

    // TODO: change to real data
    private String[] engineers = {"John Smith", "David Smith", "Peter Smith", "Paul Smith", "Patrick Smith"};

    @Inject
    BudgetTable budgetTable;

    @PostConstruct
    public void init() {
        projectId = "";
        engineerIndex = 0;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public int getEngineerIndex() {
        return engineerIndex;
    }

    public void setEngineerIndex(int engineerIndex) {
        this.engineerIndex = engineerIndex;
    }

    public String[] getEngineers() {
        return engineers;
    }

    public void setEngineers(String[] engineers) {
        this.engineers = engineers;
    }

    public String getEngineer() {
        return engineers[engineerIndex];
    }

    public void setEngineer(String engineer) {
        for (int i = 0; i < engineers.length; i++) {
            if (engineers[i].equals(engineer)) {
                engineerIndex = i;
                return;
            }
        }
    }

    public String submit() {
        System.out.println("Project ID: " + projectId);
        System.out.println("Engineer: " + engineers[engineerIndex]);
        for (String engineer : engineers) {
            System.out.println(engineer);
        }
        for (BudgetTableRow row : budgetTable.getRows()) {
            System.out.println(row);
        }
        return "workPackage";
    }

}
