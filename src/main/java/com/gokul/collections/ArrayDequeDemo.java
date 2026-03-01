package com.gokul.collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * Essential ArrayDeque Reference.
 * Implements: Queue, Deque.
 * * Performance: O(1) for all head/tail operations.
 * Use Case: Faster than Stack for LIFO and faster than LinkedList for FIFO.
 * Limitation: Does NOT allow null elements; does NOT support index-based access.
 */
public class ArrayDequeDemo {

    public static void main(String[] args) {

        // 1. AS A STACK (LIFO - Last In First Out)
        // Best practice: Use Deque reference. Preferred over java.util.Stack.
        Deque<String> stack = new ArrayDeque<>();

        stack.push("Base Layer");       // Adds to head
        stack.push("Top Layer");        // Adds to head

        System.out.println("Stack Top: " + stack.peek()); // "Top Layer"
        stack.pop();                    // Removes from head



        // 2. AS A QUEUE (FIFO - First In First Out)
        // Preferred for BFS (Breadth First Search) in DSA.
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(101);               // Adds to tail
        queue.offer(102);               // Adds to tail

        System.out.println("Queue Front: " + queue.peek()); // 101
        queue.poll();                   // Removes from head

        // 3. AS A DEQUE (Double-Ended Queue)
        // Useful for Slidng Window DSA problems or Undo/Redo LLD.
        Deque<String> deque = new ArrayDeque<>();

        // Additions
        deque.addFirst("Priority Task");
        deque.addLast("Normal Task");
        deque.offerFirst("Urgent");      // Safe version (returns false if restricted)
        deque.offerLast("Background");

        // Removals
        deque.pollFirst();              // Removes from front
        deque.pollLast();               // Removes from back

        // Inspections
        deque.peekFirst();
        deque.peekLast();



        // 4. UTILITIES
        int size = deque.size();
        boolean exists = deque.contains("Normal Task");
        deque.clear();
    }
}