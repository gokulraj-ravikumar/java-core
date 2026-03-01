package com.gokul.enums;

import java.util.Arrays;

/**
 * Basic Enum Reference.
 * Covers: Simple constants, single/multiple values, and core methods (values, valueOf, ordinal).
 */
public class EnumBasicDemo {

    public static void main(String[] args) {
        basicEnumMethods();
        enumWithSingleValue();
        enumWithMultipleValues();
    }

    // 1. SIMPLE ENUM (Just Constants)
    enum Level {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public static void basicEnumMethods() {
        System.out.println("--- Basic Enum Methods ---");

        // values(): Returns an array of all constants in the exact order they are declared.
        Level[] allLevels = Level.values();
        System.out.println("All Levels: " + Arrays.toString(allLevels));

        // valueOf(): Converts a String to an Enum constant (Case-sensitive!)
        Level myLevel = Level.valueOf("HIGH");

        // name(): Returns the exact string name of the constant.
        System.out.println("Name of myLevel: " + myLevel.name());

        // ordinal(): Returns the 0-based index of the constant's declaration.
        // WARNING FOR LLD: Never use ordinal() to map values to a Database!
        // If someone rearranges the enum order, your DB mappings will silently break.
        System.out.println("Ordinal of HIGH: " + myLevel.ordinal());
        System.out.println();
    }

    // 2. ENUM WITH A SINGLE VALUE (e.g., HTTP Status Codes)
    enum HttpStatus {
        OK(200),
        BAD_REQUEST(400),
        NOT_FOUND(404),
        INTERNAL_ERROR(500);

        private final int code; // Always make enum fields final for thread-safety

        HttpStatus(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }
    }

    public static void enumWithSingleValue() {
        System.out.println("--- Enum with Single Value ---");
        HttpStatus status = HttpStatus.NOT_FOUND;
        System.out.println("Status: " + status.name() + " | Code: " + status.getCode());
        System.out.println();
    }

    // 3. ENUM WITH MULTIPLE VALUES (e.g., User Roles & Permissions)
    enum UserRole {
        ADMIN(1, "Administrator", true),
        EDITOR(2, "Content Editor", true),
        VIEWER(3, "Read-Only User", false);

        private final int dbId;
        private final String displayName;
        private final boolean canWrite;

        UserRole(int dbId, String displayName, boolean canWrite) {
            this.dbId = dbId;
            this.displayName = displayName;
            this.canWrite = canWrite;
        }

        public String getDetails() {
            return String.format("[%d] %s - Write Access: %b", dbId, displayName, canWrite);
        }
    }

    public static void enumWithMultipleValues() {
        System.out.println("--- Enum with Multiple Values ---");
        for (UserRole role : UserRole.values()) {
            System.out.println(role.getDetails());
        }
    }
}