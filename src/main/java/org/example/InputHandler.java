package org.example;

import org.example.exceptions.InvalidAssigneeException;
import java.util.*;

public class InputHandler {

    public static List<Programs> takeInput(){
        System.out.println("\n======WELCOME TO MY TASK TRACKER PROJECT========\n");
        Scanner sc = new Scanner(System.in);
        List<Programs> programs = new ArrayList<>();
        Set<String> projectNames = new HashSet<>(); //one project belongs to one program only
        System.out.println("Enter the number of programs: ");
        int ProgramCount = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < ProgramCount; i++) {
            System.out.println("Enter the id of the program: ");
            String ProgramId = sc.nextLine();
            System.out.println("Enter the name of the program: ");
            String ProgramName = sc.nextLine();
            System.out.println("Number of projects: ");
            int ProjectCount = sc.nextInt();
            sc.nextLine();

            List<Projects> projects = new ArrayList<>();
            for (int j = 0; j < ProjectCount; j++) {
                System.out.println("Enter the ID of the project: ");
                String ProjectId = sc.nextLine();
                System.out.println("Enter the name of the project: ");
                String ProjectName = sc.nextLine();
                if (projectNames.contains(ProjectName)) { //duplicate check
                    throw new RuntimeException(
                            "Project already assigned to another program!"
                    );
                }
                projectNames.add(ProjectName);

                System.out.println("Enter the number of individuals in the project: ");
                int IndividualCount = sc.nextInt();
                sc.nextLine();

                List<String> individuals = new ArrayList<>();
                for (int k = 0; k < IndividualCount; k++) {
                    System.out.print("Enter individuals name: ");
                    individuals.add(sc.nextLine());
                }

                System.out.print("Enter the number of tasks: ");
                int TaskCount = sc.nextInt();
                sc.nextLine();
                List<Tasks> tasks = new ArrayList<>();
                for (int t = 0; t < TaskCount; t++) {
                    System.out.print("Enter the ID of the task: ");
                    String tid = sc.nextLine();
                    System.out.print("Name of the person this task is assigned to: ");
                    String assigned = sc.nextLine();
                    if (!individuals.contains(assigned)) {
                        throw new InvalidAssigneeException(
                                "Invalid assignee: " + assigned +
                                        " is not enrolled in this project!"
                        );
                    }

                    System.out.print("Status: ");
                    String status = sc.nextLine();
                    tasks.add(new Tasks(tid, assigned, status));
                }
                projects.add(new Projects(ProjectId, ProjectName, individuals, tasks)
                );
            }
            programs.add(new Programs(ProgramId, ProgramName, projects)
            );
        }
        return programs;
    }
}
