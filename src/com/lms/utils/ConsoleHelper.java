package com.lms.utils;

public class ConsoleHelper {
    public static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" " + title);
        System.out.println("=".repeat(50));
    }
    
    public static void printSuccess(String message) {
        System.out.println("✓ " + message);
    }
    
    public static void printError(String message) {
        System.out.println("✗ " + message);
    }
    
    public static void printInfo(String message) {
        System.out.println("ℹ " + message);
    }
    
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}