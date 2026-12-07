// Erinn Aemery A. Pineda
// 10 - Electron
// November 16, 2025

import java.util.Scanner;
public class ClubApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // opening
        System.out.println("Welcome to the Club App for this School!");

        // input of student count
        System.out.print("How many students? ");
        int studentCount = scanner.nextInt();
        scanner.nextLine();

        Student[] students = new Student[studentCount];
        String[] types = new String[studentCount];

        // input of student info
        for (int i=0; i<studentCount; i++) {
            System.out.println("[STUDENT NO. " + (i+1) + "]");
            System.out.println("Regular Student or Student Leader?");
            System.out.print("Enter Regular or Leader: ");
            String studentType = scanner.nextLine();
            types[i] = studentType;

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            if(studentType.equalsIgnoreCase("Leader")) {
                System.out.print("Club Name: ");
                String clubName = scanner.nextLine();
                students[i] = new StudentLeader(name, id, clubName);
            } 
            else {
                students[i] = new RegularStudent(name, id);
            }
        }

        // output choices
        boolean running = true;
        while (running) { // enhanced; user will be asked if they want to return to the menu
            System.out.println("[CAMPUS LIFE MENU]");
            System.out.println("1 - Show all students info");
            System.out.println("2 - Search student by ID");
            System.out.println("3 - Show activity summary");
            System.out.println("4 - Exit");
            System.out.print("Enter the your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            // OpenAI (November 16, 2025). Code assistance by ChatGPT. Prompt: 'how to do cases in java again'.
            switch (choice) {
                // summary of student info
                case 1:
                    System.out.println("[STUDENTS INFO LIST]");
                    for (int j=0; j<studentCount; j++) {
                        students[j].displayInfo();
                        students[j].performActivity();

                        if (types[j].equalsIgnoreCase("Leader")) {
                            // OpenAI (November 16, 2025). Code assistance by ChatGPT. Prompt: 'how to solve instances wherein i need to use a variable in a for loop but that variable already exists outside the loop so theres an error'.
                            ((StudentLeader) students[j]).joinClub(((StudentLeader) students[j]).getClubName());
                        }

                        System.out.println();
                    }

                    // continue or not message
                    System.out.print("Would you like to return to the menu? (Y/N): ");
                    String again1 =  scanner.nextLine();

                    if (!again1.equalsIgnoreCase("Y")) {
                        running = false;
                    }
                    break;
                
                // id search
                case 2:
                    System.out.println("[SEARCH BY ID]");
                    System.out.print("Enter ID to search: ");
                    int IDSearch = scanner.nextInt();
            
                    Student result = null;

                    for (int k=0; k<studentCount; k++) {
                        if (students[k].getId() == IDSearch) {
                            result = students[k];
                        }
                    }

                    if (result != null) {
                        System.out.println("Student Found: " + result.getName());
                    }
                    
                    else {
                        System.out.println("Student Not Found.");
                    }

                    // continue or not message
                    System.out.print("Would you like to return to the menu? (Y/N): ");
                    String again2 =  scanner.nextLine();

                    if (!again2.equalsIgnoreCase("Y")) {
                        running = false;
                    }
                    break;
                
                // activity summary
                case 3:
                    System.out.println("[NUMBER OF JOINED OR ORGANIZED EVENTS]");
                    int joinedEvents = 0;
                    int organizedEvents = 0;

                    for (int k=0; k<studentCount; k++) {
                        if (types[k].equalsIgnoreCase("Leader")) {
                            organizedEvents++;
                        }

                        else {
                            joinedEvents++;
                        }
                    }

                    System.out.println("Joined Events: " + joinedEvents);
                    System.out.println("Organized Events: " + organizedEvents);

                    // continue or not message
                    System.out.print("Would you like to return to the menu? (Y/N): ");
                    String again3 =  scanner.nextLine();

                    if (!again3.equalsIgnoreCase("Y")) {
                        running = false;
                    }
                    break;

                // app exit
                case 4:
                    System.out.println("Exiting...");
                    running = false;
                    break;
            }
        }

        System.out.println("Thank you for using this app!");
    }
}