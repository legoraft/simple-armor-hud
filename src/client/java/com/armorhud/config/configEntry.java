package com.armorhud.config;

import java.util.function.Function;

public class configEntry<T> implements ConfigValue {
    private final String key;
    private final T defaultValue;
    private final Function<String, T> deserializer;
    private final Function<T, String> serializer;

    private T value;

    public configEntry(String key, T defaultValue, Function<String, T> deserializer, Function<T, String> serializer) {
        this.key = key;
        this.defaultValue = defaultValue;
        this.deserializer = deserializer;
        this.serializer = serializer;
    }

    @Override
    public String getKey() { return key; }

    public T get() { return value; }

    public void set(T value) { this.value = value; }

    public T getDefaultValue() { return defaultValue; }

    @Override
    public String serialize() { return serializer.apply(value); }

    @Override
    public void deserialize(String key) { this.value = deserializer.apply(key); }

    @Override
    public String getDefaultSerialized() { return serializer.apply(defaultValue); }
}
