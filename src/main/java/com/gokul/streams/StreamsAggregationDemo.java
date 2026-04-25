package com.gokul.streams;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Stream terminal aggregations: reduce, collectors, grouping, partitioning, primitive streams.
 */
public class StreamsAggregationDemo {

    public static void main(String[] args) {
        printTitle("Java Streams - Aggregation");

        simpleReducers();
        reducingStream();
        collectorsDemo();
        groupingElements();
        partitioningElements();
        primitiveStreams();
        summary();

        printTitle("Streams aggregation demo complete");
    }

    private static void simpleReducers() {
        printSection("Simple Reducers");

        List<Integer> scores = Arrays.asList(42, 55, 63, 70, 88);

        long count = scores.stream().count();
        int min = scores.stream().min(Integer::compareTo).orElse(-1);
        int max = scores.stream().max(Integer::compareTo).orElse(-1);
        boolean anyAbove80 = scores.stream().anyMatch(score -> score > 80);

        System.out.println("count = " + count + ", min = " + min + ", max = " + max + ", anyAbove80 = " + anyAbove80);
    }

    private static void reducingStream() {
        printSection("Reducing a Stream (reduce)");

        List<Integer> values = Arrays.asList(1, 2, 3, 4, 5);

        int sumWithIdentity = values.stream().reduce(0, Integer::sum);
        Optional<Integer> productWithoutIdentity = values.stream().reduce((a, b) -> a * b);

        System.out.println("Sum with identity: " + sumWithIdentity);
        System.out.println("Product without identity: " + productWithoutIdentity.orElse(0));
    }

    private static void collectorsDemo() {
        printSection("Collectors");

        List<String> skills = Arrays.asList("java", "sql", "java", "docker", "sql", "kafka");

        List<String> upper = skills.stream().map(String::toUpperCase).collect(Collectors.toList());
        Set<String> unique = skills.stream().collect(Collectors.toSet());
        String joined = skills.stream().distinct().collect(Collectors.joining(", "));
        Map<String, Long> frequency = skills.stream()
                .collect(Collectors.groupingBy(skill -> skill, Collectors.counting()));

        System.out.println("toList: " + upper);
        System.out.println("toSet: " + unique);
        System.out.println("joining: " + joined);
        System.out.println("frequency map: " + frequency);
    }

    private static void groupingElements() {
        printSection("Grouping Elements (groupingBy)");

        List<Employee> employees = Arrays.asList(
                new Employee("Gokul", "Engineering", 90000),
                new Employee("Anu", "Engineering", 85000),
                new Employee("Meera", "HR", 60000),
                new Employee("Ravi", "Finance", 70000)
        );

        Map<String, List<Employee>> byDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::department));

        Map<String, Double> avgSalaryByDepartment = employees.stream().collect(
                Collectors.groupingBy(Employee::department, Collectors.averagingDouble(Employee::salary)));

        System.out.println("Grouped by department: " + byDepartment);
        System.out.println("Average salary by department: " + avgSalaryByDepartment);
    }

    private static void partitioningElements() {
        printSection("Partitioning Elements (partitioningBy)");

        List<Integer> numbers = Arrays.asList(10, 11, 12, 13, 14, 15);
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
                .collect(Collectors.partitioningBy(number -> number % 2 == 0));

        System.out.println("Even partition: " + partitioned.get(true));
        System.out.println("Odd partition: " + partitioned.get(false));
    }

    private static void primitiveStreams() {
        printSection("Primitive Type Streams");

        int intSum = IntStream.rangeClosed(1, 5).sum();

        double average = IntStream.of(10, 20, 30, 40)
                .average()
                .orElse(0.0);

        DoubleSummaryStatistics stats = IntStream.of(2, 4, 6, 8)
                .asDoubleStream()
                .summaryStatistics();

        System.out.println("IntStream sum: " + intSum);
        System.out.println("IntStream average: " + average);
        System.out.println("Summary stats: " + stats);
    }

    private static void summary() {
        printSection("Summary");
        System.out.println("Use intermediate ops to shape data and terminal ops to produce results.");
        System.out.println("Use reduce for custom aggregation and collectors for common grouping/reporting.");
        System.out.println("Use primitive streams for numeric performance and convenience operations.");
    }

    private static void printTitle(String title) {
        System.out.println("\n========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void printSection(String section) {
        System.out.println("\n--- " + section + " ---");
    }

    private record Employee(String name, String department, double salary) {
    }
}

