package com.lms.services;

import com.lms.models.*;
import com.lms.data.DataStore;
import com.lms.utils.InputValidator;
import com.lms.utils.ConsoleHelper;

public class UserService {
    
    public static User login() {
        ConsoleHelper.printHeader("LOGIN");
        String username = InputValidator.getNonEmptyInput("Username: ");
        String password = InputValidator.getNonEmptyInput("Password: ");
        
        if (InputValidator.isValidLogin(username, password)) {
            String userId = DataStore.usernameToId.get(username);
            User user = DataStore.users.get(userId);
            ConsoleHelper.printSuccess("Login successful! Welcome, " + user.getName());
            return user;
        } else {
            ConsoleHelper.printError("Invalid username or password!");
            return null;
        }
    }
    
    public static User registerStudent() {
        ConsoleHelper.printHeader("STUDENT REGISTRATION");
        
        String username = InputValidator.getNonEmptyInput("Choose a username: ");
        if (!InputValidator.isUsernameAvailable(username)) {
            ConsoleHelper.printError("Username already exists! Please choose a different one.");
            return null;
        }
        
        String password = InputValidator.getNonEmptyInput("Choose a password: ");
        String name = InputValidator.getNonEmptyInput("Full name: ");
        String email = InputValidator.getNonEmptyInput("Email: ");
        
        String studentId = DataStore.generateUserId("STUDENT");
        Student student = new Student(studentId, username, password, name, email);
        
        DataStore.users.put(studentId, student);
        DataStore.usernameToId.put(username, studentId);
        
        ConsoleHelper.printSuccess("Student registration successful! Your ID: " + studentId);
        return student;
    }
    
    public static User registerInstructor() {
        ConsoleHelper.printHeader("INSTRUCTOR REGISTRATION");
        
        String username = InputValidator.getNonEmptyInput("Choose a username: ");
        if (!InputValidator.isUsernameAvailable(username)) {
            ConsoleHelper.printError("Username already exists! Please choose a different one.");
            return null;
        }
        
        String password = InputValidator.getNonEmptyInput("Choose a password: ");
        String name = InputValidator.getNonEmptyInput("Full name: ");
        String email = InputValidator.getNonEmptyInput("Email: ");
        
        String instructorId = DataStore.generateUserId("INSTRUCTOR");
        Instructor instructor = new Instructor(instructorId, username, password, name, email);
        
        DataStore.users.put(instructorId, instructor);
        DataStore.usernameToId.put(username, instructorId);
        
        ConsoleHelper.printSuccess("Instructor registration successful! Your ID: " + instructorId);
        return instructor;
    }
}