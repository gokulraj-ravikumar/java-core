package com.gokul.collections;

import java.util.*;

/**
 * Essential Collections Utility Reference.
 * Covers: Sorting, Searching, Synchronization, Unmodifiable Views, and Common Algorithms.
 */
public class CollectionsUtilityDemo {

    public static void main(String[] args) {

        // Setup initial data
        List<String> list = new ArrayList<>(Arrays.asList("Java", "Python", "C++", "Go", "Rust"));
        System.out.println("Original: " + list);

        // 1. SORTING & REVERSING
        Collections.sort(list); // Natural Order (Lexicographical for String)
        System.out.println("Sorted: " + list);

        Collections.reverse(list); // In-place Reversal
        System.out.println("Reversed: " + list);

        // 2. SEARCHING (Binary Search)
        // Note: The list MUST be sorted before calling binarySearch!
        Collections.sort(list);
        int index = Collections.binarySearch(list, "Python");
        System.out.println("Found 'Python' at index: " + index);

        // 3. MIN & MAX
        // Finds min/max based on natural ordering or custom comparator
        String min = Collections.min(list);
        String max = Collections.max(list);
        System.out.println("Min: " + min + " | Max: " + max);

        // 4. SHUFFLING (Randomization)
        // Useful for: Generating random test cases, card games
        Collections.shuffle(list);
        System.out.println("Shuffled: " + list);

        // 5. UNMODIFIABLE WRAPPERS (Immutability)
        // Best Practice: Return this from your API/Service layer to prevent external modification.
        List<String> readOnlyList = Collections.unmodifiableList(list);
//         readOnlyList.add("New"); // Throws UnsupportedOperationException

        // 6. SYNCHRONIZED WRAPPERS (Thread Safety)
        // Legacy way to make a collection thread-safe.
        // Modern approach: Use ConcurrentHashMap or CopyOnWriteArrayList.
        List<String> syncList = Collections.synchronizedList(new ArrayList<>());
        Set<String> syncSet = Collections.synchronizedSet(new HashSet<>());
        Map<String, String> syncMap = Collections.synchronizedMap(new HashMap<>());

        // 7. FREQUENCY & DISJOINT
        int freq = Collections.frequency(list, "Java"); // Count occurrences

        List<String> otherList = Arrays.asList("Swift", "Kotlin");
        boolean isDisjoint = Collections.disjoint(list, otherList); // True if no elements in common
        System.out.println("Disjoint (No common elements)? " + isDisjoint);

        // 8. SINGLETONS (Memory Optimization)
        // Creates an immutable set containing only one element.
        // Use case: When an API requires a Set<T> but you only have one object.
        Set<String> oneItemSet = Collections.singleton("OnlyMe");

        // 9. EMPTY COLLECTIONS (Null Safety)
        // Use case: Return these instead of 'null' to avoid NullPointerExceptions in client code.
        List<String> emptyList = Collections.emptyList();
        Set<String> emptySet = Collections.emptySet();
        Map<String, String> emptyMap = Collections.emptyMap();
    }
}