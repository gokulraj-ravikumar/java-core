package com.gokul.basics;

import java.util.Date;

/**
 * Reference for Java Output Methods.
 * Demonstrates standard output and formatted printing.
 */
public class Print {

    public static void main(String[] args) {
        standardPrinting();
        formattedPrinting();
        advancedPrintf();
    }

    /**
     * Comparison of print vs println
     */
    public static void standardPrinting() {
        System.out.println("--- Standard Printing ---");

        System.out.print("This stays on ");
        System.out.print("the same line.");

        System.out.println("\nThis moves to a new line after printing.");
        System.out.println(); // Prints just a newline
    }

    /**
     * printf (Formatted Print)
     * Syntax: % [flags] [width] [.precision] conversion-character
     */
    public static void formattedPrinting() {
        System.out.println("--- Formatted Printing (printf) ---");

        String name = "Gokul";
        int age = 1;
        double score = 95.5678;
        boolean present = true;

        /* Format Specifiers: (use caps like %S, %B for uppercase output)
            %d: Integer
            %f: Float/Double
            %s: String
            %b: Boolean
            %c: Character
         */

        // %s = String, %d = decimal/integer, %f = floating point
        System.out.printf("Name: %s, Age: %d, Present: %b%n", name, age,  present);

        // Limiting decimal places (.2f rounds to two places)
        System.out.printf("Score: %.2f%n", score);

        // Adding width and alignment (- for left-aligned)
        System.out.printf("|%-10s|%10s|%n", "Column A", "Column B");
        System.out.printf("|%-10s|%10d|%n", "Java", 17);

        System.out.println();
    }

    /**
     * Advanced placeholders and Argument Indexing
     */
    public static void advancedPrintf() {
        System.out.println("--- Advanced printf Features ---");

        // Argument Indexing (using 1$, 2$, etc. to reuse or reorder variables)
        System.out.printf("Reversed: %2$s then %1$s%n", "First", "Second");

        // Formatting Dates
        System.out.printf("Current Date: %tT%n", new Date()); // %tT = HH:MM:SS

        // Thousand Separator (,) and Leading Zeros (0)
        System.out.printf("Big Number: %,d%n", 1000000);
        System.out.printf("Padded Number: %05d%n", 42); // Results in 00042
    }
}