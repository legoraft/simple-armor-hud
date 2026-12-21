package com.armorhud.config;

import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class configEntry<T> implements ConfigValue {
    public static final Map<ConfigCategory, List<ConfigValue>> CONFIG_OPTIONS = new LinkedHashMap<>();

    private final String key;
    private final T defaultValue;
    private final ConfigCategory category;

    private final Function<String, T> deserializer;
    private final Function<T, String> serializer;

    private T value;

    public configEntry(String key, T defaultValue, Function<String, T> deserializer, Function<T, String> serializer, ConfigCategory category) {
        this.key = key;
        this.defaultValue = defaultValue;
        this.deserializer = deserializer;
        this.serializer = serializer;
        this.category = category;

        CONFIG_OPTIONS.computeIfAbsent(category, k -> new ArrayList<>()).add(this);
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
