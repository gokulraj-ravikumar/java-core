package com.gokul.collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

/**
 * Essential Stack Reference (LIFO: Last-In-First-Out).
 * Note: While 'java.util.Stack' exists, 'ArrayDeque' is preferred for better performance.
 */
public class StackDemo {

    public static void main(String[] args) {
        legacyStack();
        modernStack();
    }

    /**
     * The Legacy Approach (Not recommended for high-performance LLD)
     */
    public static void legacyStack() {
        System.out.println("--- Legacy java.util.Stack ---");
        Stack<String> stack = new Stack<>();

        // Basic Operations
        stack.push("Action 1");         // Add to top
        stack.push("Action 2");

        System.out.println("Top element (peek): " + stack.peek());
        System.out.println("Popped: " + stack.pop());              // Removes and returns top

        // Search: 1-based position from the top
        int position = stack.search("Action 1");
        System.out.println("Position of 'Action 1' from top: " + position);
        System.out.println();
    }

    /**
     * The Modern SDE Approach (Best for DSA and LLD)
     * ArrayDeque is not synchronized, making it much faster than Stack/Vector.
     */
    public static void modernStack() {
        System.out.println("--- Modern Deque as a Stack ---");

        // Using Deque interface to restrict behavior to Stack principles
        Deque<Integer> stack = new ArrayDeque<>();

        stack.pop();
        // 1. PUSH - O(1)
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // 2. PEEK - O(1) (Look at top without removing)
        if (!stack.isEmpty()) {
            System.out.println("Top: " + stack.peek());
        }

        // 3. POP - O(1) (Remove and return top)
        // Warning: Throws NoSuchElementException if empty
        Integer val = stack.pop();
        System.out.println("Removed: " + val);

        // 4. SIZE & EMPTY
        System.out.println("Current Size: " + stack.size());
        System.out.println("Is empty? " + stack.isEmpty());

        // 5. SEARCHING (Linear O(n))
        boolean exists = stack.contains(10);
        System.out.println("Contains 10? " + exists);
    }
}