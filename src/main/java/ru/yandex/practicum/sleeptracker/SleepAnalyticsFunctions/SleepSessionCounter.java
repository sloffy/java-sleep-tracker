package ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions;

import ru.yandex.practicum.sleeptracker.NamedFunction;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.util.List;

public class SleepSessionCounter {
    public static final NamedFunction<List<SleepSession>, Long> COUNT_SLEEP_SESSION =
            new NamedFunction<>("Количество сесссий", list -> (long) list.size());
}

