package com.gokul.functional;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Covers static, bound-instance, unbound-instance, and constructor references.
 */
public class MethodReferencesDemo {

    public static void main(String[] args) {
        printTitle("Method References");

        formula();
        staticMethodReference();
        instanceMethodReferenceBound();
        instanceMethodReferenceUnbound();
        constructorReference();

        printTitle("Method references demo complete");
    }

    private static void formula() {
        printSection("Method Reference Formula");
        System.out.println("Formula: ClassName::methodName or instanceRef::methodName");
        System.out.println("No parentheses are used in the reference expression.");
        System.out.println("Arguments are supplied later by the functional interface invocation.");
    }

    private static void staticMethodReference() {
        printSection("Static Method Reference");

        Function<String, Integer> parseLambda = text -> Integer.parseInt(text);
        Function<String, Integer> parseRef = Integer::parseInt;

        System.out.println("Lambda parse: " + parseLambda.apply("123"));
        System.out.println("Method ref parse: " + parseRef.apply("456"));
    }

    private static void instanceMethodReferenceBound() {
        printSection("Instance Method Reference (Particular Object)");

        Printer printer = new Printer("[BoundInstance] ");
        Consumer<String> printLambda = value -> printer.print(value);
        Consumer<String> printRef = printer::print;

        printLambda.accept("Printed via lambda");
        printRef.accept("Printed via method reference");
    }

    private static void instanceMethodReferenceUnbound() {
        printSection("Instance Method Reference (Arbitrary Object of Type)");

        BiPredicate<String, String> startsWithLambda = (text, prefix) -> text.startsWith(prefix);
        BiPredicate<String, String> startsWithRef = String::startsWith;

        System.out.println("Lambda startsWith: " + startsWithLambda.test("functional", "fun"));
        System.out.println("Method ref startsWith: " + startsWithRef.test("lambda", "lam"));

        List<String> names = Arrays.asList("Gokul", "Anu", "Rahul");
        Predicate<String> nonEmpty = String::isEmpty;
        System.out.println("Any empty names: " + names.stream().anyMatch(nonEmpty));
    }

    private static void constructorReference() {
        printSection("Constructor Reference (Passing value to constructor)");

        Supplier<User> defaultUserCreator = User::new;
        Function<String, User> namedUserCreator = User::new;

        User defaultUser = defaultUserCreator.get();
        User namedUser = namedUserCreator.apply("Gokul");

        System.out.println("Default user: " + defaultUser);
        System.out.println("Named user: " + namedUser);
    }

    private static void printTitle(String title) {
        System.out.println("\n========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    private static void printSection(String section) {
        System.out.println("\n--- " + section + " ---");
    }

    private static final class Printer {
        private final String prefix;

        private Printer(String prefix) {
            this.prefix = prefix;
        }

        private void print(String text) {
            System.out.println(prefix + text);
        }
    }

    private static final class User {
        private final String name;

        private User() {
            this("Guest");
        }

        private User(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "User{name='" + name + "'}";
        }
    }
}

