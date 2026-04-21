package ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions;

import ru.yandex.practicum.sleeptracker.NamedFunction;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.util.List;

public class MaxSleepingTimeCalculator {
    public static final NamedFunction<List<SleepSession>, Long> CALCULATE_MAX_SLEEPING_TIME =
            new NamedFunction<>("Максимальная длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .max()
                    .orElse(0L)
            );
}
