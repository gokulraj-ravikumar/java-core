package com.gokul.generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Advanced generics concepts with runnable examples.
 */
public class GenericsAdvancedDemo {

    public static void main(String[] args) {
        printTitle("Java Generics - Advanced Demo");

        boundedTypeParameters();
        typeErasure();
        comparableInterface();
        multipleTypeParameters();
        inheritanceWithGenerics();
        wildcards();
        summary();

        printTitle("Advanced generics demo complete");
    }

    private static void boundedTypeParameters() {
        printSection("Constraints (Bounded Type Parameters)");

        Integer maxInt = max(10, 25);
        String maxString = max("apple", "banana");

        System.out.println("Max Integer: " + maxInt);
        System.out.println("Max String: " + maxString);
    }

    private static void typeErasure() {
        printSection("Type Erasure");

        GenericBox<String> stringBox = new GenericBox<>("text");
        GenericBox<Integer> intBox = new GenericBox<>(123);

        boolean sameClassAtRuntime = stringBox.getClass() == intBox.getClass();
        System.out.println("Same runtime class for GenericBox<String> and GenericBox<Integer>: " + sameClassAtRuntime);
    }

    private static void comparableInterface() {
        printSection("Comparable Interface");

        List<ScoreCard> scores = new ArrayList<>();
        scores.add(new ScoreCard("Ravi", 88));
        scores.add(new ScoreCard("Meera", 95));
        scores.add(new ScoreCard("Asha", 91));

        Collections.sort(scores);
        System.out.println("Sorted scores (descending): " + scores);
    }

    private static void multipleTypeParameters() {
        printSection("Multiple Type Parameters");

        Pair<String, Integer> student = new Pair<>("Gokul", 101);
        Pair<Integer, String> status = new Pair<>(200, "OK");

        System.out.println("Student pair: " + student);
        System.out.println("Status pair: " + status);
    }

    private static void inheritanceWithGenerics() {
        printSection("Generic Classes and Inheritance");

        List<Integer> integers = Arrays.asList(1, 2, 3);
        List<? extends Number> numbers = integers;

        System.out.println("List<Integer> is not List<Number>, but can be used as List<? extends Number>");
        System.out.println("First number: " + numbers.get(0));
    }

    private static void wildcards() {
        printSection("Wildcards");

        List<Integer> integerValues = Arrays.asList(10, 20, 30);
        List<Double> doubleValues = Arrays.asList(1.5, 2.5);

        System.out.println("Sum from List<Integer>: " + sumNumbers(integerValues));
        System.out.println("Sum from List<Double>: " + sumNumbers(doubleValues));

        List<Number> numberBucket = new ArrayList<>();
        addDefaultIntegers(numberBucket);
        System.out.println("After adding via ? super Integer: " + numberBucket);
    }

    private static void summary() {
        printSection("Summary");
        System.out.println("Generics improve type safety, readability, and reuse.");
        System.out.println("Use bounds and wildcards to design flexible APIs.");
        System.out.println("Remember: type parameters are mostly compile-time only due to erasure.");
    }

    private static <T extends Comparable<T>> T max(T a, T b) {
        return (a.compareTo(b) >= 0) ? a : b;
    }

    private static double sumNumbers(List<? extends Number> values) {
        double sum = 0.0;
        for (Number value : values) {
            sum += value.doubleValue();
        }
        return sum;
    }

    private static void addDefaultIntegers(List<? super Integer> destination) {
        destination.add(100);
        destination.add(200);
    }

    private static void printTitle(String title) {
        System.out.println("\n========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void printSection(String section) {
        System.out.println("\n--- " + section + " ---");
    }

    private static final class GenericBox<T> {
        private final T value;

        private GenericBox(T value) {
            this.value = value;
        }

        private T get() {
            return value;
        }
    }

    private static final class Pair<K, V> {
        private final K key;
        private final V value;

        private Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return "(" + key + ", " + value + ")";
        }
    }

    private static final class ScoreCard implements Comparable<ScoreCard> {
        private final String name;
        private final int score;

        private ScoreCard(String name, int score) {
            this.name = name;
            this.score = score;
        }

        @Override
        public int compareTo(ScoreCard other) {
            return Integer.compare(other.score, this.score);
        }

        @Override
        public String toString() {
            return name + ":" + score;
        }
    }
}

