package assignment;

import java.util.Scanner;

/**
 * EduTrackAnalyzer processes whole-class data using arrays only.
 */
public class EduTrackAnalyzer {

    public static void runAnalysis() {
        Scanner scanner = new Scanner(System.in);
        
        // Arrays to store data for up to 100 students as per Task 3
        String[] names = new String[100];
        double[][] subjectGrades = new double[100][3]; // 3 subjects: Java, Math, English
        double[] averages = new double[100];
        String[] letterGrades = new String[100];
        
        int actualCount = 0;

        System.out.println("--- EduTrack Class Analyzer ---");
        System.out.println("Enter student details (type 'done' as name to finish):");

        for (int i = 0; i < 100; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            String nameInput = scanner.nextLine();
            
            if (nameInput.equalsIgnoreCase("done")) {
                break;
            }
            
            names[i] = nameInput;
            
            // Task 3 requires reading subject grades
            System.out.print("  Java Programming Grade: ");
            subjectGrades[i][0] = validateGrade(scanner);
            
            System.out.print("  Mathematics Grade: ");
            subjectGrades[i][1] = validateGrade(scanner);
            
            System.out.print("  English Grade: ");
            subjectGrades[i][2] = validateGrade(scanner);
            
            // Calculate metrics using Engine
            averages[i] = EduTrackEngine.calculateAverage(subjectGrades[i]);
            letterGrades[i] = EduTrackEngine.assignLetterGrade(averages[i]);
            
            actualCount++;
        }

        if (actualCount == 0) {
            System.out.println("No data entered.");
            return;
        }

        // Print Class Report
        printClassReport(names, subjectGrades, averages, letterGrades, actualCount);
    }

    private static double validateGrade(Scanner scanner) {
        double grade;
        while (true) {
            try {
                grade = Double.parseDouble(scanner.nextLine());
                if (grade < 0 || grade > 100) {
                    System.out.print("    Warning: Grade must be between 0-100. Correcting to range: ");
                    if (grade < 0) grade = 0;
                    else grade = 100;
                    System.out.println(grade);
                }
                return grade;
            } catch (NumberFormatException e) {
                System.out.print("    Invalid input. Enter a number: ");
            }
        }
    }

    private static void printClassReport(String[] names, double[][] grades, double[] averages, String[] letters, int count) {
        System.out.println("\n================================ CLASS REPORT ================================");
        System.out.printf("| %-10s | %-6s | %-6s | %-6s | %-7s | %-5s |%n", "Name", "Java", "Math", "Eng", "Average", "Grade");
        System.out.println("------------------------------------------------------------------------------");
        
        double totalClassAverage = 0;
        int passCount = 0;
        int failCount = 0;
        
        for (int i = 0; i < count; i++) {
            System.out.printf("| %-10s | %-6.1f | %-6.1f | %-6.1f | %-7.2f | %-5s |%n",
                    names[i], grades[i][0], grades[i][1], grades[i][2], averages[i], letters[i]);
            
            totalClassAverage += averages[i];
            if (EduTrackEngine.isPassing(averages[i])) passCount++;
            else failCount++;
        }
        
        System.out.println("------------------------------------------------------------------------------");
        System.out.printf("Class Average: %.2f%n", (totalClassAverage / count));
        
        // Find highest average
        double highest = EduTrackEngine.findHighestAverage(averages, count);
        String topStudent = "";
        for (int i = 0; i < count; i++) {
            if (averages[i] == highest) {
                topStudent = names[i];
                break;
            }
        }
        System.out.println("Top Performer: " + topStudent + " (" + highest + ")");
        
        // Grade Distribution
        System.out.println("\nGrade Distribution:");
        String[] possibleGrades = {"A", "B", "C", "D", "F"};
        for (String g : possibleGrades) {
            System.out.println("  " + g + ": " + EduTrackEngine.countGrades(letters, count, g));
        }
        
        System.out.println("\nPassing Students: " + passCount);
        System.out.println("Failing Students: " + failCount);
        System.out.println("==============================================================================");
    }
}
