package com.gokul.collections;

import java.util.*;

/**
 * Essential Set Reference (Unique elements only).
 * Implementations: HashSet, LinkedHashSet, TreeSet.
 * * SDE Practice: Use Set interface as the reference type.
 */
public class SetDemo {

    public static void main(String[] args) {
        hashSetExample();
        linkedHashSetExample();
        treeSetExample();
        setOperationsExample();
    }

    /**
     * HASHSET
     * Best for: General purpose uniqueness where order doesn't matter.
     * Performance: O(1) for add, remove, and contains.
     */
    public static void hashSetExample() {
        System.out.println("--- HashSet (No Guaranteed Order) ---");
        Set<String> set = new HashSet<>();

        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java"); // Duplicate - will be ignored

        // Basic Operations
        boolean hasJava = set.contains("Java"); // O(1)
        set.remove("C++");

        System.out.println("HashSet content: " + set);
        System.out.println();
    }

    /**
     * LINKEDHASHSET
     * Best for: LLD features like "Recent Items" or "Breadcrumbs" where
     * uniqueness + insertion order is required.
     * Performance: O(1) (slightly slower than HashSet due to linked list overhead).
     */
    public static void linkedHashSetExample() {
        System.out.println("--- LinkedHashSet (Insertion Order) ---");
        Set<String> set = new LinkedHashSet<>();

        set.add("One");
        set.add("Two");
        set.add("Three");

        // Elements will always print in the order they were added
        System.out.println("LinkedHashSet content: " + set);
        System.out.println();
    }

    /**
     * TREESET
     * Best for: DSA problems requiring sorted unique elements or range queries.
     * Performance: O(log n) - Internally implemented using a Red-Black Tree.
     */
    public static void treeSetExample() {
        System.out.println("--- TreeSet (Sorted Order) ---");

        // 1. Natural Ordering (Ascending)
        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.addAll(List.of(50, 10, 40, 20));
        System.out.println("Sorted TreeSet: " + numbers); // [10, 20, 40, 50]

        // 2. Navigation Methods (Exclusive to TreeSet/NavigableSet)
        System.out.println("First: " + numbers.first());   // Smallest
        System.out.println("Last: " + numbers.last());     // Largest
        System.out.println("Floor(25): " + numbers.floor(25)); // <= 25 (returns 20)
        System.out.println("Ceiling(25): " + numbers.ceiling(25)); // >= 25 (returns 40)

        // 3. Custom Ordering (Descending)
        Set<String> descSet = new TreeSet<>(Collections.reverseOrder());
        descSet.add("Apple");
        descSet.add("Zebra");
        System.out.println("Descending TreeSet: " + descSet);
        System.out.println();
    }

    /**
     * SET OPERATIONS
     * Demonstrates Union, Intersection, and Difference.
     */
    public static void setOperationsExample() {
        System.out.println("--- Set Operations ---");
        Set<Integer> set1 = new HashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> set2 = new HashSet<>(List.of(4, 5, 6, 7, 8));

        // --- Union (set1 U set2) ---
        // To preserve original sets, we work on a copy.
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2); // Adds all elements from set2 into the union set.
        System.out.println("Union (set1 U set2): " + union);

        // --- Intersection (set1 ∩ set2) ---
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2); // Retains only the elements present in both sets.
        System.out.println("Intersection (set1 ∩ set2): " + intersection);

        // --- Difference (set1 - set2) ---
        Set<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2); // Removes elements of set2 from the difference set.
        System.out.println("Difference (set1 - set2): " + difference);
        System.out.println();
    }
}