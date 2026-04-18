package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleepAnalytics {
    public static final List<NamedFunction<List<SleepSession>, ?>> FUNCTIONS = List.of(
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

            new NamedFunction<>("Средняя длительность сессии (мин)", list -> list.stream()
                    .mapToLong(SleepSession::getSleepSessionDurationMinutes)
                    .average()
                    .orElse(0.0)
            ),

            new NamedFunction<>("Количество сессий с плохим качеством сна", list -> list.stream()
                    .filter(session -> session.getState() == SleepSessionState.BAD)
                    .count()
            ),

            new NamedFunction<>("Количество бессонных ночей", sleepSessions -> {

                if (sleepSessions.isEmpty()) return 0L;

                // Сортируем сессии по времени начала
                List<SleepSession> sortedSessions = sleepSessions.stream()
                        .sorted(Comparator.comparing(SleepSession::getSleepSessionStart))
                        .toList();

                // Период логирования: от начала первой сессии до окончания последней
                LocalDateTime periodStart = sortedSessions.getFirst().getSleepSessionStart();
                LocalDateTime periodEnd = sortedSessions.getLast().getSleepSessionEnd();

                // Определяем первую ночь для анализа
                LocalDate firstNight;
                if (periodStart.toLocalTime().isAfter(LocalTime.of(12, 0))) {
                    // Началось после полудня -> следующая ночь (текущая дата)
                    firstNight = periodStart.toLocalDate();
                } else {
                    // Началось до полудня -> предыдущая ночь
                    firstNight = periodStart.toLocalDate().minusDays(1);
                }

                // Определяем последнюю ночь для анализа
                LocalDate lastNight;
                if (periodEnd.toLocalTime().isBefore(LocalTime.of(6, 0))) {
                    // Закончилось до 6 утра -> предыдущая ночь
                    lastNight = periodEnd.toLocalDate().minusDays(1);
                } else {
                    // Закончилось после 6 утра -> текущая ночь
                    lastNight = periodEnd.toLocalDate();
                }

                if (firstNight.isAfter(lastNight)) {
                    lastNight = firstNight;
                }

                // Генерируем все ночи в диапазоне
                List<LocalDate> allNights = Stream.iterate(firstNight, date -> date.plusDays(1))
                        .limit(ChronoUnit.DAYS.between(firstNight, lastNight) + 1)
                        .toList();

                // Находим ночи, в которых был сон
                Set<LocalDate> nightsWithSleep = sortedSessions.stream()
                        .flatMap(session -> {
                            LocalDateTime start = session.getSleepSessionStart();
                            LocalDateTime end = session.getSleepSessionEnd();

                            // Правильное определение startNight
                            LocalDate startNight;
                            if (start.toLocalTime().isAfter(LocalTime.of(12, 0))) {
                                startNight = start.toLocalDate();  // без plusDays!
                            } else {
                                startNight = start.toLocalDate().minusDays(1);
                            }

                            // Правильное определение endNight
                            LocalDate endNight;
                            if (end.toLocalTime().isBefore(LocalTime.of(6, 0))) {
                                endNight = end.toLocalDate().minusDays(1);
                            } else {
                                endNight = end.toLocalDate();
                            }

                            if (startNight.isAfter(endNight)) {
                                return Stream.empty();
                            }

                            return Stream.iterate(startNight, date -> date.plusDays(1))
                                    .limit(ChronoUnit.DAYS.between(startNight, endNight) + 1);
                        })
                        .collect(Collectors.toSet());

                return (long) allNights.size() - nightsWithSleep.size();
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