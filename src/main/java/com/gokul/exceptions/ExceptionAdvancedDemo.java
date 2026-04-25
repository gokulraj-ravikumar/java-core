package com.gokul.exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * Advanced exception concepts in one runnable class.
 */
public class ExceptionAdvancedDemo {

    public static void main(String[] args) {
        printTitle("Java Exceptions - Advanced Demo");

        tryWithResourcesDemo();
        throwingExceptionsDemo();
        rethrowingExceptionsDemo();
        customExceptionDemo();
        chainingExceptionDemo();

        printTitle("Advanced demo complete");
    }

    private static void tryWithResourcesDemo() {
        printSection("The try-with-resources Statement");

        String sample = "first line\nsecond line";

        try (BufferedReader reader = new BufferedReader(new StringReader(sample))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        } catch (IOException ex) {
            System.out.println("I/O error: " + ex.getMessage());
        }
    }

    private static void throwingExceptionsDemo() {
        printSection("Throwing Exceptions");
        try {
            int age = -3;
            validateAge(age);
            System.out.println("Age is valid: " + age);
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation failed: " + ex.getMessage());
        }
    }

    private static void rethrowingExceptionsDemo() {
        printSection("Re-throwing Exceptions");
        try {
            parsePositiveInt("-20");
        } catch (NumberFormatException ex) {
            System.out.println("Re-thrown and handled in caller: " + ex.getMessage());
        }
    }

    private static void customExceptionDemo() {
        printSection("Custom Exceptions");
        try {
            registerUsername("ab");
            System.out.println("User registered.");
        } catch (ValidationException ex) {
            System.out.println("Custom exception handled: " + ex.getMessage());
        }
    }

    private static void chainingExceptionDemo() {
        printSection("Chaining Exceptions");
        try {
            loadConfigValue(null);
        } catch (ValidationException ex) {
            System.out.println("Top-level message: " + ex.getMessage());
            Throwable root = ex.getCause();
            if (root != null) {
                System.out.println("Root cause: " + root.getClass().getSimpleName() + " -> " + root.getMessage());
            }
        }
    }

    private static void validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
    }

    private static int parsePositiveInt(String text) {
        try {
            int value = Integer.parseInt(text);
            if (value <= 0) {
                throw new NumberFormatException("Expected a positive integer but got: " + value);
            }
            return value;
        } catch (NumberFormatException ex) {
            throw new NumberFormatException("Failed to parse positive integer from '" + text + "'. Cause: " + ex.getMessage());
        }
    }

    private static void registerUsername(String username) throws ValidationException {
        if (username == null || username.length() < 4) {
            throw new ValidationException("Username must contain at least 4 characters.");
        }
    }

    private static String loadConfigValue(String configValue) throws ValidationException {
        try {
            if (configValue == null) {
                throw new IllegalStateException("Config value is missing.");
            }
            return configValue.trim();
        } catch (IllegalStateException ex) {
            throw new ValidationException("Unable to load config value safely.", ex);
        }
    }

    private static void printTitle(String title) {
        System.out.println("\n========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void printSection(String section) {
        System.out.println("\n--- " + section + " ---");
    }
}

