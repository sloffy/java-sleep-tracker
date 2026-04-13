package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SleepSession {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    LocalDateTime sleepSessionStart;
    LocalDateTime sleepSessionEnd;
    SleepSessionState state;

    public SleepSession(LocalDateTime sleepSessionStart, LocalDateTime sleepSessionEnd, SleepSessionState state) {
        this.sleepSessionStart = sleepSessionStart;
        this.sleepSessionEnd = sleepSessionEnd;
        this.state = state;
    }

    @Override
    public String toString() {
        return sleepSessionStart.format(DATE_TIME_FORMATTER) + ";" +
                sleepSessionEnd.format(DATE_TIME_FORMATTER) + ";" +
                state;
    }
}
