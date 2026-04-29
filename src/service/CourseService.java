package service;

import entity.Course;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CourseService {
    private final List<Course> courses;

    public CourseService() {
        this.courses = new ArrayList<>();
        initializeFixedCourses();
    }

    private void initializeFixedCourses() {
        courses.add(new Course("C101", "Mathematics", "Basic mathematical concepts", "Algebra, Geometry, Calculus", 40, 100));
        courses.add(new Course("C102", "Programming", "Introduction to Java programming", "Variables, Loops, Methods", 45, 100));
        courses.add(new Course("C103", "Database", "Database fundamentals", "Tables, SQL, Queries", 40, 100));
        courses.add(new Course("C104", "Networking", "Computer networking basics", "OSI, TCP/IP, Devices", 35, 100));
        courses.add(new Course("C105", "English", "Academic English skills", "Grammar, Writing, Reading", 30, 100));
        courses.add(new Course("C106", "Statistics", "Introductory statistics", "Mean, Median, Probability", 40, 100));
    }

    public List<Course> getAllCourses() {
        return Collections.unmodifiableList(courses);
    }

    public Course findCourseById(String courseId) {
        if (courseId == null) {
            return null;
        }
        for (Course course : courses) {
            if (course.getCourseId().equalsIgnoreCase(courseId.trim())) {
                return course;
            }
        }
        return null;
    }

    public boolean isValidCourseId(String courseId) {
        return findCourseById(courseId) != null;
    }
}