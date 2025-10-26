package com.lms.services;

import com.lms.models.*;
import com.lms.data.DataStore;
import com.lms.utils.InputValidator;
import com.lms.utils.ConsoleHelper;
import java.util.Scanner;

public class StudentService {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void showStudentMenu(Student student) {
        while (true) {
            ConsoleHelper.printHeader("STUDENT DASHBOARD - Welcome, " + student.getName());
            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll in a Course");
            System.out.println("3. View My Courses");
            System.out.println("4. View Course Assignments");
            System.out.println("5. Logout");
            
            String choice = InputValidator.getNonEmptyInput("Choose an option: ");
            
            switch (choice) {
                case "1":
                    viewAvailableCourses();
                    break;
                case "2":
                    enrollInCourse(student);
                    break;
                case "3":
                    viewMyCourses(student);
                    break;
                case "4":
                    viewCourseAssignments(student);
                    break;
                case "5":
                    ConsoleHelper.printInfo("Logging out...");
                    return;
                default:
                    ConsoleHelper.printError("Invalid option! Please try again.");
            }
        }
    }
    
    private static void viewAvailableCourses() {
        ConsoleHelper.printHeader("AVAILABLE COURSES");
        if (DataStore.courses.isEmpty()) {
            ConsoleHelper.printInfo("No courses available at the moment.");
            return;
        }
        
        for (Course course : DataStore.courses.values()) {
            Instructor instructor = (Instructor) DataStore.users.get(course.getInstructorId());
            System.out.println("Course ID: " + course.getId());
            System.out.println("Title: " + course.getTitle());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Instructor: " + (instructor != null ? instructor.getName() : "Unknown"));
            System.out.println("Enrolled Students: " + course.getEnrolledStudents().size());
            System.out.println("----------------------------------------");
        }
    }
    
    private static void enrollInCourse(Student student) {
        ConsoleHelper.printHeader("ENROLL IN COURSE");
        viewAvailableCourses();
        
        String courseId = InputValidator.getNonEmptyInput("Enter Course ID to enroll (or 'cancel' to go back): ");
        if (courseId.equalsIgnoreCase("cancel")) {
            return;
        }
        
        if (!InputValidator.isCourseExists(courseId)) {
            ConsoleHelper.printError("Course not found!");
            return;
        }
        
        Course course = DataStore.courses.get(courseId);
        
        if (student.getEnrolledCourses().contains(courseId)) {
            ConsoleHelper.printError("You are already enrolled in this course!");
            return;
        }
        
        student.enrollInCourse(courseId);
        course.addStudent(student.getId());
        ConsoleHelper.printSuccess("Successfully enrolled in course: " + course.getTitle());
    }
    
    private static void viewMyCourses(Student student) {
        ConsoleHelper.printHeader("MY COURSES");
        if (student.getEnrolledCourses().isEmpty()) {
            ConsoleHelper.printInfo("You are not enrolled in any courses yet.");
            return;
        }
        
        for (String courseId : student.getEnrolledCourses()) {
            Course course = DataStore.courses.get(courseId);
            if (course != null) {
                System.out.println("Course ID: " + course.getId());
                System.out.println("Title: " + course.getTitle());
                System.out.println("Description: " + course.getDescription());
                System.out.println("Assignments: " + course.getAssignments().size());
                System.out.println("----------------------------------------");
            }
        }
    }
    
    private static void viewCourseAssignments(Student student) {
        ConsoleHelper.printHeader("COURSE ASSIGNMENTS");
        if (student.getEnrolledCourses().isEmpty()) {
            ConsoleHelper.printInfo("You are not enrolled in any courses yet.");
            return;
        }
        
        String courseId = InputValidator.getNonEmptyInput("Enter Course ID to view assignments: ");
        if (!student.getEnrolledCourses().contains(courseId)) {
            ConsoleHelper.printError("You are not enrolled in this course!");
            return;
        }
        
        Course course = DataStore.courses.get(courseId);
        if (course.getAssignments().isEmpty()) {
            ConsoleHelper.printInfo("No assignments available for this course.");
            return;
        }
        
        for (Assignment assignment : course.getAssignments()) {
            System.out.println("Assignment ID: " + assignment.getId());
            System.out.println("Title: " + assignment.getTitle());
            System.out.println("Description: " + assignment.getDescription());
            System.out.println("Due Date: " + assignment.getDueDate());
            System.out.println("----------------------------------------");
        }
    }
}