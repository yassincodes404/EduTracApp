package assignment;

/**
 * EduTrackEngine provides core computational methods for student performance tracking.
 */
public class EduTrackEngine {

    /**
     * Calculates the average of an array of grades.
     */
    public static double calculateAverage(double[] grades) {
        if (grades == null || grades.length == 0) return 0;
        double total = 0;
        for (double grade : grades) {
            total += grade;
        }
        return total / grades.length;
    }

    /**
     * Converts a numeric average to a letter grade notation.
     * Scale: A >= 90 | B >= 80 | C >= 70 | D >= 60 | F < 60
     */
    public static String assignLetterGrade(double average) {
        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        return "F";
    }

    /**
     * Determines if a student is passing based on average.
     */
    public static boolean isPassing(double average) {
        return average >= 60;
    }

    /**
     * Prints a formatted individual student report.
     */
    public static void printStudentReport(String name, double average, String letterGrade, boolean isPassing) {
        System.out.println("------------------------------------");
        System.out.println("Student Name: " + name);
        System.out.println("Average: " + String.format("%.2f", average));
        System.out.println("Grade: " + letterGrade);
        System.out.println("Status: " + (isPassing ? "PASS" : "FAIL"));
        System.out.println("------------------------------------");
    }

    /**
     * Finds the highest average in an array of class averages.
     */
    public static double findHighestAverage(double[] averages, int count) {
        if (count == 0) return 0;
        double max = averages[0];
        for (int i = 1; i < count; i++) {
            if (averages[i] > max) {
                max = averages[i];
            }
        }
        return max;
    }

    /**
     * Counts the number of students who achieved a specific letter grade.
     */
    public static int countGrades(String[] letterGrades, int count, String targetGrade) {
        int tally = 0;
        for (int i = 0; i < count; i++) {
            if (letterGrades[i] != null && letterGrades[i].equalsIgnoreCase(targetGrade)) {
                tally += 1;
            }
        }
        return tally;
    }
}
