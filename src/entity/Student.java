package entity;

import java.util.LinkedHashMap;
import java.util.Map;

public class Student {
    private String studentId;
    private String name;
    private Map<String, Integer> grades;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.grades = new LinkedHashMap<>();
    }

    public Student(String studentId, String name, Map<String, Integer> grades) {
        this.studentId = studentId;
        this.name = name;
        this.grades = new LinkedHashMap<>();
        if (grades != null) {
            this.grades.putAll(grades);
        }
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Integer> getGrades() {
        return grades;
    }

    public void setGrades(Map<String, Integer> grades) {
        this.grades = new LinkedHashMap<>();
        if (grades != null) {
            this.grades.putAll(grades);
        }
    }

    public void addOrUpdateGrade(String courseId, int grade) {
        grades.put(courseId, grade);
    }

    public void removeGrade(String courseId) {
        grades.remove(courseId);
    }
}