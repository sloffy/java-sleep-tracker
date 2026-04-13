package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class SleepAnalytics {
    public static final List<NamedFunction<List<SleepSession>, ?>> FUNCTIONS = List.of(
            new NamedFunction<>("Количество сесссий", list -> list.size()),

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

            new NamedFunction<>("Средняя длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .average()
                    .orElse(0.0)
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
            }),

            new NamedFunction<>("Хронотип пользователя", list -> {

                long owl = list.stream()
                        .filter(s -> {
                            LocalTime start = s.getSleepSessionStart().toLocalTime();
                            LocalTime end = s.getSleepSessionEnd().toLocalTime();
                            return start.isAfter(LocalTime.of(23, 0)) &&
                                    end.isAfter(LocalTime.of(9, 0));
                        })
                        .count();

                long lark = list.stream()
                        .filter(s -> {
                            LocalTime start = s.getSleepSessionStart().toLocalTime();
                            LocalTime end = s.getSleepSessionEnd().toLocalTime();
                            return start.isBefore(LocalTime.of(22, 0)) &&
                                    end.isBefore(LocalTime.of(7, 0));
                        })
                        .count();

                long pigeon = list.size() - owl - lark;

                if (owl > lark && owl > pigeon) return Chronotype.OWL;
                if (lark > owl && lark > pigeon) return Chronotype.LARK;
                return Chronotype.PIGEON;
            })
    );
}