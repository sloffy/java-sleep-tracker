package ru.yandex.practicum.sleeptracker;

import java.util.function.Function;

public class NamedFunction<T, R> {
    private final String name;
    private final Function<T, R> function;

    public NamedFunction(String name, Function<T, R> function) {
        this.name = name;
        this.function = function;
    }

    public String getName() {
        return name;
    }

    public R apply(T value) {
        return function.apply(value);
    }
}
