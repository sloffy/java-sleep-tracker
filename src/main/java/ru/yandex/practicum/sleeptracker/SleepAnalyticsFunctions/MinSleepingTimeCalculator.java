package ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions;

import ru.yandex.practicum.sleeptracker.NamedFunction;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.util.List;

public class MinSleepingTimeCalculator {
    public static final NamedFunction<List<SleepSession>, Long> CALCULATE_MIN_SLEEPING_TIME =
            new NamedFunction<>("Минимальная длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .min()
                    .orElse(0L)
            );
}
