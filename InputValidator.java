package com.placement;

import java.util.Scanner;

/**
 * Utility class for input validation
 * Provides methods to validate different types of input
 */
public class InputValidator {
    
    /**
     * Gets a valid integer from user input
     */
    public static int getValidInt(Scanner scanner, String prompt) {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return value;
            } catch (Exception e) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
    
    /**
     * Gets a valid double from user input
     */
    public static double getValidDouble(Scanner scanner, String prompt) {
        while (true) {
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Consume newline
                if (value >= 0) {
                    return value;
                } else {
                    System.out.print("Please enter a non-negative number: ");
                }
            } catch (Exception e) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
    
    /**
     * Validates if a string is not empty
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
    /**
     * Validates if a value is positive
     */
    public static boolean isPositive(int value) {
        return value > 0;
    }
    
    /**
     * Validates if a value is positive
     */
    public static boolean isPositive(double value) {
        return value > 0;
    }
}