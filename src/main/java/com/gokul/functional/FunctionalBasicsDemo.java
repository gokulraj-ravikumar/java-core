package com.gokul.functional;

import java.util.function.BiFunction;
import java.util.function.Consumer;

/**
 * Shows how Java moved from anonymous classes to lambdas.
 */
public class FunctionalBasicsDemo {

    public static void main(String[] args) {
        printTitle("Functional Interfaces, Anonymous Class, Lambda");

        introduction();
        functionalInterfaceBasics();
        hierarchyAnonymousToLambda();

        printTitle("Functional basics demo complete");
    }

    private static void introduction() {
        printSection("Introduction");
        System.out.println("Functional programming in Java is built around single-abstract-method interfaces.");
        System.out.println("Flow: Functional Interface -> Anonymous Inner Class -> Lambda -> Method Reference.");
    }

    private static void functionalInterfaceBasics() {
        printSection("Functional Interfaces");

        NoArgVoidAction action = () -> System.out.println("No parameter, void return");
        OneArgVoidAction<String> printer = text -> System.out.println("One parameter: " + text);
        TwoArgReturnAction<Integer, Integer, Integer> add = (a, b) -> a + b;

        action.run();
        printer.run("Hello");
        System.out.println("Two parameters, non-void return: " + add.run(10, 20));
    }

    private static void hierarchyAnonymousToLambda() {
        printSection("Anonymous Inner Class -> Lambda (Equivalent forms)");

        // 1) No parameter, void return
        Runnable noParamAnonymous = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous: no-parameter action");
            }
        };
        Runnable noParamLambda = () -> System.out.println("Lambda: no-parameter action");

        noParamAnonymous.run();
        noParamLambda.run();

        // 2) One parameter, void return
        Consumer<String> oneParamAnonymous = new Consumer<String>() {
            @Override
            public void accept(String value) {
                System.out.println("Anonymous consumed: " + value);
            }
        };
        Consumer<String> oneParamLambda = value -> System.out.println("Lambda consumed: " + value);

        oneParamAnonymous.accept("Gokul");
        oneParamLambda.accept("Gokul");

        // 3) Two parameters, non-void return
        BiFunction<Integer, Integer, Integer> twoParamAnonymous = new BiFunction<Integer, Integer, Integer>() {
            @Override
            public Integer apply(Integer x, Integer y) {
                return x + y;
            }
        };
        BiFunction<Integer, Integer, Integer> twoParamLambda = (x, y) -> x + y;

        System.out.println("Anonymous sum: " + twoParamAnonymous.apply(3, 7));
        System.out.println("Lambda sum: " + twoParamLambda.apply(3, 7));

        // 4) Multiple statements before return
        TwoArgReturnAction<Integer, Integer, Integer> detailedLambda = (x, y) -> {
            int base = x + y;
            int bonus = 5;
            return base + bonus;
        };
        System.out.println("Lambda with block body: " + detailedLambda.run(5, 6));
    }

    private static void printTitle(String title) {
        System.out.println("\n========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void printSection(String section) {
        System.out.println("\n--- " + section + " ---");
    }

    @FunctionalInterface
    private interface NoArgVoidAction {
        void run();
    }

    @FunctionalInterface
    private interface OneArgVoidAction<T> {
        void run(T value);
    }

    @FunctionalInterface
    private interface TwoArgReturnAction<T, U, R> {
        R run(T first, U second);
    }
}

