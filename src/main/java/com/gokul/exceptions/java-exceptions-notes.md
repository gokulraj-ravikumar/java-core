# Java Exceptions Notes

## Introduction
Exceptions are objects that represent abnormal situations during program execution.
Without exception handling, programs terminate abruptly when errors happen.

## What are Exceptions
An exception is thrown when a method cannot continue normal execution.
Java then looks for a matching `catch` block.
If none is found, the program ends and prints the stack trace.

## Types of Exceptions
1. **Checked Exceptions**
   - Checked at compile time.
   - Must be handled or declared with `throws`.
   - Example: `IOException`, `SQLException`.

2. **Unchecked Exceptions** (`RuntimeException` and subclasses)
   - Not checked at compile time.
   - Usually indicate programming bugs or invalid input.
   - Example: `NullPointerException`, `ArithmeticException`, `NumberFormatException`.

3. **Errors**
   - Serious JVM-level problems.
   - Usually not handled in application code.
   - Example: `OutOfMemoryError`, `StackOverflowError`.

## Exceptions Hierarchy
- `Throwable`
  - `Exception`
    - `RuntimeException` (unchecked)
    - Other checked exceptions
  - `Error`

Everything throwable in Java derives from `Throwable`.

## Catching Exceptions
Use `try` + `catch` to recover from known failures.

```java
try {
    int n = Integer.parseInt("12x");
} catch (NumberFormatException ex) {
    System.out.println("Invalid number");
}
```

## Catching Multiple Types of Exceptions
Use multi-catch when handling logic is the same.

```java
try {
    // risky code
} catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
    System.out.println("Handled: " + ex.getClass().getSimpleName());
}
```

## The finally Block
`finally` runs whether exception occurs or not.
Useful for cleanup tasks.

```java
try {
    // risky operation
} catch (Exception ex) {
    // handle
} finally {
    // always executes
}
```

## The try-with-resources Statement
Preferred way to close resources (`AutoCloseable`) automatically.

```java
try (BufferedReader reader = new BufferedReader(new StringReader("hello"))) {
    System.out.println(reader.readLine());
}
```

## Throwing Exceptions
Use `throw` to signal a method cannot continue.

```java
if (age < 0) {
    throw new IllegalArgumentException("Age cannot be negative");
}
```

## Re-throwing Exceptions
Catch, add context, then throw again.
This helps callers understand where and why failure happened.

```java
try {
    Integer.parseInt(text);
} catch (NumberFormatException ex) {
    throw new NumberFormatException("Could not parse input: " + text);
}
```

## Custom Exceptions
Create your own exception class for domain-specific errors.

```java
public class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }
}
```

## Chaining Exceptions
Attach the original cause when re-throwing to preserve root details.

```java
catch (IllegalStateException ex) {
    throw new ValidationException("Config load failed", ex);
}
```

## Summary
- Use exceptions to separate normal flow from error flow.
- Handle expected errors with clear messages.
- Prefer specific exception types over broad `Exception`.
- Use try-with-resources for cleanup.
- Use custom and chained exceptions for better domain modeling and debugging.

## Runnable Files in This Package
- `ExceptionBasicDemo.java`
- `ExceptionAdvancedDemo.java`
- `ValidationException.java`

