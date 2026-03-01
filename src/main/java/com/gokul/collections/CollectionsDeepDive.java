package com.gokul.collections;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The "Missing Links" of Collections.
 * Covers: Iterator safe removal, equals/hashCode contract, and Fail-Fast behavior.
 */
public class CollectionsDeepDive {

    public static void main(String[] args) {
        iteratorRemoval();
        failFastVsFailSafe();
        hashingContract();
    }

    /**
     * 1. ITERATOR (Safe Removal)
     * Problem: You cannot remove elements from a collection inside a
     * for-each loop (for (String s : list)). It throws ConcurrentModificationException.
     * Solution: Use an explicit Iterator.
     */
    public static void iteratorRemoval() {
        System.out.println("--- Iterator Safe Removal ---");
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "DeleteMe", "C"));

        // BAD WAY (Will Crash):
        // for (String s : list) { if (s.equals("DeleteMe")) list.remove(s); }

        // GOOD WAY (Iterator):
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String str = it.next();
            if (str.equals("DeleteMe")) {
                it.remove(); // Safely removes the current element
            }
        }

        // MODERN JAVA 8 WAY (Best Practice):
        list.removeIf(s -> s.equals("DeleteMe")); // Internal iterator logic

        System.out.println("List after removal: " + list);
    }

    /**
     * 2. FAIL-FAST vs FAIL-SAFE
     * Fail-Fast: Standard com.gokul.collections (ArrayList, HashMap) throw Exception if modified during iteration.
     * Fail-Safe: Concurrent com.gokul.collections (ConcurrentHashMap, CopyOnWriteArrayList) allow it.
     */
    public static void failFastVsFailSafe() {
        System.out.println("\n--- Fail-Fast vs Fail-Safe ---");

        // FAIL-FAST EXAMPLE (ArrayList)
        List<String> fastList = new ArrayList<>();
        fastList.add("One");
        try {
            for (String s : fastList) {
                fastList.add("Two"); // MODIFICATION during iteration!
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("ArrayList is Fail-Fast! (Crashed as expected)");
        }

        // FAIL-SAFE EXAMPLE (ConcurrentHashMap)
        // Works on a copy or uses sophisticated locking, so it doesn't crash.
        Map<String, String> safeMap = new ConcurrentHashMap<>();
        safeMap.put("Key1", "Val1");

        Iterator<String> it = safeMap.keySet().iterator();
        while (it.hasNext()) {
            String key = it.next();
            safeMap.put("Key2", "Val2"); // Allowed!
        }
        System.out.println("ConcurrentHashMap is Fail-Safe (No Crash). Size: " + safeMap.size());
    }

    /**
     * 3. EQUALS & HASHCODE CONTRACT
     * Critical for: HashSet, HashMap.
     * Rule: If two objects are equal(), they MUST have the same hashCode().
     */
    public static void hashingContract() {
        System.out.println("\n--- Equals & HashCode ---");

        // Scenario: Using a custom key in a Map
        Map<Key, String> map = new HashMap<>();
        Key k1 = new Key(1);
        Key k2 = new Key(1); // Logically same as k1

        map.put(k1, "Secret Data");

        // Without overriding hashCode/equals, k2 is treated as a DIFFERENT object.
        System.out.println("Get with k1: " + map.get(k1)); // Secret Data
        System.out.println("Get with k2: " + map.get(k2)); // null (Wait, what?!)

        // Fix: Uncomment the equals/hashCode methods in the Key class below to make this work.
    }

    static class Key {
        int id;
        Key(int id) { this.id = id; }

        // @Override
        // public boolean equals(Object o) {
        //     if (this == o) return true;
        //     if (o == null || getClass() != o.getClass()) return false;
        //     Key key = (Key) o;
        //     return id == key.id;
        // }

        // @Override
        // public int hashCode() {
        //     return Objects.hash(id);
        // }
    }
}