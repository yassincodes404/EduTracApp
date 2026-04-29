package assignment;

/**
 * Represents a student with their subject grades and calculated performance metrics.
 */
public class Student {
    // Public fields as specified in the brief
    public String name;
    public double javaGrade;
    public double mathGrade;
    public double englishGrade;
    public double average;
    public String letterGrade;
    public boolean isPassing;

    /**
     * Constructor initializes grades and automatically calculates metrics using EduTrackEngine.
     */
    public Student(String name, double javaGrade, double mathGrade, double englishGrade) {
        this.name = name;
        this.javaGrade = javaGrade;
        this.mathGrade = mathGrade;
        this.englishGrade = englishGrade;

        // Automatically calculate metrics using static methods from EduTrackEngine
        double[] grades = {javaGrade, mathGrade, englishGrade};
        this.average = EduTrackEngine.calculateAverage(grades);
        this.letterGrade = EduTrackEngine.assignLetterGrade(this.average);
        this.isPassing = EduTrackEngine.isPassing(this.average);
    }

    /**
     * Prints a formatted record of the student.
     */
    public void printRecord() {
        System.out.printf("| %-10s | %-6.1f | %-6.1f | %-6.1f | %-7.2f | %-5s | %-7s |%n",
                name, javaGrade, mathGrade, englishGrade, average, letterGrade, (isPassing ? "PASS" : "FAIL"));
    }
}
