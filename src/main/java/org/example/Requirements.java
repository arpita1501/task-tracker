package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class Requirements {

    // 1)

    public static List<Programs> ProgramsByIndividual(
            List<Programs> programs,
            String individual) {

        return programs.stream()
                .filter(program ->
                        program.projects.stream()
                                .anyMatch(project ->
                                        project.individuals.contains(individual)))
                .collect(Collectors.toList());
    }

    // 2)

    public static List<Projects> ProjectsByIndividual(
            List<Programs> programs,
            String individual) {
        List<Projects> result = new ArrayList<>();
        for (Programs program : programs) {
            for (Projects project : program.projects) {
                if (project.individuals.contains(individual)) {
                    result.add(project);
                }
            }
        }
        return result;
    }

    // 3)

    public static int PendingTasksCount(
            List<Programs> programs, String user) {
        int count = 0;
        for (Programs program : programs) {
            for (Projects project : program.projects) {
                for (Tasks task : project.tasks) {
                    if (task.assigned_to.equals(user)
                            && task.status.equalsIgnoreCase("pending")) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    // 4)

    public static int PendingTasksUserAndProgram(
            List<Programs> programs,
            String user,
            String programName) {
        int count = 0;
        for (Programs program : programs) {
            if (program.program_name.equals(programName)) {
                for (Projects project : program.projects) {
                    for (Tasks task : project.tasks) {
                        if (task.assigned_to.equals(user)
                                && task.status.equalsIgnoreCase("pending")) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

    // 5)

    public static int PendingTasksByProject(
            List<Programs> programs,
            String projectName) {
        int count = 0;
        for (Programs program : programs) {
            for (Projects project : program.projects) {
                if (project.project_name.equals(projectName)) {
                    for (Tasks task : project.tasks) {
                        if (task.status.equalsIgnoreCase("pending")) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

    // 6)
    public static String FindProgramForProject(
            List<Programs> programs,
            String projectName) {
        for (Programs program : programs) {
            for (Projects project : program.projects) {
                if (project.project_name.equals(projectName)) {
                    return program.program_name;
                }
            }
        }
        return "Project not found";
    }
}
