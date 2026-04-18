package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;
import java.util.List;

public class SleepAnalyticsTestData {

    public static final List<SleepSession> SESSIONS = List.of(
            new SleepSession(
                    LocalDateTime.of(2025,10,1,23,15),
                    LocalDateTime.of(2025,10,2,7,30),
                    SleepSessionState.GOOD
            ),
            new SleepSession(
                    LocalDateTime.of(2025,10,2,23,0),  // Добавлена сессия для ночи 02.10
                    LocalDateTime.of(2025,10,3,7,0),
                    SleepSessionState.GOOD
            ),
            new SleepSession(
                    LocalDateTime.of(2025,10,3,14,10),
                    LocalDateTime.of(2025,10,3,15,0),
                    SleepSessionState.BAD
            ),
            new SleepSession(
                    LocalDateTime.of(2025,10,3,23,40),
                    LocalDateTime.of(2025,10,4,8,0),
                    SleepSessionState.NORMAL
            )
    );

    public static final List<SleepSession> ONLY_GOOD = List.of(
            new SleepSession(
                    LocalDateTime.of(2025,10,1,23,0),
                    LocalDateTime.of(2025,10,2,7,0),
                    SleepSessionState.GOOD
            )
    );

    public static final List<SleepSession> EMPTY = List.of();
}
