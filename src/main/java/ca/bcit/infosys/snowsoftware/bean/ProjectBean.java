package ca.bcit.infosys.snowsoftware.bean;

import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.project.Project;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@Named
@RequestScoped
public class ProjectBean implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private int projectId;

    private String projectName;

    private String description;

    private LocalDate createdDate;

    private BigDecimal projectBudget;

    private Project.ProjectStatus projectStatus;

    private static final Map<String, Project.ProjectStatus> projectStatusItems;

    static {
        projectStatusItems = new LinkedHashMap<String, Project.ProjectStatus>();
        projectStatusItems.put("Open", Project.ProjectStatus.OPEN);
        projectStatusItems.put("Closed", Project.ProjectStatus.CLOSED);
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate date) {
        this.createdDate = date;
    }

    public BigDecimal getProjectBudget() {
        return projectBudget;
    }

    public void setProjectBudget(BigDecimal projectBudget) {
        this.projectBudget = projectBudget;
    }

    public Project.ProjectStatus getProjectStatus() {
        return projectStatus;
    }

    public void setProjectStatus(Project.ProjectStatus projectStatus) {
        this.projectStatus = projectStatus;
    }

    public Map<String, Project.ProjectStatus> getProjectStatusItems() {
        return projectStatusItems;
    }
}
