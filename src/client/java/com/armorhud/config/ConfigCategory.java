package com.armorhud.config;

public enum ConfigCategory {
    GENERAL("General"),
    DISPLAY("Display"),
    COMPATIBILITY("Compatibility"),
    ACCESSORIES("Accessories");

    private final String displayName;

    ConfigCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
