package com.lms.models;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String id;
    private String title;
    private String description;
    private String instructorId;
    private List<String> enrolledStudents;
    private List<Assignment> assignments;

    public Course(String id, String title, String description, String instructorId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.instructorId = instructorId;
        this.enrolledStudents = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getInstructorId() { return instructorId; }
    public void setInstructorId(String instructorId) { this.instructorId = instructorId; }

    public List<String> getEnrolledStudents() { return enrolledStudents; }
    public List<Assignment> getAssignments() { return assignments; }

    public void addStudent(String studentId) {
        if (!enrolledStudents.contains(studentId)) {
            enrolledStudents.add(studentId);
        }
    }

    public void removeStudent(String studentId) {
        enrolledStudents.remove(studentId);
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }
}