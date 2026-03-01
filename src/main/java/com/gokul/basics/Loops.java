package com.gokul.basics;

/**
 * Reference for Java Control Flow: Loops.
 * Part of the Dev-Learning / java-core module.
 */
public class Loops {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        forLoop(arr);
        forEachLoop(arr);
        whileLoop(arr);
        doWhileLoop(arr);

        // Example of handling an empty/null case
        forLoop(null);
    }

    /**
     * Standard For Loop: Best when index 'i' is needed for logic.
     */
    public static void forLoop(int[] arr) {
        System.out.println("--- Standard For Loop ---");
        if (arr == null) {
            System.out.println("Array is null, skipping.");
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.printf("Index: %d | Value: %d%n", i, arr[i]);
        }
        System.out.println();
    }

    // useful for iterating objects which implements iterable interface
    public static void forEachLoop(int[] arr) {
        System.out.println("--- Enhanced For Loop (For-Each) ---");
        if (arr == null) return;

        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("\n");
    }

    /**
     * While Loop: Best when the number of iterations is unknown.
     */
    public static void whileLoop(int[] arr) {
        System.out.println("--- While Loop ---");
        if (arr == null) return;

        int i = 0;
        while (i < arr.length) {
            System.out.println("Processing index: " + i);
            i++;
        }
        System.out.println();
    }

    /**
     * Do-While Loop: Guaranteed to execute at least once.
     */
    public static void doWhileLoop(int[] arr) {
        System.out.println("--- Do-While Loop ---");
        int i = 0;

        // Note: If arr is empty, this will throw an ArrayIndexOutOfBoundsException
        // because the block executes BEFORE the condition check.
        if (arr == null || arr.length == 0) {
            System.out.println("Array empty or null, skipping do-while to avoid Exception.");
            return;
        }

        do {
            System.out.println("Executing at least once: " + arr[i]);
            i++;
        } while (i < arr.length);
        System.out.println();
    }
}