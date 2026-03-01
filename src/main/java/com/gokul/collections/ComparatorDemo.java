package com.gokul.collections;

import java.util.*;

/**
 * Essential Comparator Reference.
 * Covers: Legacy, Lambda, Method References, Multi-level Sorting, and Null Handling.
 */
public class ComparatorDemo {

    public static void main(String[] args) {
        List<Employee> employees = getBaseData();

        basicSorting(employees);
        reversedSorting(employees);

        // Multi-level sorting examples
        multiLevelWithAnonymousClass(employees);
        multiLevelWithLambda(employees);
        multiLevelModern(employees);

        handleNulls(employees);
    }

    /**
     * Demonstrates Legacy and Basic Lambda sorting (Single Criteria).
     */
    public static void basicSorting(List<Employee> employees) {
        System.out.println("--- Basic Sorting (Age Asc) ---");

        // 1. LEGACY APPROACH (Pre-Java 8)
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Integer.compare(e1.getAge(), e2.getAge());
            }
        });

        // 2. MODERN LAMBDA (Concise)
        employees.sort((e1, e2) -> Integer.compare(e1.getAge(), e2.getAge()));

        // 3. METHOD REFERENCE (Cleanest)
        employees.sort(Comparator.comparingInt(Employee::getAge));

        employees.forEach(System.out::println);
        System.out.println();
    }

    /**
     * Demonstrates how to reverse the sort order using legacy and modern styles.
     */
    public static void reversedSorting(List<Employee> employees) {
        System.out.println("--- Reversed Sorting (Age Desc) ---");

        // 1. LEGACY APPROACH
        // Logic: Swap the comparison order (e2 vs e1) or multiply by -1
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                // To reverse, we compare e2 to e1 instead of e1 to e2
                return Integer.compare(e2.getAge(), e1.getAge());
            }
        });

        // 2. LAMBDA APPROACH
        // Swapping the order in the lambda (b, a) instead of (a, b)
        employees.sort((e1, e2) -> Integer.compare(e2.getAge(), e1.getAge()));

        // 3. METHOD REFERENCE + REVERSED (SDE-2 Preferred)
        // Cleanest and most readable.
        // Note: (Employee e) is used here to help the compiler infer the type before calling .reversed()
        employees.sort(Comparator.comparingInt(Employee::getAge).reversed());

        // 4. COLLECTIONS UTILITY (Best for natural ordering like String/Integer)
        // employees.sort(Collections.reverseOrder()); // Used if Employee implemented Comparable

        employees.forEach(System.out::println);
        System.out.println();
    }

    /**
     * Multi-level sorting using Anonymous Class (Full Manual Logic).
     * Helps understand the "tie-breaker" mechanics.
     */
    public static void multiLevelWithAnonymousClass(List<Employee> employees) {
        System.out.println("--- Multi-level (Anonymous Class: Age Asc -> Salary Desc -> Name Asc) ---");

        employees.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                // Primary: Age
                int ageRes = Integer.compare(e1.getAge(), e2.getAge());
                if (ageRes != 0) return ageRes;

                // Secondary Tie-breaker: Salary (Desc)
                int salaryRes = Double.compare(e2.getSalary(), e1.getSalary());
                if (salaryRes != 0) return salaryRes;

                // Final Tie-breaker: Name
                return e1.getName().compareTo(e2.getName());
            }
        });

        employees.forEach(System.out::println);
        System.out.println();
    }

    /**
     * Multi-level sorting using Manual Lambda.
     */
    public static void multiLevelWithLambda(List<Employee> employees) {
        System.out.println("--- Multi-level (Manual Lambda Logic) ---");

        employees.sort((e1, e2) -> {
            int res = Integer.compare(e1.getAge(), e2.getAge());
            if (res == 0) res = Double.compare(e2.getSalary(), e1.getSalary()); // Salary Desc
            if (res == 0) res = e1.getName().compareTo(e2.getName());          // Name Asc
            return res;
        });

        employees.forEach(System.out::println);
        System.out.println();
    }

    /**
     * The SDE-2 Preferred Way: Chaining with Method References.
     */
    public static void multiLevelModern(List<Employee> employees) {
        System.out.println("--- Multi-level (Modern Chaining) ---");

        employees.sort(
                Comparator.comparingInt(Employee::getAge)
                        .thenComparing(Comparator.comparingDouble(Employee::getSalary).reversed())
                        .thenComparing(Employee::getName)
        );

        employees.forEach(System.out::println);
        System.out.println();
    }

    /**
     * Handling null elements in a list safely.
     */
    public static void handleNulls(List<Employee> employees) {
        System.out.println("--- Handling Nulls ---");
        employees.add(null); // Add a null for demonstration

        // nullsLast moves all null objects to the end to prevent NPE during sort
        employees.sort(Comparator.nullsLast(Comparator.comparing(Employee::getName)));

        employees.forEach(System.out::println);
        System.out.println();
    }

    private static List<Employee> getBaseData() {
        return new ArrayList<>(Arrays.asList(
                new Employee("John", 30, 50000),
                new Employee("Alice", 25, 70000),
                new Employee("Bob", 25, 60000),
                new Employee("Zack", 25, 60000)
        ));
    }

    static class Employee {
        String name;
        int age;
        double salary;

        Employee(String name, int age, double salary) {
            this.name = name;
            this.age = age;
            this.salary = salary;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public double getSalary() { return salary; }

        @Override
        public String toString() {
            return String.format("%-6s | Age: %d | Salary: %.0f", name, age, salary);
        }
    }
}