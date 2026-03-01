package com.gokul.collections;

import java.util.Queue;
import java.util.ArrayDeque;

/**
 * Essential Queue Reference (FIFO: First-In-First-Out).
 * Best Practice: Use the 'Safe' methods (offer, poll, peek) for LLD.
 */
public class QueueDemo {

    public static void main(String[] args) {
        // Implementation choice:
        // 1. ArrayDeque (Faster, preferred for most cases)
        // 2. LinkedList (Better if you need to store nulls or use List features)
        Queue<String> queue = new ArrayDeque<>();

        // --- 1. INSERTION (EnQueue) ---
        queue.add("Task 1");          // Throws IllegalStateException if no space
        queue.offer("Task 2");        // Returns false if no space (Safe)

        // --- 2. REMOVAL (DeQueue) ---
        // Removes and returns the head of the queue
        String val1 = queue.remove(); // Throws NoSuchElementException if empty
        String val2 = queue.poll();   // Returns null if empty (Safe)

        // --- 3. INSPECTION (Front) ---
        // Returns the head without removing it
        String head1 = queue.element(); // Throws NoSuchElementException if empty
        String head2 = queue.peek();    // Returns null if empty (Safe)

        // --- 4. UTILITIES ---
        int size = queue.size();
        boolean isEmpty = queue.isEmpty();
        boolean contains = queue.contains("Task 1");

        System.out.println("Remaining Queue: " + queue);
    }
}