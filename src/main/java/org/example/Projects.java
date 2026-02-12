package org.example;
import java.util.List;
public class Projects {

    String project_id;
    public String project_name;
    public List<String> individuals;
    List<Tasks> tasks;
    public Projects(String project_id,
                    String project_name,
                    List<String> individuals,
                    List<Tasks> tasks) {
        this.project_id = project_id;
        this.project_name = project_name;
        this.individuals = individuals;
        this.tasks = tasks;
    }
}
