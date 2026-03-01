package com.gokul.collections;

import java.util.*;

/**
 * Essential Map Reference.
 * Implementations: HashMap, LinkedHashMap, TreeMap.
 */
public class MapDemo {

    public static void main(String[] args) {
        hashMapExample();
        linkedHashMapExample();
        treeMapExample();
        usefulMapMethods();
        mapMethodsAdv();
    }

    /**
     * HASHMAP
     * Best for: General purpose $O(1)$ lookups.
     * Order: No guaranteed order.
     */
    public static void hashMapExample() {
        System.out.println("--- HashMap (Fastest, Unordered) ---");
        Map<String, Integer> map = new HashMap<>();

        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Cherry", 15);
        map.put(null, 0); // Allows one null key

        System.out.println("Apple count: " + map.get("Apple"));
        System.out.println("Map Content: " + map);
        System.out.println();
    }

    /**
     * LINKEDHASHMAP
     * Best for: LRU Caches or maintaining insertion order.
     * Order: Insertion order.
     */
    public static void linkedHashMapExample() {
        System.out.println("--- LinkedHashMap (Insertion Order) ---");
        Map<String, Integer> map = new LinkedHashMap<>(); // Note: Key uniqueness is maintained
        map.put("Zebra", 1);
        map.put("Alpha", 2);
        map.put("Mango", 3);

        // Will always print in the order: Zebra, Alpha, Mango
        System.out.println("LinkedHashMap: " + map);
        System.out.println();
    }

    /**
     * TREEMAP
     * Best for: Sorted keys or range-based lookups.
     * Performance: $O(\log n)$ (Red-Black Tree).
     */
    public static void treeMapExample() {
        System.out.println("--- TreeMap (Sorted by Keys) ---");
        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(101, "John");
        map.put(105, "Alice");
        map.put(103, "Bob");

        System.out.println("Sorted Map: " + map); // [101, 103, 105]

        // Range Methods (Exclusive to TreeMap)
        System.out.println("First Key: " + map.firstKey());
        System.out.println("Floor Key (104): " + map.floorKey(104)); // 103
        System.out.println();
    }

    /**
     * IMPORTANT JAVA 8+ METHODS
     * Essential for clean DSA/LLD code.
     */
    public static void usefulMapMethods() {
        System.out.println("--- Useful Map Methods ---");
        Map<String, Integer> counts = new HashMap<>();

        // 1. getOrDefault: Avoids null checks
        int value = counts.getOrDefault("Unknown", 0);

        // 2. putIfAbsent: Adds only if key doesn't exist
        counts.putIfAbsent("Java", 100);

        // 3. computeIfAbsent: Ideal for Frequency Maps or Grouping
        // LLD Example: List of bookings per user
        Map<String, List<String>> userBookings = new HashMap<>();
        userBookings.computeIfAbsent("UserA", k -> new ArrayList<>()).add("Booking1");

        // 4. replaceAll: Update all values
        counts.replaceAll((k, v) -> v + 10);

        // 5. Iterating (Modern EntrySet)
        counts.forEach((k, v) -> System.out.println(k + " -> " + v));
    }

    public static void mapMethodsAdv() {

        Map<String, Integer> map = new HashMap<>();
        map.put("Apple", 10);
        map.put("Banana", 20);

        // 1. ENTRYSET: The most efficient way to iterate
        // Avoid using map.keySet() + map.get(key) inside a loop (it's O(n) lookups)
        System.out.println("--- Iterating via EntrySet ---");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " | Value: " + entry.getValue());

            // You can also modify values during iteration safely via entry.setValue()
            if (entry.getKey().equals("Apple")) {
                entry.setValue(entry.getValue() + 5);
            }
        }

        // 2. FREQUENCY MAPPING (The DSA favorite)
        String[] words = {"java", "python", "java", "cpp", "python", "java"};
        Map<String, Integer> freqMap = new HashMap<>();

        for (String w : words) {
            // Option A: getOrDefault (The most common way)
            freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);

            // Option B: merge (Even cleaner - handles the 'if exists add 1, else set 1' logic)
            // freqMap.merge(w, 1, Integer::sum);
        }

        // 3. COMPUTE IF ABSENT (The LLD/Grouping favorite)
        // Scenario: Grouping students by their Grade
        Map<String, List<String>> grades = new HashMap<>();

        // This replaces the old: if(!map.contains(k)) map.put(k, new ArrayList());
        grades.computeIfAbsent("Grade-A", k -> new ArrayList<>()).add("Alice");
        grades.computeIfAbsent("Grade-A", k -> new ArrayList<>()).add("Bob");

        // 4. PUT IF ABSENT (Security/Initialization)
        // Only puts if the key is missing or mapped to null
        map.putIfAbsent("Orange", 30);

        // 5. COMPUTE (Updating based on current value)
        // Useful for complex arithmetic updates
        map.compute("Apple", (key, val) -> (val == null) ? 0 : val * 2);

        // 6. REMOVE WITH CONDITION
        // Only removes if the key is "Banana" AND the value is exactly 20
        boolean wasRemoved = map.remove("Banana", 20);

        // 7. MULTI-VALUE REPLACEMENT
        // Update all prices by 10%
        map.replaceAll((key, val) -> val + (val / 10));

        // 8. FOR EACH (Functional Style)
        map.forEach((k, v) -> System.out.println(k + " costs " + v));
    }
}

