package com.gokul.generics;

/**
 * Basic generics concepts with runnable examples.
 */
public class GenericsBasicDemo {

    public static void main(String[] args) {
        printTitle("Java Generics - Basic Demo");

        introduction();
        needForGenerics();
        poorSolutionWithoutGenerics();
        genericClasses();
        primitiveTypesLimitation();
        genericMethods();

        printTitle("Basic generics demo complete");
    }

    private static void introduction() {
        printSection("Introduction");
        System.out.println("Generics let us write type-safe and reusable code.");
        System.out.println("They move type checks from runtime to compile time.");
    }

    private static void needForGenerics() {
        printSection("The Need for Generics");

        Box<String> messageBox = new Box<>("Hello Generics");
        String value = messageBox.get();

        System.out.println("Stored value: " + value);
        System.out.println("No casting needed when reading from Box<String>.");
    }

    private static void poorSolutionWithoutGenerics() {
        printSection("A Poor Solution (Without Generics)");

        ObjectBox box = new ObjectBox();
        box.set(10);

        try {
            String wrongType = (String) box.get();
            System.out.println(wrongType);
        } catch (ClassCastException ex) {
            System.out.println("Runtime failure due to unsafe cast: " + ex.getClass().getSimpleName());
        }
    }

    private static void genericClasses() {
        printSection("Generic Classes");

        Box<Integer> numberBox = new Box<>(42);
        Box<String> textBox = new Box<>("Java");

        System.out.println("Integer box -> " + numberBox.get());
        System.out.println("String box  -> " + textBox.get());
    }

    private static void primitiveTypesLimitation() {
        printSection("Generics and Primitive Types");
        System.out.println("Generics work with reference types, not primitives.");
        System.out.println("Use wrappers: int -> Integer, double -> Double, etc.");

        Box<Integer> ageBox = new Box<>(25);
        int age = ageBox.get(); // Auto-unboxing from Integer to int.
        System.out.println("Auto-unboxed value: " + age);
    }

    private static void genericMethods() {
        printSection("Generic Methods");

        String first = pickFirst("A", "B");
        Integer second = pickFirst(99, 100);

        System.out.println("Picked String: " + first);
        System.out.println("Picked Integer: " + second);
    }

    private static <T> T pickFirst(T first, T second) {
        return first;
    }

    private static void printTitle(String title) {
        System.out.println("\n========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void printSection(String section) {
        System.out.println("\n--- " + section + " ---");
    }

    private static final class ObjectBox {
        private Object value;

        public Object get() {
            return value;
        }

        public void set(Object value) {
            this.value = value;
        }
    }

    private static final class Box<T> {
        private final T value;

        private Box(T value) {
            this.value = value;
        }

        private T get() {
            return value;
        }
    }
}

