package com.gokul.functional;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Covers the core built-in functional interfaces and composition.
 */
public class BuiltInFunctionalInterfacesDemo {

    public static void main(String[] args) {
        printTitle("Built-in Functional Interfaces");

        consumerDemo();
        chainingConsumers();
        supplierDemo();
        functionDemo();
        composingFunctions();
        predicateDemo();
        combiningPredicates();
        binaryOperatorDemo();
        unaryOperatorDemo();
        summary();

        printTitle("Built-in interfaces demo complete");
    }

    private static void consumerDemo() {
        printSection("Consumer<T>");
        Consumer<String> greeter = name -> System.out.println("Hello, " + name);
        greeter.accept("Gokul");
    }

    private static void chainingConsumers() {
        printSection("Chaining Consumer (andThen)");

        Consumer<String> trim = text -> System.out.println("Trimmed: " + text.trim());
        Consumer<String> upper = text -> System.out.println("Upper: " + text.toUpperCase());
        Consumer<String> combined = trim.andThen(upper);

        combined.accept("  functional java  ");
    }

    private static void supplierDemo() {
        printSection("Supplier<T>");
        Supplier<Long> clock = System::currentTimeMillis;
        System.out.println("Supplied timestamp: " + clock.get());
    }

    private static void functionDemo() {
        printSection("Function<T, R>");
        Function<String, Integer> length = String::length;
        System.out.println("Length of 'lambda': " + length.apply("lambda"));
    }

    private static void composingFunctions() {
        printSection("Composing Functions (compose / andThen)");

        Function<String, String> trim = String::trim;
        Function<String, String> toUpper = String::toUpperCase;
        Function<String, Integer> length = String::length;

        Function<String, String> trimThenUpper = trim.andThen(toUpper);
        Function<String, Integer> upperThenLength = trim.andThen(toUpper).andThen(length);
        Function<String, String> upperThenTrim = trim.compose(toUpper);

        System.out.println("andThen result: " + trimThenUpper.apply("  java  "));
        System.out.println("andThen chain result: " + upperThenLength.apply("  java  "));
        System.out.println("compose result: " + upperThenTrim.apply("  java  "));
    }

    private static void predicateDemo() {
        printSection("Predicate<T>");
        Predicate<String> isLongEnough = text -> text.length() >= 5;
        System.out.println("'gokul' length >= 5: " + isLongEnough.test("gokul"));
    }

    private static void combiningPredicates() {
        printSection("Combining Predicates (and / or / negate)");

        Predicate<String> startsWithJ = text -> text.startsWith("J");
        Predicate<String> endsWithA = text -> text.endsWith("a");

        Predicate<String> andPredicate = startsWithJ.and(endsWithA);
        Predicate<String> orPredicate = startsWithJ.or(endsWithA);
        Predicate<String> notStartsWithJ = startsWithJ.negate();

        String word = "Java";
        System.out.println("and result: " + andPredicate.test(word));
        System.out.println("or result: " + orPredicate.test(word));
        System.out.println("negate result: " + notStartsWithJ.test(word));
    }

    private static void binaryOperatorDemo() {
        printSection("BinaryOperator<T>");
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println("6 * 7 = " + multiply.apply(6, 7));
    }

    private static void unaryOperatorDemo() {
        printSection("UnaryOperator<T>");
        UnaryOperator<String> exclaim = text -> text + "!";
        System.out.println("Unary output: " + exclaim.apply("Functional"));
    }

    private static void summary() {
        printSection("Summary");
        System.out.println("Core 4 built-ins: Consumer, Supplier, Function, Predicate.");
        System.out.println("Related interfaces: UnaryOperator and BinaryOperator.");
        System.out.println("Composition tools: andThen, compose, and/or/negate.");
    }

    private static void printTitle(String title) {
        System.out.println("\n========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void printSection(String section) {
        System.out.println("\n--- " + section + " ---");
    }
}

