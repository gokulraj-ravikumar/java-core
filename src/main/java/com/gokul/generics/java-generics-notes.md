# Java Generics Notes

## Introduction
Generics allow classes, interfaces, and methods to work with types as parameters.
They help write reusable code while keeping type safety.

## The Need for Generics
Before generics, collections and containers used `Object`.
This required manual casting and often caused runtime `ClassCastException`.
Generics shift many errors to compile time.

## A Poor Solution (Without Generics)
Using `Object` everywhere is flexible but unsafe:

```java
Object value = Integer.valueOf(10);
String text = (String) value; // Compiles, but fails at runtime
```

## Generic Classes
A generic class declares a type parameter, usually like `<T>`.

```java
class Box<T> {
    private T value;
    public void set(T value) { this.value = value; }
    public T get() { return value; }
}
```

Usage:

```java
Box<String> b = new Box<>();
b.set("hello");
String s = b.get();
```

## Generics and Primitive Types
Generics work only with reference types, not primitives.
Use wrapper classes:
- `int` -> `Integer`
- `double` -> `Double`
- `boolean` -> `Boolean`

## Constraints (Bounded Type Parameters)
Use bounds to restrict valid types.

```java
public static <T extends Comparable<T>> T max(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
}
```

Here `T` must implement `Comparable<T>`.

## Type Erasure
Java implements generics through type erasure.
Type parameters are mostly removed at runtime.
Because of this:
- `Box<String>` and `Box<Integer>` are the same runtime class.
- You cannot do `new T()` directly.
- You cannot use `instanceof` with concrete generic arguments like `list instanceof List<String>`.

## Comparable Interface
`Comparable<T>` defines natural ordering for sorting.

```java
class ScoreCard implements Comparable<ScoreCard> {
    public int compareTo(ScoreCard other) {
        return Integer.compare(this.score, other.score);
    }
}
```

## Generic Methods
A method can declare its own type parameter independent of class type.

```java
public static <T> T pickFirst(T first, T second) {
    return first;
}
```

## Multiple Type Parameters
A class or method can have multiple parameters.

```java
class Pair<K, V> {
    private K key;
    private V value;
}
```

## Generic Classes and Inheritance
Generics are invariant:
- `List<Integer>` is **not** a subtype of `List<Number>`.

Use wildcards when variance is needed:
- Read-only style: `List<? extends Number>`
- Write-only style for integers: `List<? super Integer>`

## Wildcards
Wildcards increase API flexibility.
- `? extends T` for producers (read as `T`)
- `? super T` for consumers (write `T`)

A common memory rule: **PECS**
- Producer Extends
- Consumer Super

## Summary
- Generics improve compile-time safety and reduce casting.
- Use bounded types for constraints.
- Understand type erasure limitations.
- Use `Comparable<T>` for natural ordering.
- Use wildcards to model flexible read/write APIs.

## Runnable Files in This Package
- `GenericsBasicDemo.java`
- `GenericsAdvancedDemo.java`

