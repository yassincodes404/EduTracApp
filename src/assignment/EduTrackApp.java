package assignment;

import java.util.Scanner;

/**
 * EduTrackApp is the main integrated, menu-driven application for Task 4.
 */
public class EduTrackApp {
    private final Scanner scanner;

    public EduTrackApp(Scanner scanner) {
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EduTrackApp app = new EduTrackApp(scanner);
        app.run();
        scanner.close();
    }

    public void run() {
        // Brief specifies the system must handle a class of up to 10 students
        Student[] classRoster = new Student[10];
        int studentCount = 0;

        boolean exit = false;

        while (!exit) {
            printMenu();
            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": // Add Student
                    if (studentCount < 10) {
                        studentCount = addStudent(classRoster, studentCount);
                    } else {
                        System.out.println("Error: Class is full (Max 10 students).");
                    }
                    break;

                case "2": // Display All Students
                    displayAllStudents(classRoster, studentCount);
                    break;

                case "3": // Search by Name
                    searchStudent(classRoster, studentCount);
                    break;

                case "4": // Show Top Performer
                    showTopPerformer(classRoster, studentCount);
                    break;

                case "5": // Show Class Statistics
                    showStatistics(classRoster, studentCount);
                    break;

                case "6": // Run Task 3 Analyzer (Optional Integration)
                    EduTrackAnalyzer analyzer = new EduTrackAnalyzer(scanner);
                    analyzer.runAnalysis();
                    break;

                case "0":
                    System.out.println("Exiting system. Goodbye!");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== EduTrack System Menu =====");
        System.out.println("1. Add New Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search for Student by Name");
        System.out.println("4. Identify Top Performer");
        System.out.println("5. View Class Statistics");
        System.out.println("6. Run Full Class Analysis (Task 3)");
        System.out.println("0. Exit");
        System.out.println("================================");
    }

    private int addStudent(Student[] roster, int count) {
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        double java = getValidatedGrade("Java Programming");
        double math = getValidatedGrade("Mathematics");
        double eng = getValidatedGrade("English");

        roster[count] = new Student(name, java, math, eng);
        System.out.println("Student added successfully!");
        return count + 1;
    }

    private double getValidatedGrade(String subject) {
        double grade;
        while (true) {
            System.out.print("  Enter grade for " + subject + " (0-100): ");
            try {
                grade = Double.parseDouble(scanner.nextLine());
                if (grade < 0 || grade > 100) {
                    System.out.println("    Invalid range. Grade must be 0-100.");
                } else {
                    return grade;
                }
            } catch (NumberFormatException e) {
                System.out.println("    Invalid input. Please enter a number.");
            }
        }
    }

    private void displayAllStudents(Student[] roster, int count) {
        if (count == 0) {
            System.out.println("No students recorded.");
            return;
        }

        System.out.println("\n-------------------------------- CLASS REPORT --------------------------------");
        System.out.printf("| %-10s | %-6s | %-6s | %-6s | %-7s | %-5s | %-7s |%n","Name", "Java", "Math", "Eng", "Average", "Grade", "Status");
        System.out.println("------------------------------------------------------------------------------");
        for (int i = 0; i < count; i++) {
            roster[i].printRecord();
        }
        System.out.println("------------------------------------------------------------------------------");
    }

    private void searchStudent(Student[] roster, int count) {
        if (count == 0) {
            System.out.println("No students recorded.");
            return;
        }

        System.out.print("Enter name to search for: ");
        String searchName = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (roster[i].name.equalsIgnoreCase(searchName)) {
                System.out.println("Record found:");
                roster[i].printRecord();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    private void showTopPerformer(Student[] roster, int count) {
        if (count == 0) {
            System.out.println("No students recorded.");
            return;
        }

        Student top = roster[0];
        for (int i = 1; i < count; i++) {
            if (roster[i].average > top.average) {
                top = roster[i];
            }
        }

        System.out.println("\nTop Performer:");
        top.printRecord();
    }

    private void showStatistics(Student[] roster, int count) {
        if (count == 0) {
            System.out.println("No students recorded.");
            return;
        }

        double classSum = 0;
        int passes = 0;
        String[] grades = new String[count];

        for (int i = 0; i < count; i++) {
            classSum += roster[i].average;
            grades[i] = roster[i].letterGrade;
            if (roster[i].isPassing) passes++;
        }

        System.out.println("\n--- Class Statistics ---");
        System.out.printf("Class Average: %.2f%n", (classSum / count));
        System.out.println("Passing Count: " + passes);
        System.out.println("Failing Count: " + (count - passes));
        System.out.println("Grade Distribution:");
        System.out.println("  A: " + EduTrackEngine.countGrades(grades, count, "A"));
        System.out.println("  B: " + EduTrackEngine.countGrades(grades, count, "B"));
        System.out.println("  C: " + EduTrackEngine.countGrades(grades, count, "C"));
        System.out.println("  D: " + EduTrackEngine.countGrades(grades, count, "D"));
        System.out.println("  F: " + EduTrackEngine.countGrades(grades, count, "F"));
    }
}
