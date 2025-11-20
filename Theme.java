package com.tasktorch.models;

/**
 * Theme options for the application.
 */
public enum Theme {
    LIGHT("light"),
    DARK("dark");

    private final String value;

    Theme(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Theme fromString(String value) {
        for (Theme theme : Theme.values()) {
            if (theme.value.equalsIgnoreCase(value)) {
                return theme;
            }
        }
        return LIGHT; // default
    }
    
    @Override
    public String toString() {
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }
}

