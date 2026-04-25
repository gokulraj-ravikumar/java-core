# Lambda Expressions and Functional Interfaces Notes

## Introduction
Java supports functional-style programming using **functional interfaces**.
The evolution is:
1. Functional Interface definition
2. Anonymous Inner Class implementation
3. Lambda Expression implementation
4. Method Reference shorthand

## Functional Interfaces
A functional interface has exactly one abstract method.
It can still have `default` and `static` methods.
Use `@FunctionalInterface` to enforce this contract.

Example:

```java
@FunctionalInterface
interface Action {
    void run();
}
```

## Anonymous Inner Classes
Before lambdas, functional interfaces were often implemented like this:

```java
Runnable r = new Runnable() {
    @Override
    public void run() {
        System.out.println("Anonymous");
    }
};
```

## Lambda Expressions
Lambda is a concise implementation of a functional interface.
General form:

```java
(parameters) -> expression
(parameters) -> {
    // multiple statements
    return value;
}
```

Common combinations:
- no parameter + void return: `() -> System.out.println("Hi")`
- one parameter + void return: `x -> System.out.println(x)`
- two parameters + return value: `(a, b) -> a + b`
- block body + return: `(a, b) -> { int s = a + b; return s; }`

## Variable Capture
Lambdas can capture local variables only if they are **final or effectively final**.

```java
int base = 10;
Supplier<Integer> s = () -> base + 5;
```

## this Scope: Anonymous Class vs Lambda
- In anonymous class, `this` refers to anonymous-class instance.
- In lambda, `this` refers to enclosing outer instance.

## Method References
Method reference is shorthand for a lambda that only calls an existing method.

Formula:
- `ClassName::staticMethod`
- `instanceRef::instanceMethod`
- `ClassName::instanceMethod` (arbitrary object of that type)
- `ClassName::new` (constructor reference)

Important: no parentheses in the reference expression itself.
Arguments are supplied by the functional interface method call.

## Built-in Functional Interfaces
Core 4:
- `Consumer<T>` -> `void accept(T t)`
- `Supplier<T>` -> `T get()`
- `Function<T, R>` -> `R apply(T t)`
- `Predicate<T>` -> `boolean test(T t)`

Related:
- `UnaryOperator<T>` -> `T apply(T t)`
- `BinaryOperator<T>` -> `T apply(T t1, T t2)`

## Consumer and Chaining
`andThen` combines consumers in sequence.

```java
Consumer<String> a = s -> System.out.println(s.trim());
Consumer<String> b = s -> System.out.println(s.toUpperCase());
a.andThen(b).accept(" java ");
```

## Function Composition
- `f.andThen(g)` means `g(f(x))`
- `f.compose(g)` means `f(g(x))`

## Predicate Combination
Use:
- `and`
- `or`
- `negate`

## Summary
- Functional interfaces define the target type.
- Lambdas replace verbose anonymous implementations.
- Method references make simple lambdas cleaner.
- Learn core built-ins first: Consumer, Supplier, Function, Predicate.
- Compose behavior using `andThen`, `compose`, and predicate combinators.

## Runnable Files in This Package
- `FunctionalBasicsDemo.java`
- `LambdaScopeAndCaptureDemo.java`
- `MethodReferencesDemo.java`
- `BuiltInFunctionalInterfacesDemo.java`

