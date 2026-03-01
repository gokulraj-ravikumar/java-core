package com.gokul.enums;

import java.util.function.DoubleBinaryOperator;

/**
 * Advanced Enum Patterns for DSA & LLD.
 * Covers: Grid Traversals, State Machines, and the Strategy Pattern.
 */
public class EnumAdvancedDemo {

    public static void main(String[] args) {
        dsaGridTraversal();
        lldStrategyPattern();
        lldStateMachine();
    }

    /**
     * 1. DSA: GRID TRAVERSAL (BFS/DFS)
     * Replaces int[][] dirs = {{0,1}, {1,0}, {0,-1}, {-1,0}}.
     * Highly readable and less prone to typing errors during interviews.
     */
    enum Direction {
        UP(-1, 0), RIGHT(0, 1), DOWN(1, 0), LEFT(0, -1);

        final int dr;
        final int dc;

        Direction(int dr, int dc) {
            this.dr = dr;
            this.dc = dc;
        }
    }

    public static void dsaGridTraversal() {
        System.out.println("--- DSA: Grid Traversal ---");
        int currRow = 2, currCol = 2;

        for (Direction dir : Direction.values()) {
            int nextRow = currRow + dir.dr;
            int nextCol = currCol + dir.dc;
            System.out.printf("Moving %s to [%d, %d]%n", dir.name(), nextRow, nextCol);
        }
    }

    /**
     * 2. LLD: THE STRATEGY PATTERN (Functional Enums)
     * Binds behavior directly to the constant using Java 8 Functional Interfaces.
     * Perfect for avoiding massive switch-statements in service layers.
     */
    enum Operation {
        ADD((x, y) -> x + y),
        SUBTRACT((x, y) -> x - y),
        MULTIPLY((x, y) -> x * y),
        DIVIDE((x, y) -> x / y);

        private final DoubleBinaryOperator operator;

        Operation(DoubleBinaryOperator operator) {
            this.operator = operator;
        }

        public double apply(double x, double y) {
            return operator.applyAsDouble(x, y);
        }
    }

    public static void lldStrategyPattern() {
        System.out.println("\n--- LLD: Strategy Pattern ---");
        double a = 10, b = 5;

        System.out.println("Add: " + Operation.ADD.apply(a, b));
        System.out.println("Multiply: " + Operation.MULTIPLY.apply(a, b));
    }

    /**
     * 3. LLD: STATE MACHINE (Transitions)
     * Forces valid state transitions (e.g., CREATED -> PAID).
     * You cannot arbitrarily skip states if the next() method controls the flow.
     */
    enum OrderStatus {
        CREATED {
            @Override
            public OrderStatus next() { return PAID; }
        },
        PAID {
            @Override
            public OrderStatus next() { return SHIPPED; }
        },
        SHIPPED {
            @Override
            public OrderStatus next() { return DELIVERED; }
        },
        DELIVERED {
            @Override
            public OrderStatus next() { return this; } // Terminal state
        };

        // Abstract method forces every constant to define its valid next state
        public abstract OrderStatus next();
    }

    public static void lldStateMachine() {
        System.out.println("\n--- LLD: State Machine ---");
        OrderStatus status = OrderStatus.CREATED;
        System.out.println("Current: " + status);

        status = status.next();
        System.out.println("Transitioned to: " + status);
    }
}