package ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions;

import ru.yandex.practicum.sleeptracker.NamedFunction;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.util.List;

public class AverageSleepingTimeCalculator {
    public static final NamedFunction<List<SleepSession>, Double> CALCULATE_AVERAGE_SLEEPING_TIME =
            new NamedFunction<>("Средняя длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .average()
                    .orElse(0.0)
            );
}
