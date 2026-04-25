package com.gokul.exceptions;

/**
 * Basic exception concepts in one runnable class.
 */
public class ExceptionBasicDemo {

    public static void main(String[] args) {
        printTitle("Java Exceptions - Basic Demo");

        introduction();
        whatAreExceptions();
        typesOfExceptions();
        exceptionHierarchy();
        catchingExceptions();
        catchingMultipleTypes();
        finallyBlockDemo();

        printTitle("Basic demo complete");
    }

    private static void introduction() {
        printSection("Introduction");
        System.out.println("Exceptions are events that interrupt normal program flow.");
        System.out.println("Java gives a structured way to detect, handle, and recover from such events.");
    }

    private static void whatAreExceptions() {
        printSection("What are Exceptions");
        try {
            int value = 10 / 0;
            System.out.println(value);
        } catch (ArithmeticException ex) {
            System.out.println("Caught exception: " + ex.getClass().getSimpleName());
            System.out.println("Message: " + ex.getMessage());
        }
    }

    private static void typesOfExceptions() {
        printSection("Types of Exceptions");
        System.out.println("1) Checked exceptions -> checked at compile time (e.g., IOException)");
        System.out.println("2) Unchecked exceptions -> RuntimeException and subclasses");
        System.out.println("3) Errors -> serious JVM issues, usually not handled in app code");
    }

    private static void exceptionHierarchy() {
        printSection("Exceptions Hierarchy");
        Throwable t = new IllegalArgumentException("Bad input");

        System.out.println("Throwable is root type: " + (t instanceof Throwable));
        System.out.println("Exception branch: " + (t instanceof Exception));
        System.out.println("RuntimeException branch: " + (t instanceof RuntimeException));
        System.out.println("Error branch: " + (t instanceof Error));
    }

    private static void catchingExceptions() {
        printSection("Catching Exceptions");
        String numberText = "12x";

        try {
            int parsed = Integer.parseInt(numberText);
            System.out.println("Parsed number: " + parsed);
        } catch (NumberFormatException ex) {
            System.out.println("Cannot parse '" + numberText + "' as integer.");
        }
    }

    private static void catchingMultipleTypes() {
        printSection("Catching Multiple Types of Exceptions");

        String[] data = {"42"};
        String input = "abc";

        try {
            int index = Integer.parseInt(input);
            System.out.println("Value at index: " + data[index]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
            System.out.println("Handled with multi-catch: " + ex.getClass().getSimpleName());
        }
    }

    private static void finallyBlockDemo() {
        printSection("The finally Block");
        try {
            System.out.println("Inside try block.");
            throw new IllegalStateException("Sample failure");
        } catch (IllegalStateException ex) {
            System.out.println("Inside catch block: " + ex.getMessage());
        } finally {
            System.out.println("Inside finally block. This executes regardless of exception.");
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

