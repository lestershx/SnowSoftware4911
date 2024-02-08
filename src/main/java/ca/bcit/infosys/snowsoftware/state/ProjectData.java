package ca.bcit.infosys.snowsoftware.state;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("ProjectData")
@SessionScoped
public class ProjectData {
   @Inject
   private ProjectEntityManager projectEntityManager;

   private Project currentProject;

   private List<Project> projectList;

   private Project newProject;

   public String addProject(Project project) {

   }

   public String editProject(Project project) {

   }

   public String deleteProject(int projectId) {

   }

   public String save() {

   }

   public String editBudget(Budget budget) {

   }
}
