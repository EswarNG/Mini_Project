package com.lms.utils;

import com.lms.data.DataStore;
import java.util.Scanner;

public class InputValidator {
    private static Scanner scanner = new Scanner(System.in);
    
    public static String getNonEmptyInput(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }
    
    public static boolean isUsernameAvailable(String username) {
        return !DataStore.usernameToId.containsKey(username);
    }
    
    public static boolean isValidLogin(String username, String password) {
        if (DataStore.usernameToId.containsKey(username)) {
            String userId = DataStore.usernameToId.get(username);
            com.lms.models.User user = DataStore.users.get(userId);
            return user != null && user.getPassword().equals(password);
        }
        return false;
    }
    
    public static boolean isCourseExists(String courseId) {
        return DataStore.courses.containsKey(courseId);
    }
}