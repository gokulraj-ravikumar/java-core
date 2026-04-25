package com.gokul.functional;

import java.util.function.Supplier;

/**
 * Covers variable capture and 'this' scope differences.
 */
public class LambdaScopeAndCaptureDemo {

    private final String name = "OuterFunctionalClass";

    public static void main(String[] args) {
        LambdaScopeAndCaptureDemo demo = new LambdaScopeAndCaptureDemo();

        printTitle("Variable Capture and 'this' Scope");
        demo.variableCapture();
        demo.thisScopeDifference();
        printTitle("Scope and capture demo complete");
    }

    private void variableCapture() {
        printSection("Variable Capture (Effectively Final)");

        int base = 10; // effectively final
        Supplier<Integer> addBase = () -> base + 5;

        System.out.println("Captured base + 5 = " + addBase.get());
        System.out.println("Captured local variables in lambda must be final/effectively final.");

        final int[] mutableHolder = {0};
        Runnable increment = () -> mutableHolder[0]++;
        increment.run();
        increment.run();

        System.out.println("Mutable holder after 2 increments: " + mutableHolder[0]);
    }

    private void thisScopeDifference() {
        printSection("Difference of 'this' in Anonymous Class vs Lambda");

        Runnable anonymous = new Runnable() {
            private final String name = "AnonymousInnerClass";

            @Override
            public void run() {
                System.out.println("Anonymous this class: " + this.getClass().getName());
                System.out.println("Anonymous field 'name': " + this.name);
            }
        };

        Runnable lambda = () -> {
            System.out.println("Lambda this class: " + this.getClass().getName());
            System.out.println("Lambda accesses outer field 'name': " + this.name);
        };

        anonymous.run();
        lambda.run();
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

