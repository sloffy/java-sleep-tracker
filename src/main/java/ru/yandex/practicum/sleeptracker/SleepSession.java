package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SleepSession {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final LocalDateTime sleepSessionStart;
    private final LocalDateTime sleepSessionEnd;
    private final SleepSessionState state;

    public SleepSession(LocalDateTime sleepSessionStart, LocalDateTime sleepSessionEnd, SleepSessionState state) {
        this.sleepSessionStart = sleepSessionStart;
        this.sleepSessionEnd = sleepSessionEnd;
        this.state = state;
    }

    public long getSleepSessionDurationMinutes() {
        return Duration.between(sleepSessionStart, sleepSessionEnd).toMinutes();
    }

    public LocalDateTime getSleepSessionStart() {
        return sleepSessionStart;
    }

    public LocalDateTime getSleepSessionEnd() {
        return sleepSessionEnd;
    }

    public SleepSessionState getState() {
        return state;
    }

    @Override
    public String toString() {
        return sleepSessionStart.format(DATE_TIME_FORMATTER) + ";" +
                sleepSessionEnd.format(DATE_TIME_FORMATTER) + ";" +
                state;
    }
}