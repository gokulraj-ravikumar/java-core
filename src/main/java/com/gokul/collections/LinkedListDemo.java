package com.gokul.collections;

import java.util.*;

/**
 * Comprehensive LinkedList Reference.
 * Implements: List, Queue, Deque (Double-Ended Queue).
 * * SDE Practice: Program to the interface (List/Queue/Deque) to keep code decoupled.
 */
public class LinkedListDemo {

    public static void main(String[] args) {

        // 1. LIST INTERFACE (Index-based operations)
        // Best for: General purpose where sequential access is common.
        List<String> list = new LinkedList<>();
        list.addFirst("a"); // add first
        list.addLast("b"); // add to end
        list.add("Java");                // Add to end
        list.add(1, "Python");           // Add at index
        list.get(0);                     // O(n) traversal
        list.set(1, "C#");               // Replace
        String removed = list.removeFirst();
        list.remove(0);                  // Remove by index
        list.remove("C#");               // Remove by object


        // 2. QUEUE INTERFACE (FIFO: First-In-First-Out)
        // Best for: BFS, Task Scheduling, Message Queues.
        Queue<String> queue = new LinkedList<>();

        // --- Insertion ---
        queue.add("User1");              // Throws Exception if full (rare for LinkedList)
        queue.offer("User2");            // Returns false if full (Safe)

        // --- Removal ---
        queue.remove();                  // Throws Exception if empty
        String head = queue.poll();      // Returns null if empty (Safe)

        // --- Inspection ---
        queue.element();                 // Throws Exception if empty
        String next = queue.peek();      // Returns null if empty (Safe)


        // 3. DEQUE INTERFACE (Double-Ended Queue)
        // Best for: Sliding Window, Undo/Redo, Work-stealing algorithms.
        // Note: it is better to use ArrayDeque<>() for memory efficiency
        Deque<String> deque = new LinkedList<>();

        // --- Head Operations ---
        deque.addFirst("H1");            // Throws Exception
        deque.offerFirst("H2");          // Safe
        deque.removeFirst();             // Throws Exception
        deque.pollFirst();               // Safe
        deque.getFirst();                // Throws Exception
        deque.peekFirst();               // Safe

        // --- Tail Operations ---
        deque.addLast("T1");             // Throws Exception
        deque.offerLast("T2");           // Safe
        deque.removeLast();              // Throws Exception
        deque.pollLast();                // Safe
        deque.getLast();                 // Throws Exception
        deque.peekLast();                // Safe


        // 4. STACK BEHAVIOR (LIFO: Last-In-First-Out)
        // Note: Use Deque for Stacks in Java (Stack class is legacy/obsolete).
        Deque<String> stack = new LinkedList<>();

        stack.push("Page1");             // Same as addFirst()
        String top = stack.peek();       // Same as peekFirst()
        String popped = stack.pop();     // Same as removeFirst() (Throws Exception if empty)


        // 5. BULK & UTILITY
        boolean contains = list.contains("Java");
        int size = list.size();
        list.clear();
    }
}