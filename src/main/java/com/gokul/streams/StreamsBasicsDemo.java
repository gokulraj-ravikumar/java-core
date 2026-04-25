package com.gokul.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Streams fundamentals: intro, style comparison, stream creation, and operation types.
 */
public class StreamsBasicsDemo {

    public static void main(String[] args) {
        printTitle("Java Streams - Basics");

        introduction();
        imperativeVsDeclarative();
        creatingStreams();
        intermediateVsTerminal();

        printTitle("Streams basics demo complete");
    }

    private static void introduction() {
        printSection("Introduction");
        System.out.println("Stream API processes collections declaratively.");
        System.out.println("It supports pipelines: source -> intermediate ops -> terminal op.");
    }

    private static void imperativeVsDeclarative() {
        printSection("Imperative vs Declarative (Functional) Programming");

        List<String> names = Arrays.asList("gokul", "anu", "rahul", "riya");

        System.out.println("Imperative result:");
        for (String name : names) {
            if (name.length() >= 4) {
                String upper = name.toUpperCase();
                System.out.println("  " + upper);
            }
        }

        System.out.println("Declarative stream result:");
        names.stream()
                .filter(name -> name.length() >= 4)
                .map(String::toUpperCase)
                .forEach(name -> System.out.println("  " + name));
    }

    private static void creatingStreams() {
        printSection("Creating a Stream");

        Stream<String> fromValues = Stream.of("A", "B", "C");
        System.out.println("From values count: " + fromValues.count());

        List<Integer> numbers = Arrays.asList(10, 20, 30);
        System.out.println("From collection sum: " + numbers.stream().mapToInt(Integer::intValue).sum());

        int sumFromArray = Arrays.stream(new int[]{1, 2, 3, 4}).sum();
        System.out.println("From array sum: " + sumFromArray);

        long iterateCount = Stream.iterate(1, n -> n + 2).limit(5).count();
        System.out.println("From iterate count (limited): " + iterateCount);

        int generatedTotal = Stream.generate(() -> 5).limit(3).mapToInt(Integer::intValue).sum();
        System.out.println("From generate total (limited): " + generatedTotal);

        int rangeSum = IntStream.rangeClosed(1, 5).sum();
        System.out.println("From IntStream rangeClosed sum: " + rangeSum);
    }

    private static void intermediateVsTerminal() {
        printSection("Intermediate vs Terminal Operations");

        List<String> words = Arrays.asList("java", "stream", "api", "notes");

        System.out.println("Intermediate ops: map, filter, sorted, distinct, skip, limit, peek");
        System.out.println("Terminal ops: forEach, collect, count, reduce, findFirst, anyMatch");

        long count = words.stream()
                .filter(word -> word.length() > 3) // intermediate
                .map(String::toUpperCase)          // intermediate
                .count();                           // terminal

        System.out.println("Pipeline terminal count result: " + count);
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

