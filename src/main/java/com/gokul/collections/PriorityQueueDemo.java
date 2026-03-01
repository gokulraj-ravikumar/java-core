package com.gokul.collections;

import java.util.*;

/**
 * Advanced PriorityQueue Reference.
 * Covers: Custom Comparators, Lambda logic, and Map-based sorting.
 */
public class PriorityQueueDemo {

    public static void main(String[] args) {
        // 1. Min and Max Heaps:
        // DEFAULT: MIN-HEAP (Smallest element at head)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        minHeap.offer(50);
        minHeap.offer(10);
        minHeap.offer(30);

        System.out.println("Head of Min-Heap: " + minHeap.peek()); // 10
        System.out.println("Removed: " + minHeap.poll());         // 10 removed, next smallest is 30

        // MAX-HEAP (Largest element at head)
        // Using Collections.reverseOrder() or a custom lambda
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.offer(10);
        maxHeap.offer(50);
        maxHeap.offer(30);

        System.out.println("Head of Max-Heap: " + maxHeap.peek()); // 50

        // 2. SORTING MAP KEYS USING PRIORITY QUEUE
        // Scenario: Sort Map keys based on their Integer values
        Map<String, Integer> fruitCounts = new HashMap<>();
        fruitCounts.put("Apple", 50);
        fruitCounts.put("Banana", 20);
        fruitCounts.put("Cherry", 80);

        // ASCENDING ORDER based on Map Values
        PriorityQueue<String> ascPq = new PriorityQueue<>((a, b) -> fruitCounts.get(a) - fruitCounts.get(b));
        // or:
        // PriorityQueue<String> ascPq = new PriorityQueue<>(Comparator.comparingInt(fruitCounts::get));
        ascPq.addAll(fruitCounts.keySet());

        System.out.print("Keys sorted by value (ASC): ");
        while(!ascPq.isEmpty()) {
            System.out.print(ascPq.poll() + " "); // Banana Apple Cherry
        }
        System.out.println();

        // DESCENDING ORDER based on Map Values
        PriorityQueue<String> descPq = new PriorityQueue<>((a, b) -> fruitCounts.get(b) - fruitCounts.get(a));
        descPq.addAll(fruitCounts.keySet());

        System.out.print("Keys sorted by value (DESC): ");
        while(!descPq.isEmpty()) {
            System.out.print(descPq.poll() + " "); // Cherry Apple Banana
        }
        System.out.println("\n");


        // 3. CUSTOM CLASS WITH MULTI-LEVEL COMPARATOR (Lambda)

        // Example 1: Priority based on Task difficulty
        PriorityQueue<Task> taskQueue = new PriorityQueue<>(Comparator.comparingInt(t -> t.priority));

        // for reversed order:
        // Logic: Sort by priority, then reverse the entire comparator
//        PriorityQueue<Task> taskQueue = new PriorityQueue<>(
//                Comparator.comparingInt((Task t) -> t.priority).reversed() // here we have to mention as (Task t) due to method chaining
//        );

        // Manual Lambda
        // Standard (Asc): (t1, t2) -> t1.priority - t2.priority
        // Descending: (t1, t2) -> t2.priority - t1.priority
        // PriorityQueue<Task> taskQueue = new PriorityQueue<>((t1, t2) -> t2.priority - t1.priority);

        taskQueue.offer(new Task("Fix Bug", 1));     // High Priority
        taskQueue.offer(new Task("Write Docs", 3));   // Low Priority

        System.out.println("Next Task: " + taskQueue.poll().name); // Fix Bug

        // Example 2:
        // Scenario: LLD for a "Patient Triage System"
        // Order by: 1. Severity (High to Low), then 2. Name (Alphabetical)
        PriorityQueue<Patient> triage = new PriorityQueue<>((p1, p2) -> {
            if (p2.severity != p1.severity) {
                return p2.severity - p1.severity; // Higher severity first
            }
            return p1.name.compareTo(p2.name); // Alphabetical if severity is equal
        });

        triage.offer(new Patient("John", 2));
        triage.offer(new Patient("Alice", 5)); // Urgent
        triage.offer(new Patient("Bob", 2));



        System.out.println("--- Patient Triage Order ---");
        while(!triage.isEmpty()) {
            Patient p = triage.poll();
            System.out.println(p.name + " (Severity: " + p.severity + ")");
        }


    }

    static class Task {
        String name;
        int priority;
        Task(String n, int p) { this.name = n; this.priority = p; }
    }

    static class Patient {
        String name;
        int severity;
        Patient(String name, int severity) {
            this.name = name;
            this.severity = severity;
        }
    }
}