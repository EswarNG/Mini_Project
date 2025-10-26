package com.lms.models;

import java.util.ArrayList;
import java.util.List;

public class Instructor extends User {
    private List<String> teachingCourses;

    public Instructor(String id, String username, String password, String name, String email) {
        super(id, username, password, name, email);
        this.teachingCourses = new ArrayList<>();
    }

    public List<String> getTeachingCourses() {
        return teachingCourses;
    }

    public void addTeachingCourse(String courseId) {
        if (!teachingCourses.contains(courseId)) {
            teachingCourses.add(courseId);
        }
    }

    @Override
    public String getRole() {
        return "INSTRUCTOR";
    }
}