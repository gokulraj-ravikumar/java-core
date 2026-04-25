package com.gokul.collections;

import java.util.*;

/**
 * Essential ArrayList Reference for DSA & LLD.
 */
public class ArrayListDemo {

    public static void main(String[] args) {
        // Initialization (Common in DSA)
        List<Integer> list = new ArrayList<>();


        // 1. ADDING (O(1) average)
        list.add(10);                   // Add to end
        list.add(0, 5);                 // Add at index (O(n) - shifts elements)

        // 2. ACCESSING (O(1)) - Essential for index-based DSA
        int val = list.get(1);          // Get element at index 1

        // 3. UPDATING (O(1))
        list.set(1, 20);                // Replace value at index 1

        // 4. REMOVING (O(n) - involves shifting)
        list.remove(list.size() - 1);   // Remove last (O(1) - useful for Backtracking)
        list.remove(Integer.valueOf(10)); // Remove by object (LLD: e.g., removing a specific Vehicle)

        // 5. SEARCHING (O(n))
        boolean exists = list.contains(20);
        int index = list.indexOf(20);

        // 6. SIZE & EMPTY (O(1))
        int size = list.size();
        boolean isEmpty = list.isEmpty();

        // 7. SORTING (O(n log n)) - Critical for DSA
        list.sort(null); // Natural order (ascending)
        list.sort(Collections.reverseOrder()); // Descending

        // 8. CONVERSIONS (Often needed to return results in DSA)
        // Convert to primitive array (Java 8+)
        int[] primitiveArr = list.stream().mapToInt(i -> i).toArray();

        // List from array (Fixed size)
        List<String> fromArr = Arrays.asList("A", "B", "C");

        // Immutable List (Java 9+) - Cannot be modified (add/remove/set will throw exception)
        List<String> immutableList = List.of("X", "Y", "Z");
        
        // List from array (Mutable)
        ArrayList<String> mutable = new ArrayList<>(Arrays.asList("A", "B"));

        // 9. BULK OPERATIONS (LLD: e.g., clear all floors in elevator)
        List<Integer> toAdd = List.of(100, 200);
        list.addAll(toAdd); // Efficiently add all elements from another collection
        list.clear();
    }
}