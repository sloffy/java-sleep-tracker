package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class SleepAnalytics {
    public static final List<NamedFunction<List<SleepSession>, Long>> FUNCTIONS = List.of(
            new NamedFunction<>("Количество сесссий", list -> (long) list.size()),

            new NamedFunction<>("Минимальная длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .min()
                    .orElse(0L)
            ),

            new NamedFunction<>("Максимальная длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .max()
                    .orElse(0L)
            ),

            new NamedFunction<>("Средняя длительность сессии (мин)", list -> (long) list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .average()
                    .orElse(0)
            ),

            new NamedFunction<>("Количество сессий с плохим качеством сна", list -> list.stream()
                    .filter(session -> session.getState() == SleepSessionState.BAD)
                    .count()
            ),

            new NamedFunction<>("Количество бессонных ночей", list -> {

                LocalDate firstDate = list.stream()
                        .map(s -> s.getSleepSessionStart().toLocalDate())
                        .min(LocalDate::compareTo)
                        .orElseThrow();

                LocalDate lastDate = list.stream()
                        .map(s -> s.getSleepSessionEnd().toLocalDate())
                        .max(LocalDate::compareTo)
                        .orElseThrow();

                long totalNights = ChronoUnit.DAYS.between(firstDate, lastDate);

                long nightsWithSleep = list.stream()
                        .filter(session -> {
                            LocalTime start = session.getSleepSessionStart().toLocalTime();
                            LocalTime end = session.getSleepSessionEnd().toLocalTime();
                            return start.isBefore(LocalTime.of(6,0)) || end.isAfter(LocalTime.MIDNIGHT);
                        })
                        .map(session -> {
                            LocalDateTime start = session.getSleepSessionStart();
                            if (start.toLocalTime().isBefore(LocalTime.of(6,0))) {
                                return start.toLocalDate().minusDays(1);
                            }
                            return start.toLocalDate();
                        })
                        .distinct()
                        .count();

                return totalNights - nightsWithSleep;
            })
    );
}
