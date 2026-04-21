package ru.yandex.practicum.sleeptracker.SleepAnalyticsFunctions;

import ru.yandex.practicum.sleeptracker.NamedFunction;
import ru.yandex.practicum.sleeptracker.SleepSession;
import ru.yandex.practicum.sleeptracker.SleepSessionState;

import java.util.List;

public class BadSleepingSessionsCounter {
    public static final NamedFunction<List<SleepSession>, Long> COUNT_BAD_SLEEP_SESSION =
            new NamedFunction<>("Количество сессий с плохим качеством сна", list -> list.stream()
            .filter(session -> session.getState() == SleepSessionState.BAD)
            .count()
    );
}
