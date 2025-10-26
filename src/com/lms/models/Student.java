package com.lms.models;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private List<String> enrolledCourses;

    public Student(String id, String username, String password, String name, String email) {
        super(id, username, password, name, email);
        this.enrolledCourses = new ArrayList<>();
    }

    public List<String> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void enrollInCourse(String courseId) {
        if (!enrolledCourses.contains(courseId)) {
            enrolledCourses.add(courseId);
        }
    }

    public void dropCourse(String courseId) {
        enrolledCourses.remove(courseId);
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }
}