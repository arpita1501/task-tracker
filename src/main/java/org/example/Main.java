import java.util.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

import org.example.*;
import org.example.exceptions.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        List<Programs> programs = null;

        try {
            System.out.println("1. Create new file");
            System.out.println("2. Load existing file");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                programs = InputHandler.takeInput();
                String json = gson.toJson(programs);
                System.out.print("Enter filename to save: ");
                String filename = sc.nextLine();
                FileManager.save(filename, json);
                System.out.println("File saved successfully!");

            }
            else if (choice == 2) {
                System.out.print("Enter existing filename: ");
                String filename = sc.nextLine();
                String data = FileManager.load(filename);
                Type type = new TypeToken<List<Programs>>() {}.getType();
                programs = gson.fromJson(data, type);
                System.out.println("File loaded successfully");

            }
            boolean running = true;
            while (running) {
                System.out.println("\n=====TASK TRACKING MENU=====");
                System.out.println("1. Programs where a given Individual is enrolled in");
                System.out.println("2. Projects where a given user is enrolled in");
                System.out.println("3. Total pending task for a given user");
                System.out.println("4. Total pending tasks for a given user and given program");
                System.out.println("5. Total pending tasks for a given project");
                System.out.println("6. Program name for a given project");
                System.out.println("7. Exit");
                System.out.print("Choose option: ");
                int option = sc.nextInt();
                sc.nextLine();
                switch (option) {

                    case 1:
                        System.out.print("Enter individual name: ");
                        String name1 = sc.nextLine();
                        List<Programs> progList =
                                Requirements.ProgramsByIndividual(programs, name1);
                        System.out.println("Programs:");
                        for (Programs p : progList) {
                            System.out.println(p.program_name);
                        }
                        break;

                    case 2:
                        System.out.print("Enter individual name: ");
                        String name2 = sc.nextLine();
                        List<Projects> projList =
                                Requirements.ProjectsByIndividual(programs, name2);
                        System.out.println("Projects:");
                        for (Projects p : projList) {
                            System.out.println(p.project_name);
                        }
                        break;

                    case 3:
                        System.out.print("Enter user name: ");
                        String user1 = sc.nextLine();
                        int pending1 =
                                Requirements.PendingTasksCount(programs, user1);
                        System.out.println("Pending tasks: " + pending1);
                        break;

                    case 4:
                        System.out.print("Enter user name: ");
                        String user2 = sc.nextLine();
                        System.out.print("Enter program name: ");
                        String progName = sc.nextLine();
                        int pending2 =
                                Requirements.PendingTasksUserAndProgram(
                                        programs, user2, progName);
                        System.out.println("Pending tasks: " + pending2);
                        break;

                    case 5:
                        System.out.print("Enter project name: ");
                        String projectName = sc.nextLine();
                        int pending3 =
                                Requirements.PendingTasksByProject(programs, projectName);
                        System.out.println("Pending tasks: " + pending3);
                        break;

                    case 6:
                        System.out.print("Enter project name: ");
                        String proj = sc.nextLine();
                        String program = Requirements.FindProgramForProject(programs, proj);
                        System.out.println("Program: " + program);
                        break;

                    case 7:
                        running = false;
                        System.out.println("Exiting system");
                        break;

                    default:
                        System.out.println("Invalid option!");
                }
            }

        }
        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
