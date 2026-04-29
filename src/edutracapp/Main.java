

import entity.Student;
import entity.Course;
import service.CourseService;
import service.StudentService;
import util.TableFormatter;
import data.DataLoader;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        
        // Use Singleton instances
        DataLoader dataLoader = DataLoader.getInstance();
        TableFormatter tableFormatter = TableFormatter.getInstance();

        // Load existing data
        studentService.clearAllStudents();
        dataLoader.loadStudents().forEach(studentService::addStudent);

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose option: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1": // Add Student
                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    if (studentService.addStudent(new Student(id, name))) {
                        dataLoader.saveStudents(studentService.getAllStudents());
                        System.out.println("Student added.");
                    } else {
                        System.out.println("Failed to add student.");
                    }
                    break;

                case "2": // View Students
                    displayStudents(studentService, tableFormatter);
                    break;

                case "3": // Update Student
                    System.out.print("Enter ID: ");
                    id = scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    name = scanner.nextLine();

                    if (studentService.updateStudent(id, name)) {
                        dataLoader.saveStudents(studentService.getAllStudents());
                        System.out.println("Updated.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case "4": // Delete Student
                    System.out.print("Enter ID: ");
                    id = scanner.nextLine();

                    if (studentService.deleteStudent(id)) {
                        dataLoader.saveStudents(studentService.getAllStudents());
                        System.out.println("Deleted.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case "5": // Assign Grade
                    System.out.print("Enter Student ID: ");
                    id = scanner.nextLine();

                    System.out.print("Enter Course ID: ");
                    String courseId = scanner.nextLine();

                    System.out.print("Enter Grade: ");
                    int grade = Integer.parseInt(scanner.nextLine());

                    if (studentService.assignGrade(id, courseId, grade, courseService)) {
                        dataLoader.saveStudents(studentService.getAllStudents());
                        System.out.println("Grade assigned.");
                    } else {
                        System.out.println("Failed to assign grade.");
                    }
                    break;

                case "6": // View Courses
                    displayCourses(courseService, tableFormatter);
                    break;

                case "7": // View Grades Report
                    displayGradesReport(studentService, courseService, tableFormatter);
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== EduTrack Menu ===");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Assign Grade");
        System.out.println("6. View Courses");
        System.out.println("7. View Grades Report");
        System.out.println("0. Exit");
    }

    private static void displayStudents(StudentService studentService, TableFormatter tf) {

        String[] headers = {"ID", "Name"};

        List<String[]> rows = new ArrayList<>();

        for (Student s : studentService.getAllStudents()) {
            rows.add(new String[]{s.getStudentId(), s.getName()});
        }

        tf.printTable(headers, rows);
    }

    private static void displayCourses(CourseService courseService, TableFormatter tf) {

        String[] headers = {"ID", "Name", "Hours", "Total Grade"};

        List<String[]> rows = new ArrayList<>();

        courseService.getAllCourses().forEach(c ->
                rows.add(new String[]{
                        c.getCourseId(),
                        c.getSubjectName(),
                        String.valueOf(c.getHours()),
                        String.valueOf(c.getTotalGrade())
                })
        );

        tf.printTable(headers, rows);
    }

    private static void displayGradesReport(StudentService studentService, CourseService courseService, TableFormatter tf) {
        List<Course> allCourses = courseService.getAllCourses();
        
        List<String> headerList = new ArrayList<>();
        headerList.add("ID");
        headerList.add("Name");
        for (Course c : allCourses) {
            headerList.add(c.getSubjectName());
        }
        String[] headers = headerList.toArray(new String[0]);

        List<String[]> rows = new ArrayList<>();
        for (Student s : studentService.getAllStudents()) {
            String[] row = new String[headers.length];
            row[0] = s.getStudentId();
            row[1] = s.getName();
            
            Map<String, Integer> studentGrades = s.getGrades();
            for (int i = 0; i < allCourses.size(); i++) {
                Course c = allCourses.get(i);
                Integer grade = studentGrades.get(c.getCourseId());
                row[i + 2] = (grade != null) ? grade.toString() : "-";
            }
            rows.add(row);
        }

        if (rows.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n--- Student Grades Report ---");
        tf.printTable(headers, rows);
    }
}