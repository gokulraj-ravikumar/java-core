# Collections Notes

## Overview
This package demonstrates core Java Collections Framework interfaces, implementations, and utility patterns.

## Main Interfaces
- `List`: Ordered, index-based access, duplicates allowed
- `Set`: No duplicates, membership-focused operations
- `Queue`/`Deque`: FIFO and double-ended processing
- `Map`: Key-value storage and lookup

## Class Map
- `ArrayListDemo.java`: Dynamic array behavior and list operations
- `LinkedListDemo.java`: Linked list operations and list/queue usage
- `StackDemo.java`: LIFO operations (`push`, `pop`, `peek`)
- `QueueDemo.java`: Basic FIFO queue operations
- `ArrayDequeDemo.java`: Efficient deque operations on both ends
- `PriorityQueueDemo.java`: Heap-based ordering, custom priority use cases
- `SetDemo.java`: Set variants and uniqueness behavior
- `MapDemo.java`: Map operations and traversal patterns
- `ComparatorDemo.java`: Custom sorting with `Comparator`
- `CollectionsUtilityDemo.java`: `Collections` helper methods
- `CollectionSnippets.java`: Utility snippets and reusable patterns
- `CollectionsDeepDive.java`: Advanced behaviors and implementation nuances

## Key Takeaways
- Program to interfaces (`List`, `Set`, `Map`, `Queue`) for flexibility.
- Pick implementations based on operation cost and ordering needs.
- Use `Comparator` and utility methods for cleaner sorting/manipulation code.

## Suggested Practice
- Implement the same feature using `ArrayList` and `LinkedList`, then compare behavior.
- Build a frequency counter using `Map`.
- Sort custom objects by multiple fields using comparator chaining.

