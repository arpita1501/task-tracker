package org.example;
import java.util.List;
public class Programs {
    String program_id;
    public String program_name;
    public List<Projects> projects;
    public Programs(String program_id,
                    String program_name,
                    List<Projects> projects) {
        this.program_id = program_id;
        this.program_name = program_name;
        this.projects = projects;
    }
}
