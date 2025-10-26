package com.lms.services;

import com.lms.models.*;
import com.lms.data.DataStore;
import com.lms.utils.InputValidator;
import com.lms.utils.ConsoleHelper;
import java.util.Scanner;

public class InstructorService {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void showInstructorMenu(Instructor instructor) {
        while (true) {
            ConsoleHelper.printHeader("INSTRUCTOR DASHBOARD - Welcome, " + instructor.getName());
            System.out.println("1. Create New Course");
            System.out.println("2. View My Courses");
            System.out.println("3. Add Assignment to Course");
            System.out.println("4. View Course Students");
            System.out.println("5. Logout");
            
            String choice = InputValidator.getNonEmptyInput("Choose an option: ");
            
            switch (choice) {
                case "1":
                    createCourse(instructor);
                    break;
                case "2":
                    viewMyCourses(instructor);
                    break;
                case "3":
                    addAssignment(instructor);
                    break;
                case "4":
                    viewCourseStudents(instructor);
                    break;
                case "5":
                    ConsoleHelper.printInfo("Logging out...");
                    return;
                default:
                    ConsoleHelper.printError("Invalid option! Please try again.");
            }
        }
    }
    
    private static void createCourse(Instructor instructor) {
        ConsoleHelper.printHeader("CREATE NEW COURSE");
        
        String title = InputValidator.getNonEmptyInput("Course Title: ");
        String description = InputValidator.getNonEmptyInput("Course Description: ");
        
        String courseId = DataStore.generateCourseId();
        Course course = new Course(courseId, title, description, instructor.getId());
        
        DataStore.courses.put(courseId, course);
        instructor.addTeachingCourse(courseId);
        
        ConsoleHelper.printSuccess("Course created successfully! Course ID: " + courseId);
    }
    
    private static void viewMyCourses(Instructor instructor) {
        ConsoleHelper.printHeader("MY COURSES");
        if (instructor.getTeachingCourses().isEmpty()) {
            ConsoleHelper.printInfo("You haven't created any courses yet.");
            return;
        }
        
        for (String courseId : instructor.getTeachingCourses()) {
            Course course = DataStore.courses.get(courseId);
            if (course != null) {
                System.out.println("Course ID: " + course.getId());
                System.out.println("Title: " + course.getTitle());
                System.out.println("Description: " + course.getDescription());
                System.out.println("Enrolled Students: " + course.getEnrolledStudents().size());
                System.out.println("Assignments: " + course.getAssignments().size());
                System.out.println("----------------------------------------");
            }
        }
    }
    
    private static void addAssignment(Instructor instructor) {
        ConsoleHelper.printHeader("ADD ASSIGNMENT");
        viewMyCourses(instructor);
        
        if (instructor.getTeachingCourses().isEmpty()) {
            return;
        }
        
        String courseId = InputValidator.getNonEmptyInput("Enter Course ID to add assignment: ");
        if (!instructor.getTeachingCourses().contains(courseId)) {
            ConsoleHelper.printError("You don't teach this course!");
            return;
        }
        
        String title = InputValidator.getNonEmptyInput("Assignment Title: ");
        String description = InputValidator.getNonEmptyInput("Assignment Description: ");
        String dueDate = InputValidator.getNonEmptyInput("Due Date (e.g., 2024-12-31): ");
        
        String assignmentId = DataStore.generateAssignmentId();
        Assignment assignment = new Assignment(assignmentId, title, description, dueDate, courseId);
        
        DataStore.assignments.put(assignmentId, assignment);
        Course course = DataStore.courses.get(courseId);
        course.addAssignment(assignment);
        
        ConsoleHelper.printSuccess("Assignment added successfully!");
    }
    
    private static void viewCourseStudents(Instructor instructor) {
        ConsoleHelper.printHeader("COURSE STUDENTS");
        viewMyCourses(instructor);
        
        if (instructor.getTeachingCourses().isEmpty()) {
            return;
        }
        
        String courseId = InputValidator.getNonEmptyInput("Enter Course ID to view students: ");
        if (!instructor.getTeachingCourses().contains(courseId)) {
            ConsoleHelper.printError("You don't teach this course!");
            return;
        }
        
        Course course = DataStore.courses.get(courseId);
        if (course.getEnrolledStudents().isEmpty()) {
            ConsoleHelper.printInfo("No students enrolled in this course yet.");
            return;
        }
        
        for (String studentId : course.getEnrolledStudents()) {
            Student student = (Student) DataStore.users.get(studentId);
            if (student != null) {
                System.out.println("Student ID: " + student.getId());
                System.out.println("Name: " + student.getName());
                System.out.println("Email: " + student.getEmail());
                System.out.println("----------------------------------------");
            }
        }
    }
}