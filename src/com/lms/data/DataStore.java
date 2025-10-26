package com.lms.data;

import com.lms.models.*;
import java.util.HashMap;
import java.util.Map;

public class DataStore {
    // In-memory data storage
    public static Map<String, User> users = new HashMap<>();
    public static Map<String, Course> courses = new HashMap<>();
    public static Map<String, Assignment> assignments = new HashMap<>();
    
    // Username to user ID mapping for quick lookup
    public static Map<String, String> usernameToId = new HashMap<>();
    
    // Initialize with some sample data
    static {
        // Create sample instructor
        Instructor instructor = new Instructor("INST001", "prof_john", "password123", "John Smith", "john.smith@university.edu");
        users.put(instructor.getId(), instructor);
        usernameToId.put(instructor.getUsername(), instructor.getId());
        
        // Create sample student
        Student student = new Student("STU001", "student_alice", "password123", "Alice Johnson", "alice.johnson@student.edu");
        users.put(student.getId(), student);
        usernameToId.put(student.getUsername(), student.getId());
        
        // Create sample course
        Course course = new Course("COURSE001", "Introduction to Programming", "Learn basic programming concepts", instructor.getId());
        courses.put(course.getId(), course);
        instructor.addTeachingCourse(course.getId());
    }
    
    public static String generateUserId(String role) {
        String prefix = role.equals("STUDENT") ? "STU" : "INST";
        int count = 0;
        for (User user : users.values()) {
            if (user.getRole().equals(role)) {
                count++;
            }
        }
        return prefix + String.format("%03d", count + 1);
    }
    
    public static String generateCourseId() {
        return "COURSE" + String.format("%03d", courses.size() + 1);
    }
    
    public static String generateAssignmentId() {
        return "ASSIGN" + String.format("%03d", assignments.size() + 1);
    }
}