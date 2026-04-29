package service;

import entity.Course;
import entity.Student;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentService {
    private final List<Student> students;

    public StudentService() {
        this.students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        if (student == null || isBlank(student.getStudentId()) || isBlank(student.getName())) {
            return false;
        }

        if (findStudentById(student.getStudentId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    public Student findStudentById(String studentId) {
        if (isBlank(studentId)) {
            return null;
        }

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return student;
            }
        }
        return null;
    }

    public boolean updateStudent(String studentId, String newName) {
        Student student = findStudentById(studentId);
        if (student == null || isBlank(newName)) {
            return false;
        }

        student.setName(newName.trim());
        return true;
    }

    public boolean deleteStudent(String studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }

        return students.remove(student);
    }

    public boolean assignGrade(String studentId, String courseId, int grade, CourseService courseService) {
        Student student = findStudentById(studentId);
        if (student == null || courseService == null) {
            return false;
        }

        Course course = courseService.findCourseById(courseId);
        if (course == null) {
            return false;
        }

        if (grade < 0 || grade > course.getTotalGrade()) {
            return false;
        }

        student.addOrUpdateGrade(course.getCourseId(), grade);
        return true;
    }

    public boolean removeGrade(String studentId, String courseId) {
        Student student = findStudentById(studentId);
        if (student == null || isBlank(courseId)) {
            return false;
        }

        student.removeGrade(courseId.trim());
        return true;
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students);
    }

    public void clearAllStudents() {
        students.clear();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}