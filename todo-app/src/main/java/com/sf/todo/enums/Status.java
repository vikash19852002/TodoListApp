package com.sf.todo.enums;

import java.util.Arrays;

public enum Status {
    PENDING,
    IN_PROGRESS,
    COMPLETED;

    public static boolean isValid(String value) {
        return Arrays.stream(Status.values())
                .anyMatch(statusVal -> statusVal.toString().equalsIgnoreCase(value));
    }
}