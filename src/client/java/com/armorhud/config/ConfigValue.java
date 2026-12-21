package com.armorhud.config;

public interface ConfigValue {
    String getKey();
    String serialize();
    void deserialize(String key);
    String getDefaultSerialized();
}
