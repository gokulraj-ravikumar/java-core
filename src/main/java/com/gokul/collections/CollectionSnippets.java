package com.gokul.collections;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Common Collection Patterns for DSA & LLD.
 * This class serves as a cheat-sheet for frequent coding tasks.
 */
public class CollectionSnippets {

    public static void main(String[] args) {
        frequencyCounting();
        groupingAndGraphs();
        arrayConversions();
        sortingPatterns();
        topKPattern();
        safeReturn();
    }

    /**
     * 1. FREQUENCY COUNTING (The #1 DSA Pattern)
     * Used in: Valid Anagram, Top K Elements, character counts.
     */
    public static void frequencyCounting() {
        System.out.println("--- Frequency Counting ---");
        String[] words = {"apple", "banana", "apple", "cherry", "banana", "apple"};
        Map<String, Integer> freqMap = new HashMap<>();

        for (String w : words) {
            // Traditional SDE-1 way:
            // if (!freqMap.containsKey(w)) freqMap.put(w, 1);
            // else freqMap.put(w, freqMap.get(w) + 1);

            // SDE-2 Way (Cleaner):
            freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);

            // Java 8+ Way (Best for 'Merge' logic):
            // freqMap.merge(w, 1, Integer::sum);
        }
        System.out.println(freqMap); // {banana=2, cherry=1, apple=3}
    }

    /**
     * 2. GROUPING & GRAPHS (Adjacency Lists)
     * Used in: Graph problems (DFS/BFS), Group Anagrams.
     */
    public static void groupingAndGraphs() {
        System.out.println("\n--- Adjacency Lists / Grouping ---");
        // Scenario: Graph edges {1->2, 1->3, 2->4}
        int[][] edges = {{1, 2}, {1, 3}, {2, 4}};
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // The "Magic Line" for Graphs:
            // If 'u' exists, get list; if not, create new ArrayList, then add 'v'
            adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            // For Undirected Graph, add the reverse too:
            // adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }
        System.out.println("Graph: " + adjList);
    }

    /**
     * 3. ARRAY <-> LIST CONVERSIONS
     * Used in: Almost every input/output processing in LeetCode.
     */
    public static void arrayConversions() {
        System.out.println("\n--- Conversions ---");

        // A. Array to List
        String[] arr = {"A", "B", "C"};

        // Fixed-size list (backed by array - implies O(1) but no add/remove)
        List<String> fixedList = Arrays.asList(arr);

        // Modifiable list (Copies data) - Use this if you need to add elements later
        List<String> modifiableList = new ArrayList<>(Arrays.asList(arr));

        // B. List to Array
        // Old way: list.toArray(new String[list.size()]); // or list.toArray(new String[0])
        // Modern way (Java 11+):
        String[] resultArr = modifiableList.toArray(String[]::new);

        // C. Primitive Array (int[]) to List<Integer> (Tricky!)
        int[] nums = {1, 2, 3};
        // Arrays.asList(nums) creates a List<int[]> NOT List<Integer>!
        // Correct way using Streams:
        List<Integer> intList = Arrays.stream(nums).boxed().collect(Collectors.toList());

        // D. List<Integer> to int[]
        int[] primArray = intList.stream().mapToInt(i -> i).toArray();
    }

    /**
     * 4. SORTING PATTERNS
     * Used in: Meeting Rooms, Interval Merging, Custom Objects.
     */
    public static void sortingPatterns() {
        System.out.println("\n--- Sorting ---");
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};

        // Sort 2D Array by the first element (Start time)
        // O(N log N)
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Sort String by Length, then Lexicographically
        List<String> words = Arrays.asList("apple", "pie", "banana");
        words.sort(Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder()));

        System.out.println("Sorted Words: " + words);
    }

    /**
     * 5. TOP 'K' ELEMENTS (Priority Queue)
     * Used in: Kth Largest Element, Median Finder.
     */
    public static void topKPattern() {
        System.out.println("\n--- Top K Pattern ---");
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;

        // Min-Heap to keep the LARGEST K elements
        // Logic: Keep the heap size <= k. The head will be the Kth largest.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // Remove the smallest of the bunch
            }
        }
        System.out.println("2nd Largest Element: " + minHeap.peek()); // 5
    }

    /**
     * 6. LLD: SAFE RETURNS (Avoid NullPointerExceptions)
     * Used in: Service layers returning lists to controllers.
     */
    public static List<String> safeReturn() {
        System.out.println("\n--- Safe Returns ---");
        // Instead of returning null:
        // return null; // BAD PRACTICE

        // Return an empty immutable list:
        return Collections.emptyList(); // GOOD PRACTICE
    }
}