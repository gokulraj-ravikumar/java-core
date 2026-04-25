package com.gokul.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Stream operations: map/filter/slice/sort/distinct/peek and Optional find operations.
 */
public class StreamsOperationsDemo {

    public static void main(String[] args) {
        printTitle("Java Streams - Operations");

        mappingElements();
        filteringElements();
        slicingStreams();
        sortingStreams();
        uniqueElements();
        peekingElements();
        findAndOptional();

        printTitle("Streams operations demo complete");
    }

    private static void mappingElements() {
        printSection("Mapping Elements");

        List<String> names = Arrays.asList("gokul", "anu", "rahul");
        List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList());

        System.out.println("Mapped to uppercase: " + upper);
    }

    private static void filteringElements() {
        printSection("Filtering Elements");

        List<Integer> numbers = Arrays.asList(3, 8, 10, 15, 20);
        List<Integer> evens = numbers.stream().filter(number -> number % 2 == 0).collect(Collectors.toList());

        System.out.println("Filtered evens: " + evens);
    }

    private static void slicingStreams() {
        printSection("Slicing Streams (skip/limit for pagination)");

        List<String> courses = Arrays.asList("Java", "Spring", "SQL", "Docker", "Kubernetes", "Kafka");

        int page = 2;
        int pageSize = 2;
        List<String> pagedCourses = courses.stream()
                .skip((long) (page - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());

        System.out.println("Page " + page + " with page size " + pageSize + ": " + pagedCourses);
    }

    private static void sortingStreams() {
        printSection("Sorting Streams");

        List<String> words = Arrays.asList("stream", "api", "java", "lambda");
        List<String> sorted = words.stream().sorted().collect(Collectors.toList());
        List<String> sortedByLengthDesc = words.stream()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .collect(Collectors.toList());

        System.out.println("Sorted natural: " + sorted);
        System.out.println("Sorted by length desc: " + sortedByLengthDesc);
    }

    private static void uniqueElements() {
        printSection("Getting Unique Elements (distinct)");

        List<Integer> values = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        List<Integer> unique = values.stream().distinct().collect(Collectors.toList());

        System.out.println("Unique values: " + unique);
    }

    private static void peekingElements() {
        printSection("Peeking Elements (peek)");

        List<String> result = Arrays.asList(" java ", " stream ", " api ").stream()
                .peek(value -> System.out.println("Original: '" + value + "'"))
                .map(String::trim)
                .peek(value -> System.out.println("Trimmed: '" + value + "'"))
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Final list: " + result);
    }

    private static void findAndOptional() {
        printSection("Finding Elements and Optional");
        System.out.println("Category: terminal short-circuit operations -> findFirst/findAny");

        List<String> names = Arrays.asList("Asha", "Ravi", "Kavin", "Anu");

        Optional<String> firstLongName = names.stream().filter(name -> name.length() > 4).findFirst();
        Optional<String> anyStartingWithA = names.stream().filter(name -> name.startsWith("A")).findAny();

        System.out.println("findFirst result: " + firstLongName.orElse("No match"));
        System.out.println("findAny result: " + anyStartingWithA.orElse("No match"));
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

