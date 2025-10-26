package com.lms;

import com.lms.models.*;
import com.lms.services.*;
import com.lms.utils.InputValidator;
import com.lms.utils.ConsoleHelper;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        ConsoleHelper.clearScreen();
        ConsoleHelper.printHeader("WELCOME TO LEARNING MANAGEMENT SYSTEM");
        
        while (true) {
            showMainMenu();
        }
    }
    
    private static void showMainMenu() {
        ConsoleHelper.printHeader("MAIN MENU");
        System.out.println("1. Login");
        System.out.println("2. Register as Student");
        System.out.println("3. Register as Instructor");
        System.out.println("4. Exit");
        
        String choice = InputValidator.getNonEmptyInput("Choose an option: ");
        
        switch (choice) {
            case "1":
                handleLogin();
                break;
            case "2":
                handleStudentRegistration();
                break;
            case "3":
                handleInstructorRegistration();
                break;
            case "4":
                ConsoleHelper.printInfo("Thank you for using LMS. Goodbye!");
                System.exit(0);
                break;
            default:
                ConsoleHelper.printError("Invalid option! Please try again.");
        }
    }
    
    private static void handleLogin() {
        User user = UserService.login();
        if (user != null) {
            if (user.getRole().equals("STUDENT")) {
                StudentService.showStudentMenu((Student) user);
            } else if (user.getRole().equals("INSTRUCTOR")) {
                InstructorService.showInstructorMenu((Instructor) user);
            }
        }
    }
    
    private static void handleStudentRegistration() {
        User student = UserService.registerStudent();
        if (student != null) {
            // Auto-login after registration
            StudentService.showStudentMenu((Student) student);
        }
    }
    
    private static void handleInstructorRegistration() {
        User instructor = UserService.registerInstructor();
        if (instructor != null) {
            // Auto-login after registration
            InstructorService.showInstructorMenu((Instructor) instructor);
        }
    }
}