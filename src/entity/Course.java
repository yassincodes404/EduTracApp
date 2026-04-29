package entity;

public class Course {
    private String courseId;
    private String subjectName;
    private String description;
    private String topics;
    private int hours;
    private int totalGrade;

    public Course(String courseId, String subjectName, String description, String topics, int hours, int totalGrade) {
        this.courseId = courseId;
        this.subjectName = subjectName;
        this.description = description;
        this.topics = topics;
        this.hours = hours;
        this.totalGrade = totalGrade;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTopics() {
        return topics;
    }

    public void setTopics(String topics) {
        this.topics = topics;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public int getTotalGrade() {
        return totalGrade;
    }

    public void setTotalGrade(int totalGrade) {
        this.totalGrade = totalGrade;
    }
}